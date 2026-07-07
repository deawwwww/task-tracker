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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tasktracker.data.HabitRepository
import com.example.tasktracker.dataBase.TaskRepository
import com.example.tasktracker.model.Habit
import com.example.tasktracker.model.toUiModel
import kotlinx.coroutines.flow.map
import java.util.Calendar
import kotlin.collections.map

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    repository: TaskRepository,
    onBackClick: () -> Unit
) {

    val calendar = Calendar.getInstance()
    val todayTimestamp = (calendar.get(Calendar.YEAR) * 10000 +
            (calendar.get(Calendar.MONTH) + 1) * 100 +
            calendar.get(Calendar.DAY_OF_MONTH)).toLong()

    val months = listOf(
        "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
        "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
    )
    val currentMonthName = months[calendar.get(Calendar.MONTH)]
    val currentDay = calendar.get(Calendar.DAY_OF_MONTH)

    val dbRecords by repository.allTasksRecords.collectAsState(initial = emptyList())

    val habits = dbRecords.map { taskHistory ->
        taskHistory.toUiModel(todayTimestamp, currentDay)
    }

    val totalCompletedCount = habits.sumOf { it.completedDays }
    val totalPossibleDays = habits.size * currentDay
    val successPercentage = if (totalPossibleDays > 0) (totalCompletedCount * 100) / totalPossibleDays else 0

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
    )  { innerPadding ->
        if (habits.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Нет данных для статистики", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Общая статистика", color = Color(0xFF9E9E9E), fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$totalCompletedCount",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Привычек выполнено", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                    }

                    // Правая колонка
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = currentMonthName, color = Color(0xFF9E9E9E), fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$successPercentage%",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Процент выполнения", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Прогресс привычек",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black
                    )
                }

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(habits) { habit ->
                        ProgressItem(habit = habit)
                    }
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