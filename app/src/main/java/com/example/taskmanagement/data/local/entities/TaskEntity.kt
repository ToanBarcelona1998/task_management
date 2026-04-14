package com.example.taskmanagement.data.local.entities

import androidx.room.*

@Entity(
    tableName = "tasks",
    foreignKeys = [
        ForeignKey(
            entity = TaskGroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["groupId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("groupId")]
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val groupId: Long,
    val name: String,
    val description: String,
    val progress: Int = 0, // 0 - 100
    val status: String,    // "TODO", "IN_PROGRESS", "DONE", "CANCEL", "NOT_COMPLETED"
    val createdAt: Long = System.currentTimeMillis(),
    val endDate: Long,
    val priority: Int = 1  // 1: Low, 2: Medium, 3: High
)
