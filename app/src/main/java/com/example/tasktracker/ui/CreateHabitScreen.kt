package com.example.tasktracker.ui



import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsMartialArts
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tasktracker.dataBase.TaskRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateHabitScreen(
    repository: TaskRepository,
    onBackClick: () -> Unit
) {
    var habitName by remember { mutableStateOf("") }
    var habitDescription by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val iconItems = remember {
        listOf(
            IconOption(Icons.Default.FitnessCenter, Color(0xFF81C784)),
            IconOption(Icons.Default.AccountTree, Color(0xFF64B5F6)),
            IconOption(Icons.Default.SportsMartialArts, Color(0xFFFFD54F)),
            IconOption(Icons.Default.MenuBook, Color(0xFFBA68C8)),
            IconOption(Icons.Default.SelfImprovement, Color(0xFFAED581))
        )
    }
    var selectedIcon by remember { mutableStateOf(iconItems[2]) }
    Scaffold(
        containerColor = Color(0xFFF4F6F9),
        topBar = {
            TopAppBar(
                title = { Text("Новая привычка", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF4F6F9))
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text("Название", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
            OutlinedTextField(
                value = habitName,
                onValueChange = { newValue ->
                    habitName = newValue
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color.LightGray,
                    unfocusedBorderColor = Color.LightGray
                )
            )
            Spacer(modifier = Modifier.height(24.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(iconItems) { item ->
                    val isSelected = item == selectedIcon
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(item.color.copy(alpha = 0.2f))
                            .border(
                                width = if (isSelected) 2.dp else 0.dp,
                                color = if (isSelected) item.color else Color.Transparent,
                                shape = CircleShape
                            )
                            .clickable { selectedIcon = item },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = item.color,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Описание", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
            OutlinedTextField(
                value = habitDescription,
                onValueChange = { habitDescription = it },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color.LightGray,
                    unfocusedBorderColor = Color.LightGray
                )
            )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    val iconName = when (selectedIcon.icon) {
                        Icons.Default.FitnessCenter -> "FitnessCenter"
                        Icons.Default.AccountTree -> "AccountTree"
                        Icons.Default.SportsMartialArts -> "SportsMartialArts"
                        Icons.Default.MenuBook -> "MenuBook"
                        Icons.Default.SelfImprovement -> "SelfImprovement"
                        else -> "FitnessCenter"
                    }

                    if (habitName.isNotBlank()) {
                        scope.launch {
                            repository.addTask(
                                name = habitName,
                                description = habitDescription,
                                icon = iconName
                            )
                        }
                        onBackClick()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Text("Создать привычку", style = MaterialTheme.typography.titleMedium, color = Color.White)
            }
        }
    }
}
data class IconOption(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color
)