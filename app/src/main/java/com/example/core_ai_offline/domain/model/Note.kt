package com.example.core_ai_offline.domain.model

data class Note(
    val noteId: String,
    val title: String,
    val rawContent: String,
    val aiSummary: String,          // Empty string until AI processes it — never null
    val keywords: List<String>,     // Already deserialized by repo layer — UI never sees raw JSON
    val createdAtMs: Long,
    val updatedAtMs: Long
)

data class Flashcard(
    val question: String,
    val answer: String
)

data class FlashcardDeck(
    val deckId: String,
    val sourceNoteId: String,
    val cards: List<Flashcard>,     // Already deserialized — UI never touches cardsJson
    val createdAtMs: Long
)