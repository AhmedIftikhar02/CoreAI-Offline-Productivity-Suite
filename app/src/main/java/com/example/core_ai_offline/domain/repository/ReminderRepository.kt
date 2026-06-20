package com.example.core_ai_offline.domain.repository


interface ReminderRepository {
    /** Schedules a WorkManager one-time request. Returns the WorkManager UUID string. */
    suspend fun scheduleReminder(itemId: String, title: String, dueAtMs: Long): String

    /** Cancels a previously scheduled reminder by its WorkManager UUID. */
    suspend fun cancelReminder(workManagerId: String)
}