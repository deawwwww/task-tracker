package com.example.tasktracker.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsMartialArts
import androidx.compose.ui.graphics.Color
import com.example.tasktracker.model.Habit

class HabitRepository {
    fun getMockHabits(): List<Habit> {
        return listOf(
            Habit(1, "Турники", 5, true, Color(0xFF81C784), Icons.Default.FitnessCenter, 30),
            Habit(2, "Алгоритмы", 5, false, Color(0xFF64B5F6), Icons.Default.AccountTree, 25),
            Habit(3, "Тяга", 5, false, Color(0xFFFFD54F), Icons.Default.SportsMartialArts, 18),
            Habit(4, "Изучение языка", 5, false, Color(0xFFBA68C8), Icons.Default.MenuBook, 22),
            Habit(5, "Медитация", 5, true, Color(0xFFAED581), Icons.Default.SelfImprovement, 29)
        )
    }
}