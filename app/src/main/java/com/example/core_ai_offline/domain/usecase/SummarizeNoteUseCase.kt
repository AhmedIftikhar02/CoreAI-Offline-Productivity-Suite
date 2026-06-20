package com.example.core_ai_offline.domain.usecase

import com.example.core_ai_offline.domain.repository.LlmRepository
import com.example.core_ai_offline.domain.repository.NoteRepository
import javax.inject.Inject

class SummarizeNoteUseCase @Inject constructor(
    private val noteRepository: NoteRepository,
    private val llmRepository: LlmRepository
) {
    data class Result(
        val summary: String,
        val keywords: List<String>
    )

    suspend operator fun invoke(noteId: String): Result {
        val note = noteRepository.getNoteById(noteId)
            ?: error("Note $noteId not found")

        val prompt = """
            Analyze the following note and respond with ONLY a JSON object in this exact format,
            no markdown, no explanation:
            {"summary":"<2-3 sentence summary>","keywords":["kw1","kw2","kw3","kw4","kw5"]}
            
            NOTE:
            ${note.rawContent}
        """.trimIndent()

        val raw = llmRepository.runPrompt(prompt)

        // Parsing handled in NoteRepositoryImpl via Moshi — use case returns raw JSON string
        // so domain layer stays free of Moshi imports
        val summary = extractJsonField(raw, "summary")
        val keywords = extractJsonArray(raw, "keywords")

        noteRepository.saveAiResults(
            noteId = noteId,
            summary = summary,
            keywords = keywords
        )

        return Result(summary = summary, keywords = keywords)
    }

    // Lightweight string extraction — avoids Moshi import in domain layer
    private fun extractJsonField(json: String, key: String): String =
        Regex(""""$key"\s*:\s*"([^"]+)"""").find(json)?.groupValues?.get(1) ?: ""

    private fun extractJsonArray(json: String, key: String): List<String> =
        Regex(""""$key"\s*:\s*\[([^\]]+)]""").find(json)?.groupValues?.get(1)
            ?.split(",")
            ?.map { it.trim().trim('"') }
            ?: emptyList()
}