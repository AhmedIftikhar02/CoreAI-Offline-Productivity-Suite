package com.example.core_ai_offline.database.dao


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.core_ai_offline.database.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Update
    suspend fun updateNote(note: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)

    @Query("SELECT * FROM notes ORDER BY updated_at_ms DESC")
    fun getAllNotesFlow(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE note_id = :noteId")
    suspend fun getNoteById(noteId: String): NoteEntity?

    /** Patch AI fields only — avoids overwriting raw user content on AI re-runs. */
    @Query("""
        UPDATE notes
        SET ai_summary = :summary,
            keywords_json = :keywordsJson,
            updated_at_ms = :updatedAtMs
        WHERE note_id = :noteId
    """)
    suspend fun patchAiFields(
        noteId: String,
        summary: String,
        keywordsJson: String,
        updatedAtMs: Long
    )
}