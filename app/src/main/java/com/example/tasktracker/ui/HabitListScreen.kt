package com.example.tasktracker.ui




import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tasktracker.data.HabitRepository
import com.example.tasktracker.model.Habit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitListScreen(repository: HabitRepository) {
    val habits = repository.getMockHabits()

    Scaffold(
        containerColor = Color(0xFFF4F6F9), // Светло-серый фон приложения
        topBar = {
            TopAppBar(
                title = { Text("Сегодня, 2 Июля", style = MaterialTheme.typography.titleLarge) },
                // Гамбургер слева и иконка календаря справа удалены
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF4F6F9))
            )
        }
        // FloatingActionButton (плюсик) полностью удален
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(habits) { habit ->
                HabitCard(habit = habit)
            }
            item { Spacer(modifier = Modifier.height(24.dp)) } // Небольшой отступ снизу
        }
    }
}
@Composable
fun HabitCard(habit: Habit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(habit.color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(habit.icon, contentDescription = null, tint = habit.color)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = habit.name, style = MaterialTheme.typography.bodyLarge)
                Text(
                    text = "\uD83D\uDD25 ${habit.streak} дней",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            CircularCheckbox(checked = habit.isCompleted, color = habit.color)
        }
    }
}
@Composable
fun CircularCheckbox(checked: Boolean, color: Color) {
    Box(
        modifier = Modifier
            .size(28.dp)
            .clip(CircleShape)
            .border(2.dp, if (checked) color else Color.LightGray, CircleShape)
            .background(if (checked) color else Color.Transparent)
            .clickable { /* Здесь будет логика клика */ },
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
        }
    }
}