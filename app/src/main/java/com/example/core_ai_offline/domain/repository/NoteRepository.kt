package com.example.core_ai_offline.domain.repository

import com.example.core_ai_offline.domain.model.FlashcardDeck
import com.example.core_ai_offline.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {

    fun getAllNotesFlow(): Flow<List<Note>>

    suspend fun getNoteById(noteId: String): Note?

    suspend fun createNote(title: String, rawContent: String): Note

    suspend fun updateNoteContent(noteId: String, title: String, rawContent: String)

    /**
     * Called by AI use cases after inference completes.
     * Patches only AI-generated fields — never touches rawContent.
     */
    suspend fun saveAiResults(
        noteId: String,
        summary: String,
        keywords: List<String>
    )

    suspend fun deleteNote(noteId: String)

    // ── Flashcard operations scoped under NoteRepository (same aggregate) ──

    suspend fun saveDeck(noteId: String, cards: List<Pair<String, String>>): FlashcardDeck

    fun getDeckForNoteFlow(noteId: String): Flow<FlashcardDeck?>
}