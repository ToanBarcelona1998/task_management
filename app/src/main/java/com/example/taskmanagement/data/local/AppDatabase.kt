package com.example.taskmanagement.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.taskmanagement.data.local.dao.TaskDao
import com.example.taskmanagement.data.local.entities.NoteEntity
import com.example.taskmanagement.data.local.entities.TaskEntity
import com.example.taskmanagement.data.local.entities.TaskGroupEntity

@Database(
    entities = [
        TaskEntity::class,
        TaskGroupEntity::class,
        NoteEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val taskDao: TaskDao
}
