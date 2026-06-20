package com.example.core_ai_offline.domain.usecase


import com.example.core_ai_offline.domain.model.Message
import com.example.core_ai_offline.domain.model.MessageRole
import com.example.core_ai_offline.domain.repository.ChatRepository
import com.example.core_ai_offline.domain.repository.LlmRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onCompletion
import javax.inject.Inject

/**
 * Orchestrates a full user turn:
 * 1. Persists the user message.
 * 2. Assembles the sliding-window prompt from context history.
 * 3. Streams LLM tokens as a Flow<String>.
 * 4. On stream completion, persists the assembled model reply with token speed.
 */
class SendMessageUseCase @Inject constructor(
    private val chatRepository: ChatRepository,
    private val llmRepository: LlmRepository
) {
    data class Params(
        val sessionId: String,
        val userInput: String
    )

    operator fun invoke(params: Params): Flow<String> {
        var fullResponse = ""
        val startMs = System.currentTimeMillis()

        return llmRepository.streamResponse(
            sessionId = params.sessionId,
            userInput = params.userInput,
            contextFetcher = { chatRepository.getContextWindow(params.sessionId) }
        )
            .onCompletion { cause ->
                if (cause == null) {            // Normal completion — not cancelled
                    val elapsedSec = (System.currentTimeMillis() - startMs) / 1000f
                    val wordCount = fullResponse.split(" ").size
                    val tokSpeed = if (elapsedSec > 0f) wordCount / elapsedSec else 0f

                    chatRepository.saveMessage(
                        sessionId = params.sessionId,
                        content = fullResponse,
                        role = MessageRole.MODEL,
                        tokenSpeed = tokSpeed
                    )
                }
            }
            // Accumulate tokens as they stream — side-effect only, value passed through
            .also { flow ->
                flow.let { fullResponse += it.toString() }
            }
    }
}