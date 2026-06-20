package com.example.core_ai_offline.domain.repository

import com.example.core_ai_offline.domain.model.ChatSession
import com.example.core_ai_offline.domain.model.Message
import com.example.core_ai_offline.domain.model.MessageRole
import kotlinx.coroutines.flow.Flow

interface ChatRepository {

    /** Live stream of all sessions — drives session list drawer. */
    fun getAllSessionsFlow(): Flow<List<ChatSession>>

    /** Live stream of messages for the active session — drives chat RecyclerView. */
    fun getMessagesForSessionFlow(sessionId: String): Flow<List<Message>>

    /**
     * Returns last [limit] messages in chronological order for LLM prompt assembly.
     * Default matches DECISION-005 sliding window of 7 turns.
     */
    suspend fun getContextWindow(sessionId: String, limit: Int = 7): List<Message>

    suspend fun createSession(title: String): ChatSession

    suspend fun renameSession(sessionId: String, newTitle: String)

    suspend fun deleteSession(sessionId: String)

    suspend fun saveMessage(
        sessionId: String,
        content: String,
        role: MessageRole,
        tokenSpeed: Float = 0f
    ): Message
}