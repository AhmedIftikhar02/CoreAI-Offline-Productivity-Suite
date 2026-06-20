package com.example.core_ai_offline.database.entity


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey
    @ColumnInfo(name = "note_id")
    val noteId: String,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "raw_content")
    val rawContent: String,                        // Original user text

    @ColumnInfo(name = "ai_summary")
    val aiSummary: String = "",                    // AI-generated summary; empty until processed

    @ColumnInfo(name = "keywords_json")
    val keywordsJson: String = "[]",               // JSON array of strings; parsed by Moshi in repo layer

    @ColumnInfo(name = "created_at_ms")
    val createdAtMs: Long,

    @ColumnInfo(name = "updated_at_ms")
    val updatedAtMs: Long
)