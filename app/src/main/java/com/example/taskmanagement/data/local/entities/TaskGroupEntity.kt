package com.example.taskmanagement.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "task_groups")
data class TaskGroupEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val colorHex: String, // Màu sắc dạng Hex (ví dụ #6366F1)
    val iconName: String  // Tên icon để hiển thị
)
