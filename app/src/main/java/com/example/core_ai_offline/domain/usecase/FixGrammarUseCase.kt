package com.example.core_ai_offline.domain.usecase

import com.example.core_ai_offline.domain.repository.LlmRepository
import javax.inject.Inject

class FixGrammarUseCase @Inject constructor(
    private val llmRepository: LlmRepository
) {
    suspend operator fun invoke(rawText: String): String {
        val prompt = """
            Fix all grammar, spelling, and punctuation errors in the text below.
            Return ONLY the corrected text with no explanation, no preamble, no markdown.
            
            TEXT:
            $rawText
        """.trimIndent()

        return llmRepository.runPrompt(prompt).trim()
    }
}