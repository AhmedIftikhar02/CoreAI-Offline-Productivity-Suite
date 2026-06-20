package com.example.core_ai_offline.database.dao


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.core_ai_offline.database.entity.ChatSessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatSessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: ChatSessionEntity)

    @Update
    suspend fun updateSession(session: ChatSessionEntity)

    @Delete
    suspend fun deleteSession(session: ChatSessionEntity)

    /** Live-updating list for the session drawer, newest first. */
    @Query("SELECT * FROM chat_sessions ORDER BY last_message_at_ms DESC")
    fun getAllSessionsFlow(): Flow<List<ChatSessionEntity>>

    @Query("SELECT * FROM chat_sessions WHERE session_id = :sessionId")
    suspend fun getSessionById(sessionId: String): ChatSessionEntity?

    @Query("DELETE FROM chat_sessions")
    suspend fun deleteAllSessions()

    /** Bump denormalized metadata after every new message without loading the full entity. */
    @Query("""
        UPDATE chat_sessions
        SET last_message_at_ms = :timestampMs,
            message_count = message_count + 1
        WHERE session_id = :sessionId
    """)
    suspend fun bumpSessionMetadata(sessionId: String, timestampMs: Long)
}