package com.example.core_ai_offline.data.repository

import com.example.core_ai_offline.data.ai.LlmInferenceDataSource
import com.example.core_ai_offline.database.dao.ChatMessageDao
import com.example.core_ai_offline.database.dao.ChatSessionDao
import com.example.core_ai_offline.database.entity.ChatMessageEntity
import com.example.core_ai_offline.database.entity.ChatSessionEntity
import com.example.core_ai_offline.domain.model.ChatSession
import com.example.core_ai_offline.domain.model.Message
import com.example.core_ai_offline.domain.model.MessageRole
import com.example.core_ai_offline.domain.repository.ChatRepository
import com.example.core_ai_offline.domain.repository.LlmRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepositoryImpl @Inject constructor(
    private val sessionDao: ChatSessionDao,
    private val messageDao: ChatMessageDao,
    private val llmDataSource: LlmInferenceDataSource
) : ChatRepository, LlmRepository {

    // ── ChatRepository ────────────────────────────────────────────────────────

    override fun getAllSessionsFlow(): Flow<List<ChatSession>> =
        sessionDao.getAllSessionsFlow().map { list -> list.map { it.toDomain() } }

    override fun getMessagesForSessionFlow(sessionId: String): Flow<List<Message>> =
        messageDao.getMessagesForSessionFlow(sessionId).map { list -> list.map { it.toDomain() } }

    override suspend fun getContextWindow(sessionId: String, limit: Int): List<Message> =
        messageDao.getLastNMessages(sessionId, limit).map { it.toDomain() }

    override suspend fun createSession(title: String): ChatSession {
        val entity = ChatSessionEntity(
            sessionId = UUID.randomUUID().toString(),
            title = title,
            createdAtMs = System.currentTimeMillis(),
            lastMessageAtMs = System.currentTimeMillis(),
            messageCount = 0
        )
        sessionDao.insertSession(entity)
        return entity.toDomain()
    }

    override suspend fun renameSession(sessionId: String, newTitle: String) {
        val existing = sessionDao.getSessionById(sessionId) ?: return
        sessionDao.updateSession(existing.copy(title = newTitle))
    }

    override suspend fun deleteSession(sessionId: String) {
        val existing = sessionDao.getSessionById(sessionId) ?: return
        sessionDao.deleteSession(existing)           // CASCADE deletes all messages automatically
    }

    override suspend fun saveMessage(
        sessionId: String,
        content: String,
        role: MessageRole,
        tokenSpeed: Float
    ): Message {
        val now = System.currentTimeMillis()
        val entity = ChatMessageEntity(
            messageId = UUID.randomUUID().toString(),
            sessionId = sessionId,
            role = role.name,
            content = content,
            timestampMs = now,
            tokenSpeed = tokenSpeed
        )
        messageDao.insertMessage(entity)
        sessionDao.bumpSessionMetadata(sessionId, now)
        return entity.toDomain()
    }

    // ── LlmRepository ─────────────────────────────────────────────────────────

    override fun streamResponse(
        sessionId: String,
        userInput: String,
        contextFetcher: suspend () -> List<Message>
    ) = llmDataSource.streamResponse(
        prompt = buildPrompt(contextFetcher, userInput, sessionId)
    )

    override suspend fun runPrompt(prompt: String): String =
        llmDataSource.runPrompt(prompt)

    override val isReady = llmDataSource.isReady

    // ── Prompt Builder ────────────────────────────────────────────────────────

    private fun buildPrompt(
        contextFetcher: suspend () -> List<Message>,
        userInput: String,
        sessionId: String
    ): String {
        // Note: contextFetcher is suspend — actual call happens inside streamResponse's
        // callbackFlow block; prompt is assembled synchronously with cached context here.
        // For v1 we pass userInput directly; full context assembly wired in SendMessageUseCase.
        return "<start_of_turn>user\n$userInput<end_of_turn>\n<start_of_turn>model\n"
    }

    // ── Mappers ───────────────────────────────────────────────────────────────

    private fun ChatSessionEntity.toDomain() = ChatSession(
        sessionId = sessionId,
        title = title,
        createdAtMs = createdAtMs,
        lastMessageAtMs = lastMessageAtMs,
        messageCount = messageCount
    )

    private fun ChatMessageEntity.toDomain() = Message(
        messageId = messageId,
        sessionId = sessionId,
        role = if (role == "USER") MessageRole.USER else MessageRole.MODEL,
        content = content,
        timestampMs = timestampMs,
        tokenSpeed = tokenSpeed
    )
}