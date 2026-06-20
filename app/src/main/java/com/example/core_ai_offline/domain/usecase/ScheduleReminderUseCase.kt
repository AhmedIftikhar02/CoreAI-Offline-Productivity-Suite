package com.example.core_ai_offline.domain.usecase


import com.example.core_ai_offline.domain.repository.ActionItemRepository
import com.example.core_ai_offline.domain.repository.ReminderRepository
import javax.inject.Inject

/**
 * Domain use case — delegates actual WorkManager scheduling to [ReminderRepository]
 * so the domain layer never imports androidx.work.
 */
class ScheduleReminderUseCase @Inject constructor(
    private val reminderRepository: ReminderRepository,
    private val actionItemRepository: ActionItemRepository
) {
    data class Params(val itemId: String, val title: String, val dueAtMs: Long)

    suspend operator fun invoke(params: Params) {
        if (params.dueAtMs <= 0L) return         // No due date — nothing to schedule

        val workId = reminderRepository.scheduleReminder(
            itemId = params.itemId,
            title = params.title,
            dueAtMs = params.dueAtMs
        )
        actionItemRepository.attachWorkManagerId(
            itemId = params.itemId,
            workManagerId = workId
        )
    }
}