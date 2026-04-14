package com.example.taskmanagement.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.taskmanagement.domain.repository.TaskRepository
import com.example.taskmanagement.utils.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first
import java.util.*

@HiltWorker
class DeadlineWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val repository: TaskRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val notificationHelper = NotificationHelper(applicationContext)
        val currentTime = System.currentTimeMillis()
        val upcomingTime = currentTime + (2 * 60 * 60 * 1000) // Next 2 hours

        // Fetch all tasks from repository
        val tasks = repository.getAllTasks().first()
        
        tasks.forEach { taskWithGroup ->
            val task = taskWithGroup.task
            if (task.status != "DONE" && task.endDate in currentTime..upcomingTime) {
                notificationHelper.showDeadlineNotification(
                    task.name,
                    "Your task is due soon at ${Date(task.endDate)}"
                )
            } else if (task.status != "DONE" && task.endDate < currentTime) {
                notificationHelper.showDeadlineNotification(
                    task.name,
                    "This task is OVERDUE!"
                )
            }
        }

        return Result.success()
    }
}
