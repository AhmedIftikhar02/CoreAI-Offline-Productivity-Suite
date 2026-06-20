package com.example.core_ai_offline.voice.presentation


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_ai_offline.common.providers.DispatcherProvider
import com.example.core_ai_offline.domain.repository.ActionItemRepository
import com.example.core_ai_offline.domain.usecase.ParseTranscriptUseCase
import com.example.core_ai_offline.domain.usecase.ScheduleReminderUseCase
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
class VoiceViewModel @Inject constructor(
    private val actionItemRepository: ActionItemRepository,
    private val parseTranscriptUseCase: ParseTranscriptUseCase,
    private val scheduleReminderUseCase: ScheduleReminderUseCase,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(VoiceUiState())
    val uiState: StateFlow<VoiceUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<VoiceEvent>(extraBufferCapacity = 8)
    val events: SharedFlow<VoiceEvent> = _events.asSharedFlow()

    init { observePendingItems() }

    private fun observePendingItems() {
        actionItemRepository.getPendingItemsFlow()
            .onEach { items -> _uiState.update { it.copy(pendingItems = items) } }
            .catch { e -> emitError(e.message ?: "Failed to load action items") }
            .launchIn(viewModelScope)
    }

    /** Called by Fragment's SpeechRecognizer callback with the final transcript string. */
    fun onTranscriptReceived(transcript: String) {
        if (transcript.isBlank()) return
        _uiState.update { it.copy(transcript = transcript, isParsing = true, isListening = false) }

        viewModelScope.launch(dispatchers.io) {
            runCatching { parseTranscriptUseCase(transcript) }
                .onSuccess {
                    _uiState.update { it.copy(isParsing = false) }
                    _events.emit(VoiceEvent.ParseComplete)
                }
                .onFailure { e -> emitError(e.message ?: "Failed to parse transcript") }
        }
    }

    fun setListening(isListening: Boolean) =
        _uiState.update { it.copy(isListening = isListening) }

    fun scheduleReminder(itemId: String) {
        val item = _uiState.value.pendingItems.firstOrNull { it.itemId == itemId } ?: return
        viewModelScope.launch(dispatchers.io) {
            runCatching {
                scheduleReminderUseCase(
                    ScheduleReminderUseCase.Params(item.itemId, item.title, item.dueAtMs)
                )
            }
                .onSuccess { _events.emit(VoiceEvent.ReminderScheduled) }
                .onFailure { e -> emitError(e.message ?: "Failed to schedule reminder") }
        }
    }

    fun markItemDone(itemId: String) {
        viewModelScope.launch(dispatchers.io) {
            actionItemRepository.markDone(itemId)
        }
    }

    fun clearCompleted() {
        viewModelScope.launch(dispatchers.io) {
            actionItemRepository.clearCompleted()
        }
    }

    fun clearError() = _uiState.update { it.copy(errorMessage = null) }

    private suspend fun emitError(message: String) {
        _uiState.update { it.copy(isParsing = false, errorMessage = message) }
        _events.emit(VoiceEvent.ShowError(message))
    }
}