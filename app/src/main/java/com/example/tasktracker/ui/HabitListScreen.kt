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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tasktracker.dataBase.TaskRepository
import com.example.tasktracker.model.Habit
import com.example.tasktracker.model.toUiModel
import kotlinx.coroutines.launch
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitListScreen(
    repository: TaskRepository,
    addHabitOnClick: () -> Unit,
    onHabitClick: (Long) -> Unit
) {
    val calendar = Calendar.getInstance()
    val todayTimestamp = (calendar.get(Calendar.YEAR) * 10000 +
            (calendar.get(Calendar.MONTH) + 1) * 100 +
            calendar.get(Calendar.DAY_OF_MONTH)).toLong()
    val months = listOf(
        "Января", "Февраля", "Марта", "Апреля", "Мая", "Июня",
        "Июля", "Августа", "Сентября", "Октября", "Ноября", "Декабря"
    )
    val currentDay = calendar.get(Calendar.DAY_OF_MONTH)
    val currentMonth = months[calendar.get(Calendar.MONTH)]
    val date = "Сегодня, $currentDay $currentMonth"

    val dbRecords by repository.allTasksRecords.collectAsState(initial = emptyList())

    val habits = dbRecords.map { taskHistory ->
        taskHistory.toUiModel(todayTimestamp, currentDay)
    }
    Scaffold(
        containerColor = Color(0xFFF4F6F9),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = date,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF4F6F9))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = addHabitOnClick,
                containerColor = Color(0xFF4CAF50),
                shape = CircleShape,
                modifier = Modifier.padding(bottom = 16.dp, end = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Добавить задачу",
                    tint = Color.White
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(habits) { habit ->
                HabitCard(
                    habit = habit,
                    repository = repository,
                    todayTimestamp = todayTimestamp,
                    onCardClick = { onHabitClick(habit.id.toLong()) }
                )
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
@Composable
fun HabitCard(
    habit: Habit,
    repository: TaskRepository,
    todayTimestamp: Long,
    onCardClick: () -> Unit
) {
    val scope = rememberCoroutineScope()
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCardClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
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
            }
            CircularCheckbox(
                checked = habit.isCompleted,
                color = habit.color,
                onClick = {
                    scope.launch {
                        repository.CompleteTaskStatus(
                            taskId = habit.id.toLong(),
                            dateTimestamp = todayTimestamp,
                            isTrue = !habit.isCompleted
                        )
                    }
                }
            )
        }
    }
}
@Composable
fun CircularCheckbox(checked: Boolean, color: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(28.dp)
            .clip(CircleShape)
            .border(2.dp, if (checked) color else Color.LightGray, CircleShape)
            .background(if (checked) color else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
        }
    }
}