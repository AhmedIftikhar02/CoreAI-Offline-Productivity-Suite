package com.example.core_ai_offline.data.repository

import com.example.core_ai_offline.database.dao.FlashcardDeckDao
import com.example.core_ai_offline.database.dao.NoteDao
import com.example.core_ai_offline.database.entity.FlashcardDeckEntity
import com.example.core_ai_offline.database.entity.NoteEntity
import com.example.core_ai_offline.domain.model.Flashcard
import com.example.core_ai_offline.domain.model.FlashcardDeck
import com.example.core_ai_offline.domain.model.Note
import com.example.core_ai_offline.domain.repository.NoteRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao,
    private val deckDao: FlashcardDeckDao,
    private val moshi: Moshi
) : NoteRepository {

    private val stringListAdapter by lazy {
        moshi.adapter<List<String>>(
            Types.newParameterizedType(List::class.java, String::class.java)
        )
    }

    private val cardListAdapter by lazy {
        moshi.adapter<List<Map<String, String>>>(
            Types.newParameterizedType(
                List::class.java,
                Types.newParameterizedType(Map::class.java, String::class.java, String::class.java)
            )
        )
    }

    override fun getAllNotesFlow(): Flow<List<Note>> =
        noteDao.getAllNotesFlow().map { list -> list.map { it.toDomain() } }

    override suspend fun getNoteById(noteId: String): Note? =
        noteDao.getNoteById(noteId)?.toDomain()

    override suspend fun createNote(title: String, rawContent: String): Note {
        val now = System.currentTimeMillis()
        val entity = NoteEntity(
            noteId = UUID.randomUUID().toString(),
            title = title,
            rawContent = rawContent,
            createdAtMs = now,
            updatedAtMs = now
        )
        noteDao.insertNote(entity)
        return entity.toDomain()
    }

    override suspend fun updateNoteContent(noteId: String, title: String, rawContent: String) {
        val existing = noteDao.getNoteById(noteId) ?: return
        noteDao.updateNote(
            existing.copy(
                title = title,
                rawContent = rawContent,
                updatedAtMs = System.currentTimeMillis()
            )
        )
    }

    override suspend fun saveAiResults(noteId: String, summary: String, keywords: List<String>) {
        noteDao.patchAiFields(
            noteId = noteId,
            summary = summary,
            keywordsJson = stringListAdapter.toJson(keywords),
            updatedAtMs = System.currentTimeMillis()
        )
    }

    override suspend fun deleteNote(noteId: String) {
        val existing = noteDao.getNoteById(noteId) ?: return
        noteDao.deleteNote(existing)
    }

    override suspend fun saveDeck(noteId: String, cards: List<Pair<String, String>>): FlashcardDeck {
        val now = System.currentTimeMillis()
        val cardMaps = cards.map { mapOf("question" to it.first, "answer" to it.second) }
        val entity = FlashcardDeckEntity(
            deckId = UUID.randomUUID().toString(),
            sourceNoteId = noteId,
            cardsJson = cardListAdapter.toJson(cardMaps),
            createdAtMs = now
        )
        deckDao.insertDeck(entity)
        return entity.toDomain()
    }

    override fun getDeckForNoteFlow(noteId: String): Flow<FlashcardDeck?> =
        deckDao.getDeckForNoteFlow(noteId).map { it?.toDomain() }

    // ── Mappers ───────────────────────────────────────────────────────────────

    private fun NoteEntity.toDomain() = Note(
        noteId = noteId,
        title = title,
        rawContent = rawContent,
        aiSummary = aiSummary,
        keywords = runCatching {
            stringListAdapter.fromJson(keywordsJson) ?: emptyList()
        }.getOrDefault(emptyList()),
        createdAtMs = createdAtMs,
        updatedAtMs = updatedAtMs
    )

    private fun FlashcardDeckEntity.toDomain(): FlashcardDeck {
        val cards = runCatching {
            cardListAdapter.fromJson(cardsJson)
                ?.map { Flashcard(question = it["question"] ?: "", answer = it["answer"] ?: "") }
                ?: emptyList()
        }.getOrDefault(emptyList())
        return FlashcardDeck(
            deckId = deckId,
            sourceNoteId = sourceNoteId,
            cards = cards,
            createdAtMs = createdAtMs
        )
    }
}