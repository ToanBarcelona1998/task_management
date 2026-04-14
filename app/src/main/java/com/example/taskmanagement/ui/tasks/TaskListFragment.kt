package com.example.taskmanagement.ui.tasks

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.taskmanagement.ui.theme.*
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TaskListFragment : Fragment() {

    private val viewModel: TaskViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TaskManagementTheme {
                    val state by viewModel.uiState.collectAsState()
                    TaskListScreen(
                        state = state,
                        onFilterSelected = { viewModel.filterByStatus(it) }
                    )
                }
            }
        }
    }

    @Composable
    fun TaskListScreen(state: TaskListUiState, onFilterSelected: (String?) -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(16.dp)
        ) {
            Text(
                text = "All Tasks",
                style = MaterialTheme.typography.headlineMedium,
                color = OnSurface,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            FilterSection(state.selectedStatus, onFilterSelected)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.filteredTasks) { taskWithGroup ->
                        TaskItem(
                            title = taskWithGroup.task.name,
                            group = taskWithGroup.group.name,
                            status = taskWithGroup.task.status,
                            color = Primary,
                            onClick = {
                                val bundle = Bundle().apply { putInt("taskId", taskWithGroup.task.id.toInt()) }
                                findNavController().navigate(com.example.taskmanagement.R.id.taskDetailFragment, bundle)
                            }
                        )
                    }
                }
            }
        }
    }

    @Composable
    fun FilterSection(selectedStatus: String?, onFilterSelected: (String?) -> Unit) {
        val filters = listOf("TODO", "IN PROGRESS", "DONE", "CANCELLED")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    label = "All",
                    isSelected = selectedStatus == null,
                    onClick = { onFilterSelected(null) }
                )
            }
            items(filters) { status ->
                FilterChip(
                    label = status,
                    isSelected = selectedStatus == status,
                    onClick = { onFilterSelected(status) }
                )
            }
        }
    }

    @Composable
    fun FilterChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
        Surface(
            modifier = Modifier.clickable { onClick() },
            color = if (isSelected) Primary else Surface,
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = label,
                color = if (isSelected) Color.White else OnSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }

    @Composable
    fun TaskItem(title: String, group: String, status: String, color: Color, onClick: () -> Unit) {
        Card(
            modifier = Modifier.fillMaxWidth().clickable { onClick() },
            colors = CardDefaults.cardColors(containerColor = Surface),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(color.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(title.take(1).uppercase(), color = color, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, color = OnSurface, fontWeight = FontWeight.Bold)
                    Text(group, color = OnSurfaceVariant, fontSize = 12.sp)
                }
                Surface(
                    color = when(status) {
                        "DONE" -> Color(0xFF10B981).copy(alpha = 0.1f)
                        "IN PROGRESS" -> Color(0xFFF59E0B).copy(alpha = 0.1f)
                        else -> OnSurfaceVariant.copy(alpha = 0.1f)
                    },
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        status,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = when(status) {
                            "DONE" -> Color(0xFF10B981)
                            "IN PROGRESS" -> Color(0xFFF59E0B)
                            else -> OnSurfaceVariant
                        },
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
