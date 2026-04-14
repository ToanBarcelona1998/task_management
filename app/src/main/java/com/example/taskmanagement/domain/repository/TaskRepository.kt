package com.example.taskmanagement.domain.repository

import com.example.taskmanagement.data.local.entities.*
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    // Tasks
    fun getAllTasks(): Flow<List<TaskWithGroup>>
    fun getTasksByStatus(status: String): Flow<List<TaskWithGroup>>
    fun getTasksByGroup(groupId: Long): Flow<List<TaskWithGroup>>
    suspend fun getTaskById(taskId: Long): TaskWithNotes?
    suspend fun addTask(task: TaskEntity): Long
    suspend fun updateTask(task: TaskEntity)
    suspend fun deleteTask(task: TaskEntity)

    // Groups
    fun getAllGroups(): Flow<List<TaskGroupEntity>>
    suspend fun addGroup(group: TaskGroupEntity): Long

    // Notes
    fun getNotesByTaskId(taskId: Long): Flow<List<NoteEntity>>
    suspend fun addNote(note: NoteEntity)
}
