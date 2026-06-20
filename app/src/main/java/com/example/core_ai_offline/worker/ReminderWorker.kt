package com.example.core_ai_offline.worker


import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.core_ai_offline.MainActivity
import com.example.core_ai_offline.R
import com.example.core_ai_offline.domain.repository.ActionItemRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class ReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val actionItemRepository: ActionItemRepository
) : CoroutineWorker(context, params) {

    companion object {
        const val KEY_ITEM_ID    = "item_id"
        const val KEY_ITEM_TITLE = "item_title"
        const val CHANNEL_ID     = "core_ai_reminders"
        const val CHANNEL_NAME   = "Task Reminders"
    }

    override suspend fun doWork(): Result {
        val itemId    = inputData.getString(KEY_ITEM_ID)    ?: return Result.failure()
        val itemTitle = inputData.getString(KEY_ITEM_TITLE) ?: return Result.failure()

        createNotificationChannel()
        showNotification(itemId, itemTitle)

        return Result.success()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "CoreAI task due reminders"
            }
            val nm = applicationContext
                .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            nm.createNotificationChannel(channel)
        }
    }

    private fun showNotification(itemId: String, title: String) {
        val nm = applicationContext
            .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Tap notification → open app
        val openIntent = PendingIntent.getActivity(
            applicationContext,
            itemId.hashCode(),
            Intent(applicationContext, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // "Mark Done" action inside notification
        val markDoneIntent = PendingIntent.getBroadcast(
            applicationContext,
            itemId.hashCode() + 1,
            Intent("com.example.core_ai_offline.MARK_DONE").apply {
                putExtra(KEY_ITEM_ID, itemId)
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle("Task Due: $title")
            .setContentText("Tap to open CoreAI")
            .setContentIntent(openIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .addAction(
                android.R.drawable.checkbox_on_background,
                "Mark Done",
                markDoneIntent
            )
            .build()

        nm.notify(itemId.hashCode(), notification)
    }
}