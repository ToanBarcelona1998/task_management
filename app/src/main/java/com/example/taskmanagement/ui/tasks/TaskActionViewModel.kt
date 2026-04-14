package com.example.taskmanagement.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanagement.data.local.entities.TaskEntity
import com.example.taskmanagement.data.local.entities.TaskGroupEntity
import com.example.taskmanagement.domain.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskActionViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    private val _groups = MutableStateFlow<List<TaskGroupEntity>>(emptyList())
    val groups: StateFlow<List<TaskGroupEntity>> = _groups.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllGroups().collect {
                _groups.value = it
            }
        }
    }

    fun addTask(
        name: String,
        description: String,
        groupId: Long,
        endDate: Long,
        status: String = "TODO"
    ) {
        viewModelScope.launch {
            val task = TaskEntity(
                groupId = groupId,
                name = name,
                description = description,
                createdAt = System.currentTimeMillis(),
                endDate = endDate,
                status = status,
                progress = 0
            )
            repository.addTask(task)
        }
    }

    fun addGroup(name: String, color: String) {
        viewModelScope.launch {
            val group = TaskGroupEntity(name = name, colorHex = color, iconName = "folder")
            repository.addGroup(group)
        }
    }
}
