package com.example.tasktracker.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Habit(
    val id: Int,
    val name: String,
    val streak: Int,
    val isCompleted: Boolean,
    val color: Color,
    val icon: ImageVector,
    val completedDays: Int, // Для экрана прогресса
    val totalDays: Int = 31
)