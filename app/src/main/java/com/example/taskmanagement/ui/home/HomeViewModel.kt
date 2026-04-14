package com.example.taskmanagement.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanagement.data.local.entities.TaskEntity
import com.example.taskmanagement.data.local.entities.TaskGroupEntity
import com.example.taskmanagement.data.local.entities.TaskWithGroup
import com.example.taskmanagement.domain.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val tasks: List<TaskWithGroup> = emptyList(),
    val groups: List<TaskGroupEntity> = emptyList(),
    val totalProgress: Int = 0,
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            combine(
                repository.getAllTasks(),
                repository.getAllGroups()
            ) { tasks, groups ->
                val progress = if (tasks.isNotEmpty()) {
                    tasks.sumOf { it.task.progress } / tasks.size
                } else 0
                
                HomeUiState(
                    tasks = tasks.take(5), // Hiển thị 5 task gần nhất
                    groups = groups,
                    totalProgress = progress,
                    isLoading = false
                )
            }.collect { newState ->
                _uiState.value = newState
            }
        }
    }

    fun addTask(name: String, groupId: Long, endDate: Long) {
        viewModelScope.launch {
            repository.addTask(
                TaskEntity(
                    name = name,
                    groupId = groupId,
                    description = "",
                    status = "TODO",
                    endDate = endDate
                )
            )
        }
    }
}
