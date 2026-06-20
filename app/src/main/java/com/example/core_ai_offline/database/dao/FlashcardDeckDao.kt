package com.example.core_ai_offline.database.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core_ai_offline.database.entity.FlashcardDeckEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FlashcardDeckDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeck(deck: FlashcardDeckEntity)

    /** One note → one deck (FK CASCADE handles deletion). Live stream for review screen. */
    @Query("SELECT * FROM flashcard_decks WHERE source_note_id = :noteId")
    fun getDeckForNoteFlow(noteId: String): Flow<FlashcardDeckEntity?>

    @Query("SELECT * FROM flashcard_decks WHERE deck_id = :deckId")
    suspend fun getDeckById(deckId: String): FlashcardDeckEntity?

    @Query("DELETE FROM flashcard_decks WHERE source_note_id = :noteId")
    suspend fun deleteDeckForNote(noteId: String)
}