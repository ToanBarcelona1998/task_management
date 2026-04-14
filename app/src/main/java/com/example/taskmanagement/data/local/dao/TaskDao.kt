package com.example.taskmanagement.data.local.dao

import androidx.room.*
import com.example.taskmanagement.data.local.entities.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    // --- Tasks ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Transaction
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<TaskWithGroup>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: Long): TaskWithNotes?

    @Transaction
    @Query("SELECT * FROM tasks WHERE status = :status")
    fun getTasksByStatus(status: String): Flow<List<TaskWithGroup>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE groupId = :groupId")
    fun getTasksByGroup(groupId: Long): Flow<List<TaskWithGroup>>

    // --- Task Groups ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGroup(group: TaskGroupEntity): Long

    @Query("SELECT * FROM task_groups")
    fun getAllGroups(): Flow<List<TaskGroupEntity>>

    // --- Notes ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Query("SELECT * FROM task_notes WHERE taskId = :taskId ORDER BY createdAt DESC")
    fun getNotesForTask(taskId: Long): Flow<List<NoteEntity>>
}
