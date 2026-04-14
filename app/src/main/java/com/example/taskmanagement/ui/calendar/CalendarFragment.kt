package com.example.taskmanagement.ui.calendar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.fragment.app.Fragment
import com.example.taskmanagement.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

class CalendarFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TaskManagementTheme {
                    CalendarScreen()
                }
            }
        }
    }

    @Composable
    fun CalendarScreen() {
        var selectedDate by remember { mutableStateOf(Calendar.getInstance()) }
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(16.dp)
        ) {
            Text(
                text = "Calendar",
                style = MaterialTheme.typography.headlineMedium,
                color = OnSurface,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            DaysRow(selectedDate) { selectedDate = it }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Tasks for Today",
                style = MaterialTheme.typography.titleLarge,
                color = OnSurface,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Dummy content for now
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(3) { i ->
                    TimelineItem("Task ${i+1}", "10:00 AM", i == 0)
                }
            }
        }
    }

    @Composable
    fun DaysRow(selectedDate: Calendar, onDateSelected: (Calendar) -> Unit) {
        val days = remember {
            (0..14).map { 
                val cal = Calendar.getInstance()
                cal.add(Calendar.DAY_OF_YEAR, it)
                cal
            }
        }
        
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(days) { date ->
                val isSelected = isSameDay(date, selectedDate)
                DayChip(date, isSelected) { onDateSelected(date) }
            }
        }
    }

    @Composable
    fun DayChip(calendar: Calendar, isSelected: Boolean, onClick: () -> Unit) {
        val dayName = SimpleDateFormat("EEE", Locale.getDefault()).format(calendar.time)
        val dayNum = SimpleDateFormat("d", Locale.getDefault()).format(calendar.time)
        
        Surface(
            modifier = Modifier.width(60.dp).background(Color.Transparent),
            onClick = onClick,
            color = if (isSelected) Primary else Surface,
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(dayName, color = if (isSelected) Color.White else OnSurfaceVariant, fontSize = 12.sp)
                Text(dayNum, color = if (isSelected) Color.White else OnSurface, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }

    @Composable
    fun TimelineItem(title: String, time: String, isActive: Boolean) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(if (isActive) Primary else OnSurfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(100.dp))
                )
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(OnSurfaceVariant.copy(alpha = 0.1f))
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.padding(bottom = 24.dp)) {
                Text(time, color = OnSurfaceVariant, fontSize = 12.sp)
                Text(title, color = OnSurface, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }

    private fun isSameDay(cal1: Calendar, cal2: Calendar): Boolean {
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }
}
