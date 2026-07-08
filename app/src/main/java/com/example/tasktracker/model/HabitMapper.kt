package com.example.tasktracker.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsMartialArts
import androidx.compose.ui.graphics.Color
import com.example.tasktracker.dataBase.TaskCompleteHistory

fun TaskCompleteHistory.toUiModel(todayTimestamp: Long, currentDayOfMonth: Int): Habit {

    //иконка
    val (iconVector, color) = when (this.task.icon) {
        "FitnessCenter" -> Icons.Default.FitnessCenter to Color(0xFF81C784)
        "AccountTree" -> Icons.Default.AccountTree to Color(0xFF64B5F6)
        "SportsMartialArts" -> Icons.Default.SportsMartialArts to Color(0xFFFFD54F)
        "MenuBook" -> Icons.Default.MenuBook to Color(0xFFBA68C8)
        "SelfImprovement" -> Icons.Default.SelfImprovement to Color(0xFFAED581)
        else -> Icons.Default.FitnessCenter to Color(0xFF81C784)
    }

    //проверка отметки
    val isCompletedToday = this.completeRecords.any { record ->
        record.dateTimestamp == todayTimestamp
    }

    //общее количество выполнений
    val completedDaysCount = this.completeRecords.size

    return Habit(
        id = this.task.uniqueTaskId.toInt(),
        name = this.task.name,
        isCompleted = isCompletedToday,
        color = color,
        icon = iconVector,
        completedDays = completedDaysCount,
        totalDays = currentDayOfMonth
    )
}