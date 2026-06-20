package com.example.core_ai_offline.notes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_ai_offline.common.providers.DispatcherProvider
import com.example.core_ai_offline.domain.usecase.FixGrammarUseCase
import com.example.core_ai_offline.domain.usecase.GenerateFlashcardsUseCase
import com.example.core_ai_offline.domain.usecase.SummarizeNoteUseCase
import com.example.core_ai_offline.domain.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val noteRepository: NoteRepository,
    private val summarizeUseCase: SummarizeNoteUseCase,
    private val flashcardsUseCase: GenerateFlashcardsUseCase,
    private val grammarUseCase: FixGrammarUseCase,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<NotesEvent>(extraBufferCapacity = 8)
    val events: SharedFlow<NotesEvent> = _events.asSharedFlow()

    init { observeNotes() }

    private fun observeNotes() {
        noteRepository.getAllNotesFlow()
            .onEach { notes -> _uiState.update { it.copy(notes = notes) } }
            .catch { e -> emitError(e.message ?: "Failed to load notes") }
            .launchIn(viewModelScope)
    }

    fun selectNote(noteId: String) {
        val note = _uiState.value.notes.firstOrNull { it.noteId == noteId } ?: return
        _uiState.update { it.copy(selectedNote = note, flashcards = emptyList(), correctedText = "") }
    }

    fun createNote(title: String, content: String) {
        viewModelScope.launch(dispatchers.io) {
            noteRepository.createNote(title, content)
            _events.emit(NotesEvent.NoteSaved)
        }
    }

    fun updateNote(noteId: String, title: String, content: String) {
        viewModelScope.launch(dispatchers.io) {
            noteRepository.updateNoteContent(noteId, title, content)
            _events.emit(NotesEvent.NoteSaved)
        }
    }

    fun deleteNote(noteId: String) {
        viewModelScope.launch(dispatchers.io) {
            noteRepository.deleteNote(noteId)
            _uiState.update { it.copy(selectedNote = null) }
        }
    }

    fun summarizeNote() {
        val noteId = _uiState.value.selectedNote?.noteId ?: return
        viewModelScope.launch(dispatchers.io) {
            _uiState.update { it.copy(isRunningAi = true) }
            runCatching { summarizeUseCase(noteId) }
                .onSuccess { result ->
                    // Note list updates via Flow; just signal UI
                    _uiState.update { it.copy(isRunningAi = false) }
                    _events.emit(NotesEvent.AiResultReady)
                }
                .onFailure { e -> emitError(e.message ?: "Summarization failed") }
        }
    }

    fun generateFlashcards() {
        val noteId = _uiState.value.selectedNote?.noteId ?: return
        viewModelScope.launch(dispatchers.io) {
            _uiState.update { it.copy(isRunningAi = true) }
            runCatching { flashcardsUseCase(noteId) }
                .onSuccess { deck ->
                    _uiState.update { it.copy(isRunningAi = false, flashcards = deck.cards) }
                    _events.emit(NotesEvent.AiResultReady)
                }
                .onFailure { e -> emitError(e.message ?: "Flashcard generation failed") }
        }
    }

    fun fixGrammar() {
        val content = _uiState.value.selectedNote?.rawContent ?: return
        viewModelScope.launch(dispatchers.io) {
            _uiState.update { it.copy(isRunningAi = true) }
            runCatching { grammarUseCase(content) }
                .onSuccess { corrected ->
                    _uiState.update { it.copy(isRunningAi = false, correctedText = corrected) }
                    _events.emit(NotesEvent.AiResultReady)
                }
                .onFailure { e -> emitError(e.message ?: "Grammar fix failed") }
        }
    }

    fun clearError() = _uiState.update { it.copy(errorMessage = null) }

    private suspend fun emitError(message: String) {
        _uiState.update { it.copy(isRunningAi = false, errorMessage = message) }
        _events.emit(NotesEvent.ShowError(message))
    }
}