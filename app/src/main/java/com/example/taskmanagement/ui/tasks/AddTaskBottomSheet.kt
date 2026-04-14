package com.example.taskmanagement.ui.tasks

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.viewModels
import com.example.taskmanagement.data.local.entities.TaskGroupEntity
import com.example.taskmanagement.ui.theme.*
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddTaskBottomSheet : BottomSheetDialogFragment() {

    private val viewModel: TaskActionViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TaskManagementTheme {
                    val groups by viewModel.groups.collectAsState()
                    AddTaskScreen(
                        groups = groups,
                        onAddTask = { name, desc, groupId ->
                            viewModel.addTask(name, desc, groupId, System.currentTimeMillis() + 86400000)
                            dismiss()
                        }
                    )
                }
            }
        }
    }

    @Composable
    fun AddTaskScreen(
        groups: List<TaskGroupEntity>,
        onAddTask: (String, String, Long) -> Unit
    ) {
        var name by remember { mutableStateOf("") }
        var desc by remember { mutableStateOf("") }
        var selectedGroupId by remember { mutableStateOf<Long?>(null) }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Surface, RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .padding(24.dp)
        ) {
            Text(
                "Create New Task",
                color = OnSurface,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Task Name") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedTextColor = OnSurface,
                    focusedTextColor = OnSurface
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = desc,
                onValueChange = { desc = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedTextColor = OnSurface,
                    focusedTextColor = OnSurface
                )
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Select Group", color = OnSurfaceVariant, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(groups) { group ->
                    GroupChip(
                        name = group.name,
                        isSelected = selectedGroupId == group.id,
                        onClick = { selectedGroupId = group.id }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { 
                    if (name.isNotEmpty() && selectedGroupId != null) {
                        onAddTask(name, desc, selectedGroupId!!)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Create Task", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }

    @Composable
    fun GroupChip(name: String, isSelected: Boolean, onClick: () -> Unit) {
        Surface(
            modifier = Modifier.clickable { onClick() },
            color = if (isSelected) Primary else Background,
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = name,
                color = if (isSelected) Color.White else OnSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                fontSize = 14.sp
            )
        }
    }
}
