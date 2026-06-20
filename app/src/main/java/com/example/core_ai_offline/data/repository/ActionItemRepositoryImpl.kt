package com.example.core_ai_offline.data.repository

import com.example.core_ai_offline.database.dao.ActionItemDao
import com.example.core_ai_offline.database.entity.ActionItemEntity
import com.example.core_ai_offline.domain.model.ActionItem
import com.example.core_ai_offline.domain.model.Priority
import com.example.core_ai_offline.domain.repository.ActionItemRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ActionItemRepositoryImpl @Inject constructor(
    private val dao: ActionItemDao
) : ActionItemRepository {

    override fun getPendingItemsFlow(): Flow<List<ActionItem>> =
        dao.getPendingItemsFlow().map { list -> list.map { it.toDomain() } }

    override suspend fun saveItems(items: List<ActionItem>) =
        dao.insertItems(items.map { it.toEntity() })

    override suspend fun markDone(itemId: String) = dao.markDone(itemId)

    override suspend fun getItemById(itemId: String): ActionItem? =
        dao.getItemById(itemId)?.toDomain()

    override suspend fun attachWorkManagerId(itemId: String, workManagerId: String) {
        val existing = dao.getItemById(itemId) ?: return
        dao.updateItem(existing.copy(workManagerId = workManagerId))
    }

    override suspend fun clearCompleted() = dao.clearCompletedItems()

    // ── Mappers ───────────────────────────────────────────────────────────────

    private fun ActionItemEntity.toDomain() = ActionItem(
        itemId = itemId,
        title = title,
        priority = Priority.fromString(priority),
        dueAtMs = dueAtMs,
        isDone = isDone,
        workManagerId = workManagerId,
        createdAtMs = createdAtMs
    )

    private fun ActionItem.toEntity() = ActionItemEntity(
        itemId = itemId,
        title = title,
        priority = priority.name,
        dueAtMs = dueAtMs,
        isDone = isDone,
        workManagerId = workManagerId,
        createdAtMs = createdAtMs
    )
}