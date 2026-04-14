package com.example.taskmanagement.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import com.example.taskmanagement.ui.theme.*

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                TaskManagementTheme {
                    ProfileScreen()
                }
            }
        }
    }

    @Composable
    fun ProfileScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Primary),
                contentAlignment = Alignment.Center
            ) {
                Text("TV", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Toan Barcelona", color = OnSurface, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("toan@example.com", color = OnSurfaceVariant, fontSize = 14.sp)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            StatsRow()
            
            Spacer(modifier = Modifier.height(32.dp))
            
            SettingItem("My Account")
            SettingItem("Notifications")
            SettingItem("Privacy Policy")
            SettingItem("Logout", color = Color.Red)
        }
    }

    @Composable
    fun StatsRow() {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard("Completed", "12", Modifier.weight(1f))
            StatCard("Pending", "5", Modifier.weight(1f))
        }
    }

    @Composable
    fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
        Card(
            modifier = modifier,
            colors = CardDefaults.cardColors(containerColor = Surface),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(value, color = Primary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(label, color = OnSurfaceVariant, fontSize = 12.sp)
            }
        }
    }

    @Composable
    fun SettingItem(title: String, color: Color = OnSurface) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            color = Surface,
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(title, color = color, fontWeight = FontWeight.Medium)
                Text(">", color = OnSurfaceVariant)
            }
        }
    }
}
