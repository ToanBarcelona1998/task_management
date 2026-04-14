package com.example.taskmanagement.ui.tasks

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.taskmanagement.ui.theme.*
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TaskDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TaskManagementTheme {
                    TaskDetailScreen(
                        onBack = { findNavController().popBackStack() }
                    )
                }
            }
        }
    }

    @Composable
    fun TaskDetailScreen(onBack: () -> Unit) {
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
                text = "Develop Landing Page",
                style = MaterialTheme.typography.headlineMedium,
                color = OnSurface,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Surface(
                color = Primary.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "Work",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    color = Primary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            DetailItem("Description", "Create a responsive landing page for the new project using React and Tailwind CSS.")
            DetailItem("Deadline", "April 20, 2026")
            DetailItem("Status", "IN PROGRESS")
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Notes", color = OnSurface, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            NoteItem("Checked the latest design assets.")
            NoteItem("Waiting for API documentation.")
        }
    }

    @Composable
    fun DetailItem(label: String, value: String) {
        Column(modifier = Modifier.padding(vertical = 12.dp)) {
            Text(label, color = OnSurfaceVariant, fontSize = 14.sp)
            Text(value, color = OnSurface, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
    }

    @Composable
    fun NoteItem(text: String) {
        Surface(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            color = Surface,
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text, color = OnSurface, modifier = Modifier.padding(16.dp), fontSize = 14.sp)
        }
    }
}
