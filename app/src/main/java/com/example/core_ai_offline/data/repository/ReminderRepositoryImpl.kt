package com.example.core_ai_offline.data.repository

import android.content.Context
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.core_ai_offline.domain.repository.ReminderRepository
import com.example.core_ai_offline.worker.ReminderWorker
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReminderRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ReminderRepository {

    override suspend fun scheduleReminder(
        itemId: String,
        title: String,
        dueAtMs: Long
    ): String {
        val delayMs = (dueAtMs - System.currentTimeMillis()).coerceAtLeast(0L)

        val inputData = Data.Builder()
            .putString(ReminderWorker.KEY_ITEM_ID, itemId)
            .putString(ReminderWorker.KEY_ITEM_TITLE, title)
            .build()

        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayMs, TimeUnit.MILLISECONDS)
            .setInputData(inputData)
            .build()

        WorkManager.getInstance(context).enqueue(request)

        return request.id.toString()        // UUID returned → stored in ActionItemEntity
    }

    override suspend fun cancelReminder(workManagerId: String) {
        WorkManager.getInstance(context)
            .cancelWorkById(java.util.UUID.fromString(workManagerId))
    }
}