package com.example.core_ai_offline.domain.model

data class ChatSession(
    val sessionId: String,
    val title: String,
    val createdAtMs: Long,
    val lastMessageAtMs: Long,
    val messageCount: Int
)

data class Message(
    val messageId: String,
    val sessionId: String,
    val role: MessageRole,
    val content: String,
    val timestampMs: Long,
    val tokenSpeed: Float       // 0f for user messages
)

enum class MessageRole {
    USER, MODEL
}