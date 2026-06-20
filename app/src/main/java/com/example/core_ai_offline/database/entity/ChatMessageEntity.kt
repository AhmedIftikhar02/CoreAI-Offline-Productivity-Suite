package com.example.core_ai_offline.database.entity


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "chat_messages",
    foreignKeys = [
        ForeignKey(
            entity = ChatSessionEntity::class,
            parentColumns = ["session_id"],
            childColumns = ["session_id"],
            onDelete = ForeignKey.CASCADE          // Deleting a session wipes all its messages
        )
    ],
    indices = [Index(value = ["session_id"])]       // Mandatory — prevents full-table scan on FK joins
)
data class ChatMessageEntity(
    @PrimaryKey
    @ColumnInfo(name = "message_id")
    val messageId: String,                         // UUID string

    @ColumnInfo(name = "session_id")
    val sessionId: String,                         // FK → ChatSessionEntity.sessionId

    @ColumnInfo(name = "role")
    val role: String,                              // "user" | "model" — string not enum for Room compat

    @ColumnInfo(name = "content")
    val content: String,                           // Full text of the message

    @ColumnInfo(name = "timestamp_ms")
    val timestampMs: Long,                         // Insertion time, used for ordering within session

    @ColumnInfo(name = "token_speed")
    val tokenSpeed: Float = 0f                     // tok/s recorded at generation end; 0 for user msgs
)