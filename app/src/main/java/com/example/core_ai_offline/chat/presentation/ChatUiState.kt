package com.example.core_ai_offline.chat.presentation

import com.example.core_ai_offline.domain.model.ChatSession
import com.example.core_ai_offline.domain.model.Message

/**
 * Full UI state for the Chat screen.
 * A single StateFlow<ChatUiState> drives the entire fragment —
 * no separate loading/error booleans scattered across the ViewModel.
 */
data class ChatUiState(
    val sessions: List<ChatSession> = emptyList(),
    val activeSessionId: String? = null,
    val messages: List<Message> = emptyList(),

    /** Accumulates streaming tokens before the final message is persisted. */
    val streamingToken: String = "",
    val isStreaming: Boolean = false,

    val isModelReady: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    /** Tok/s displayed in the status chip during and after generation. */
    val lastTokenSpeed: Float = 0f
) {
    val activeSession: ChatSession?
        get() = sessions.firstOrNull { it.sessionId == activeSessionId }

    val hasActiveSession: Boolean
        get() = activeSessionId != null
}

/** One-shot events that must not be re-delivered on recomposition. */
sealed class ChatEvent {
    data class ShowError(val message: String) : ChatEvent()
    data object ScrollToBottom : ChatEvent()
    data object SessionDeleted : ChatEvent()
}