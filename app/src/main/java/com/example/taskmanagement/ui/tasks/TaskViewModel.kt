package com.example.taskmanagement.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanagement.data.local.entities.TaskWithGroup
import com.example.taskmanagement.domain.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

data class TaskListUiState(
    val tasks: List<TaskWithGroup> = emptyList(),
    val filteredTasks: List<TaskWithGroup> = emptyList(),
    val selectedStatus: String? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskListUiState())
    val uiState: StateFlow<TaskListUiState> = _uiState.asStateFlow()

    init {
        repository.getAllTasks()
            .onEach { tasks ->
                _uiState.update { it.copy(tasks = tasks, filteredTasks = filterTasks(tasks, it.selectedStatus), isLoading = false) }
            }
            .launchIn(viewModelScope)
    }

    fun filterByStatus(status: String?) {
        _uiState.update { 
            it.copy(
                selectedStatus = status,
                filteredTasks = filterTasks(it.tasks, status)
            )
        }
    }

    private fun filterTasks(tasks: List<TaskWithGroup>, status: String?): List<TaskWithGroup> {
        return if (status == null) tasks else tasks.filter { it.task.status == status }
    }
}
