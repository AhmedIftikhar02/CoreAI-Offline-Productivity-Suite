package com.example.core_ai_offline.domain.usecase


import com.example.core_ai_offline.domain.model.FlashcardDeck
import com.example.core_ai_offline.domain.repository.LlmRepository
import com.example.core_ai_offline.domain.repository.NoteRepository
import javax.inject.Inject

class GenerateFlashcardsUseCase @Inject constructor(
    private val noteRepository: NoteRepository,
    private val llmRepository: LlmRepository
) {
    suspend operator fun invoke(noteId: String): FlashcardDeck {
        val note = noteRepository.getNoteById(noteId)
            ?: error("Note $noteId not found")

        val prompt = """
            Create exactly 5 flashcards from the note below.
            Respond with ONLY a JSON array, no markdown, no explanation:
            [{"question":"...","answer":"..."},{"question":"...","answer":"..."}]
            
            NOTE:
            ${note.rawContent}
        """.trimIndent()

        val raw = llmRepository.runPrompt(prompt)
        val pairs = parseCardPairs(raw)

        return noteRepository.saveDeck(noteId = noteId, cards = pairs)
    }

    private fun parseCardPairs(json: String): List<Pair<String, String>> {
        val qPattern = Regex(""""question"\s*:\s*"([^"]+)"""")
        val aPattern = Regex(""""answer"\s*:\s*"([^"]+)"""")
        val questions = qPattern.findAll(json).map { it.groupValues[1] }.toList()
        val answers = aPattern.findAll(json).map { it.groupValues[1] }.toList()
        return questions.zip(answers)
    }
}