package com.example.core_ai_offline.domain.repository

import com.example.core_ai_offline.domain.model.Message
import kotlinx.coroutines.flow.Flow

/**
 * Pure Kotlin contract for LLM inference.
 * The MediaPipe implementation lives in the data layer — domain never imports it.
 */
interface LlmRepository {

    /**
     * Streams response tokens for a user turn.
     * [contextFetcher] is a suspend lambda so the use case controls when/how
     * context is fetched — keeping this interface free of ChatRepository coupling.
     */
    fun streamResponse(
        sessionId: String,
        userInput: String,
        contextFetcher: suspend () -> List<Message>
    ): Flow<String>

    /**
     * Single-shot inference for note operations (summarize, fix grammar, generate flashcards).
     * Returns the complete response string — no streaming needed for background AI tasks.
     */
    suspend fun runPrompt(prompt: String): String

    /** True once the MediaPipe LlmInference object is initialized and ready. */
    val isReady: Flow<Boolean>
}