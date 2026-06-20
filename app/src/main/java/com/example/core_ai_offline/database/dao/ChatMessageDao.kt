package com.example.core_ai_offline.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core_ai_offline.database.entity.ChatMessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatMessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessageEntity)

    /** Stream all messages for an open session, oldest first — drives the chat RecyclerView. */
    @Query("""
        SELECT * FROM chat_messages
        WHERE session_id = :sessionId
        ORDER BY timestamp_ms ASC
    """)
    fun getMessagesForSessionFlow(sessionId: String): Flow<List<ChatMessageEntity>>

    /**
     * Sliding-window context fetch — returns the last [limit] messages for prompt assembly.
     * Inner query orders ASC so the final list is chronological for the LLM prompt builder.
     */
    @Query("""
        SELECT * FROM (
            SELECT * FROM chat_messages
            WHERE session_id = :sessionId
            ORDER BY timestamp_ms DESC
            LIMIT :limit
        ) ORDER BY timestamp_ms ASC
    """)
    suspend fun getLastNMessages(sessionId: String, limit: Int = 7): List<ChatMessageEntity>

    @Query("DELETE FROM chat_messages WHERE session_id = :sessionId")
    suspend fun deleteMessagesForSession(sessionId: String)

    @Query("SELECT COUNT(*) FROM chat_messages WHERE session_id = :sessionId")
    suspend fun getMessageCount(sessionId: String): Int
}