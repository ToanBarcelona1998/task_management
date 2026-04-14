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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
class AddGroupFragment : Fragment() {

    private val viewModel: TaskActionViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TaskManagementTheme {
                    var name by remember { mutableStateOf("") }
                    var selectedColor by remember { mutableStateOf("#6366F1") }
                    
                    AddGroupScreen(
                        name = name,
                        onNameChange = { name = it },
                        selectedColor = selectedColor,
                        onColorSelected = { selectedColor = it },
                        onSave = {
                            if (name.isNotEmpty()) {
                                viewModel.addGroup(name, selectedColor)
                                findNavController().popBackStack()
                            }
                        },
                        onBack = { findNavController().popBackStack() }
                    )
                }
            }
        }
    }

    @Composable
    fun AddGroupScreen(
        name: String,
        onNameChange: (String) -> Unit,
        selectedColor: String,
        onColorSelected: (String) -> Unit,
        onSave: () -> Unit,
        onBack: () -> Unit
    ) {
        val colors = listOf("#6366F1", "#EC4899", "#10B981", "#F59E0B", "#3B82F6", "#8B5CF6")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(24.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("< Back", color = Primary)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                "Create Task Group",
                style = MaterialTheme.typography.headlineMedium,
                color = OnSurface,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                label = { Text("Group Name") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedTextColor = OnSurface,
                    focusedTextColor = OnSurface
                )
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Select Color", color = OnSurfaceVariant, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(12.dp))
            
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(colors) { hex ->
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(android.graphics.Color.parseColor(hex)))
                            .clickable { onColorSelected(hex) }
                            .padding(4.dp)
                    ) {
                        if (selectedColor == hex) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.3f))
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Save Group", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
