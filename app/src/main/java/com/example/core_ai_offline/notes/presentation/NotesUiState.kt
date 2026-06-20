package com.example.core_ai_offline.notes.presentation


import com.example.core_ai_offline.domain.model.Flashcard
import com.example.core_ai_offline.domain.model.Note

data class NotesUiState(
    val notes: List<Note> = emptyList(),
    val selectedNote: Note? = null,
    val flashcards: List<Flashcard> = emptyList(),
    val correctedText: String = "",

    val isLoadingNotes: Boolean = false,
    val isRunningAi: Boolean = false,       // Spinner during summarize/flashcard/grammar calls
    val errorMessage: String? = null
)

sealed class NotesEvent {
    data class ShowError(val message: String) : NotesEvent()
    data object AiResultReady : NotesEvent()        // Triggers scroll or tab switch in Fragment
    data object NoteSaved : NotesEvent()
}