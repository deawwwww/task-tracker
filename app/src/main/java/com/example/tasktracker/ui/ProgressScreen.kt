package com.example.tasktracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsMartialArts
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tasktracker.dataBase.TaskCompleteHistory
import com.example.tasktracker.dataBase.TaskRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(repository: TaskRepository) {
    val tasksRecords by repository.allTasksRecords.collectAsState(initial = emptyList())

    Scaffold(
        containerColor = Color(0xFFF4F6F9),
        topBar = {
            TopAppBar(
                title = { Text("Прогресс") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF4F6F9))
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Общий обзор", color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
                    Text("120", style = MaterialTheme.typography.headlineLarge)
                    Text("Привычек выполнено", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("July", color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
                    Text("85%", style = MaterialTheme.typography.headlineLarge)
                    Text("Процент выполнения", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Прогресс привычек", style = MaterialTheme.typography.titleMedium)
                Text("Month", color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(tasksRecords) { record ->
                    ProgressItem(record)
                }
            }
        }
    }
}
@Composable
fun ProgressItem(record: TaskCompleteHistory) {
    val completedDays = record.completeRecords.size
    val totalDays = 31
    val progressFraction = (completedDays.toFloat() / totalDays.toFloat()).coerceIn(0f, 1f)
    val (iconVector, color) = getIconAndColor(record.task.icon)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(100.dp))
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progressFraction)
                .fillMaxHeight()
                .background(color.copy(alpha = 0.35f))
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(color.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconVector,
                        contentDescription = null,
                        tint = color,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = record.task.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black
                )
            }
            Text(
                text = "$completedDays/$totalDays дней",
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )
        }
    }
}
fun getIconAndColor(iconName: String): Pair<androidx.compose.ui.graphics.vector.ImageVector, Color> {
    return when (iconName) {
        "FitnessCenter" -> Pair(Icons.Default.FitnessCenter, Color(0xFF81C784))
        "AccountTree" -> Pair(Icons.Default.AccountTree, Color(0xFF64B5F6))
        "SportsMartialArts" -> Pair(Icons.Default.SportsMartialArts, Color(0xFFBA68C8))
        "MenuBook" -> Pair(Icons.Default.MenuBook, Color(0xFFFFD54F))
        "SelfImprovement" -> Pair(Icons.Default.SelfImprovement, Color(0xFFAED581))
        else -> Pair(Icons.Default.CheckCircle, Color.Gray)
    }
}