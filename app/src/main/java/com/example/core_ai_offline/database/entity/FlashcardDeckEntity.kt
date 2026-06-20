package com.example.core_ai_offline.database.entity


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "flashcard_decks",
    foreignKeys = [
        ForeignKey(
            entity = NoteEntity::class,
            parentColumns = ["note_id"],
            childColumns = ["source_note_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["source_note_id"])]
)
data class FlashcardDeckEntity(
    @PrimaryKey
    @ColumnInfo(name = "deck_id")
    val deckId: String,

    @ColumnInfo(name = "source_note_id")
    val sourceNoteId: String,                      // FK → NoteEntity.noteId

    @ColumnInfo(name = "cards_json")
    val cardsJson: String,                         // JSON array of {question, answer} objects via Moshi

    @ColumnInfo(name = "created_at_ms")
    val createdAtMs: Long
)