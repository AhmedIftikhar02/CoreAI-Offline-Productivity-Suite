package com.example.core_ai_offline.voice.presentation


import com.example.core_ai_offline.domain.model.ActionItem

data class VoiceUiState(
    val pendingItems: List<ActionItem> = emptyList(),
    val transcript: String = "",

    val isListening: Boolean = false,
    val isParsing: Boolean = false,         // LLM parsing in progress after recording stops
    val errorMessage: String? = null
)

sealed class VoiceEvent {
    data class ShowError(val message: String) : VoiceEvent()
    data object ParseComplete : VoiceEvent()
    data object ReminderScheduled : VoiceEvent()
}