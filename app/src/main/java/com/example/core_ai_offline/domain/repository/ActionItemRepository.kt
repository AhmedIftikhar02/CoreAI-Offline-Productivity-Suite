package com.example.core_ai_offline.domain.repository

import com.example.core_ai_offline.domain.model.ActionItem
import com.example.core_ai_offline.domain.model.Priority
import kotlinx.coroutines.flow.Flow

interface ActionItemRepository {

    fun getPendingItemsFlow(): Flow<List<ActionItem>>

    suspend fun saveItems(items: List<ActionItem>)

    suspend fun markDone(itemId: String)

    suspend fun getItemById(itemId: String): ActionItem?

    suspend fun attachWorkManagerId(itemId: String, workManagerId: String)

    suspend fun clearCompleted()
}