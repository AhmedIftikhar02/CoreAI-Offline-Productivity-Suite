package com.example.core_ai_offline.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.core_ai_offline.database.entity.ActionItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ActionItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ActionItemEntity>)   // Batch insert from LLM parse result

    @Update
    suspend fun updateItem(item: ActionItemEntity)

    /** All pending items, sorted by priority weight then due date. */
    @Query("""
        SELECT * FROM action_items
        WHERE is_done = 0
        ORDER BY
            CASE priority WHEN 'HIGH' THEN 1 WHEN 'MEDIUM' THEN 2 ELSE 3 END ASC,
            due_at_ms ASC
    """)
    fun getPendingItemsFlow(): Flow<List<ActionItemEntity>>

    @Query("UPDATE action_items SET is_done = 1 WHERE item_id = :itemId")
    suspend fun markDone(itemId: String)

    @Query("SELECT * FROM action_items WHERE item_id = :itemId")
    suspend fun getItemById(itemId: String): ActionItemEntity?

    @Query("DELETE FROM action_items WHERE is_done = 1")
    suspend fun clearCompletedItems()
}