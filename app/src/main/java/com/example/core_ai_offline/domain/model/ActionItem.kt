package com.example.core_ai_offline.domain.model

data class ActionItem(
    val itemId: String,
    val title: String,
    val priority: Priority,
    val dueAtMs: Long,              // 0L = no due date — domain rule, not nullable
    val isDone: Boolean,
    val workManagerId: String,      // Empty string = no reminder scheduled
    val createdAtMs: Long
)

enum class Priority {
    HIGH, MEDIUM, LOW;

    companion object {
        /** Safe parse — defaults to LOW instead of throwing on unknown strings from LLM output. */
        fun fromString(value: String): Priority =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: LOW
    }
}