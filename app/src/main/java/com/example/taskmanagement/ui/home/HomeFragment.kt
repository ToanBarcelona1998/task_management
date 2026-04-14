package com.example.taskmanagement.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.taskmanagement.databinding.FragmentHomeBinding
import com.example.taskmanagement.ui.theme.*
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.composeView.setContent {
            val uiState by viewModel.uiState.collectAsState()
            TaskManagementTheme {
                DashboardScreen(uiState)
            }
        }
    }

    @Composable
    fun DashboardScreen(state: HomeUiState) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                ProgressCard(state.totalProgress)
            }
            
            item {
                Text(
                    text = "Recent Tasks",
                    style = MaterialTheme.typography.titleLarge,
                    color = OnSurface,
                    fontWeight = FontWeight.Bold
                )
            }

            if (state.tasks.isEmpty()) {
                item {
                    Text("No tasks yet. Tap + to add one!", color = OnSurfaceVariant)
                }
            } else {
                items(state.tasks) { taskWithGroup ->
                    TaskItem(
                        title = taskWithGroup.task.name,
                        group = taskWithGroup.group.name,
                        progress = taskWithGroup.task.progress,
                        onClick = {
                            val bundle = Bundle().apply { putInt("taskId", taskWithGroup.task.id.toInt()) }
                            // androidx.navigation.fragment.findNavController().navigate(com.example.taskmanagement.R.id.taskDetailFragment, bundle)
                        }
                    )
                }
            }
        }
    }

    @Composable
    fun ProgressCard(progress: Int) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Surface),
            shape = RoundedCornerShape(24.dp)
        ) {
            Row(
                modifier = Modifier.padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(100.dp)) {
                    Canvas(modifier = Modifier.size(80.dp)) {
                        drawArc(
                            color = Color(0xFF334155),
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = Primary,
                            startAngle = -90f,
                            sweepAngle = (progress * 3.6).toFloat(),
                            useCenter = false,
                            style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                    Text("$progress%", color = OnSurface, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
                
                Spacer(modifier = Modifier.width(24.dp))
                
                Column {
                    Text("Overall Progress", color = OnSurfaceVariant, fontSize = 14.sp)
                    Text("Good Job!", color = OnSurface, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    @Composable
    fun TaskItem(title: String, group: String, progress: Int, onClick: () -> Unit) {
        Surface(
            modifier = Modifier.fillMaxWidth().clickable { onClick() },
            color = Surface,
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, color = OnSurface, fontWeight = FontWeight.Bold)
                    Text(group, color = OnSurfaceVariant, fontSize = 12.sp)
                }
                Text("$progress%", color = Primary, fontWeight = FontWeight.Bold)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
