package com.example.core_ai_offline.database.entity


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "action_items")
data class ActionItemEntity(
    @PrimaryKey
    @ColumnInfo(name = "item_id")
    val itemId: String,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "priority")
    val priority: String,                          // "HIGH" | "MEDIUM" | "LOW"

    @ColumnInfo(name = "due_at_ms")
    val dueAtMs: Long = 0L,                        // 0 means no due date set

    @ColumnInfo(name = "is_done")
    val isDone: Boolean = false,

    @ColumnInfo(name = "work_manager_id")
    val workManagerId: String = "",                // UUID of the scheduled WorkManager request; "" if none

    @ColumnInfo(name = "created_at_ms")
    val createdAtMs: Long
)