package com.example.taskmanagement.data.repository

import com.example.taskmanagement.data.local.dao.TaskDao
import com.example.taskmanagement.data.local.entities.*
import com.example.taskmanagement.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<TaskWithGroup>> = taskDao.getAllTasks()

    override fun getTasksByStatus(status: String): Flow<List<TaskWithGroup>> = 
        taskDao.getTasksByStatus(status)

    override fun getTasksByGroup(groupId: Long): Flow<List<TaskWithGroup>> = 
        taskDao.getTasksByGroup(groupId)

    override suspend fun getTaskById(taskId: Long): TaskWithNotes? = 
        taskDao.getTaskById(taskId)

    override suspend fun addTask(task: TaskEntity): Long = taskDao.insertTask(task)

    override suspend fun updateTask(task: TaskEntity) = taskDao.updateTask(task)

    override suspend fun deleteTask(task: TaskEntity) = taskDao.deleteTask(task)

    override fun getAllGroups(): Flow<List<TaskGroupEntity>> = taskDao.getAllGroups()

    override suspend fun addGroup(group: TaskGroupEntity): Long = taskDao.insertGroup(group)

    override fun getNotesByTaskId(taskId: Long): Flow<List<NoteEntity>> = 
        taskDao.getNotesForTask(taskId)

    override suspend fun addNote(note: NoteEntity) = taskDao.insertNote(note)
}
