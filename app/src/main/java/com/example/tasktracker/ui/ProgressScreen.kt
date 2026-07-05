package com.example.tasktracker.ui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.example.tasktracker.data.HabitRepository
import com.example.tasktracker.model.Habit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    repository: HabitRepository,
    onBackClick: () -> Unit
) {
    val habits = repository.getMockHabits()

    Scaffold(
        containerColor = Color(0xFFF4F6F9),
        topBar = {
            TopAppBar(
                title = { Text("Прогресс") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) { Icon(Icons.Default.ArrowBack, "Назад") }
                },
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
            // Верхний блок статистики
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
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

            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Прогресс привычек", style = MaterialTheme.typography.titleMedium)
                Text("Month", color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Список прогресса
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(habits) { habit ->
                    ProgressItem(habit)
                }
            }
        }
    }
}

@Composable
fun ProgressItem(habit: Habit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(habit.color.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(habit.icon, contentDescription = null, tint = habit.color, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = habit.name, style = MaterialTheme.typography.bodyMedium)
            }
            Text(text = "${habit.completedDays}/${habit.totalDays} дней", style = MaterialTheme.typography.bodySmall)
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { habit.completedDays.toFloat() / habit.totalDays.toFloat() },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = habit.color,
            trackColor = habit.color.copy(alpha = 0.2f),
            strokeCap = StrokeCap.Round
        )
    }
}