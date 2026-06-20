package com.example.core_ai_offline.chat.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_ai_offline.common.providers.DispatcherProvider
import com.example.core_ai_offline.domain.model.MessageRole
import com.example.core_ai_offline.domain.repository.ChatRepository
import com.example.core_ai_offline.domain.repository.LlmRepository
import com.example.core_ai_offline.domain.usecase.SendMessageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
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
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
    private val llmRepository: LlmRepository,
    private val sendMessageUseCase: SendMessageUseCase,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ChatEvent>(extraBufferCapacity = 8)
    val events: SharedFlow<ChatEvent> = _events.asSharedFlow()

    /** Held so the user can cancel mid-stream via [stopGeneration]. */
    private var streamingJob: Job? = null

    init {
        observeSessions()
        observeModelReady()
    }

    // ── Session Management ────────────────────────────────────────────────────

    private fun observeSessions() {
        chatRepository.getAllSessionsFlow()
            .onEach { sessions ->
                _uiState.update { it.copy(sessions = sessions) }
                // Auto-select first session if none active yet
                if (_uiState.value.activeSessionId == null && sessions.isNotEmpty()) {
                    selectSession(sessions.first().sessionId)
                }
            }
            .catch { e -> emitError(e.message ?: "Failed to load sessions") }
            .launchIn(viewModelScope)
    }

    fun createNewSession() {
        viewModelScope.launch(dispatchers.io) {
            val session = chatRepository.createSession("New Chat")
            selectSession(session.sessionId)
        }
    }

    fun selectSession(sessionId: String) {
        _uiState.update { it.copy(activeSessionId = sessionId, messages = emptyList()) }
        observeMessages(sessionId)
    }

    fun renameSession(sessionId: String, newTitle: String) {
        viewModelScope.launch(dispatchers.io) {
            chatRepository.renameSession(sessionId, newTitle)
        }
    }

    fun deleteSession(sessionId: String) {
        viewModelScope.launch(dispatchers.io) {
            chatRepository.deleteSession(sessionId)
            _uiState.update { it.copy(activeSessionId = null, messages = emptyList()) }
            _events.emit(ChatEvent.SessionDeleted)
        }
    }

    // ── Message Observation ───────────────────────────────────────────────────

    private var messageObserverJob: Job? = null

    private fun observeMessages(sessionId: String) {
        messageObserverJob?.cancel()
        messageObserverJob = chatRepository.getMessagesForSessionFlow(sessionId)
            .onEach { messages ->
                _uiState.update { it.copy(messages = messages) }
                _events.emit(ChatEvent.ScrollToBottom)
            }
            .catch { e -> emitError(e.message ?: "Failed to load messages") }
            .launchIn(viewModelScope)
    }

    // ── Inference ─────────────────────────────────────────────────────────────

    fun sendMessage(userInput: String) {
        val sessionId = _uiState.value.activeSessionId ?: return
        if (userInput.isBlank() || _uiState.value.isStreaming) return

        streamingJob = viewModelScope.launch(dispatchers.io) {

            // 1. Persist user message immediately
            chatRepository.saveMessage(
                sessionId = sessionId,
                content = userInput.trim(),
                role = MessageRole.USER
            )

            // 2. Begin streaming — update UI token by token
            _uiState.update { it.copy(isStreaming = true, streamingToken = "") }

            var accumulated = ""
            val startMs = System.currentTimeMillis()

            sendMessageUseCase(SendMessageUseCase.Params(sessionId, userInput.trim()))
                .onEach { token ->
                    accumulated += token
                    _uiState.update { it.copy(streamingToken = accumulated) }
                    _events.emit(ChatEvent.ScrollToBottom)
                }
                .catch { e -> emitError(e.message ?: "Inference failed") }
                .collect {
                    // Collected in onEach above — no-op terminal
                }

            // 3. Compute speed + finalize state
            val elapsedSec = (System.currentTimeMillis() - startMs) / 1000f
            val speed = if (elapsedSec > 0) accumulated.split(" ").size / elapsedSec else 0f

            _uiState.update {
                it.copy(
                    isStreaming = false,
                    streamingToken = "",
                    lastTokenSpeed = speed
                )
            }
        }
    }

    fun stopGeneration() {
        streamingJob?.cancel()
        streamingJob = null
        _uiState.update { it.copy(isStreaming = false, streamingToken = "") }
    }

    // ── Model Readiness ───────────────────────────────────────────────────────

    private fun observeModelReady() {
        llmRepository.isReady
            .onEach { ready -> _uiState.update { it.copy(isModelReady = ready) } }
            .launchIn(viewModelScope)
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private suspend fun emitError(message: String) {
        _uiState.update { it.copy(isStreaming = false, errorMessage = message) }
        _events.emit(ChatEvent.ShowError(message))
    }

    fun clearError() = _uiState.update { it.copy(errorMessage = null) }
}