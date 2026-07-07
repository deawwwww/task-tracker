package com.example.tasktracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.tasktracker.dataBase.TaskDatabase
import com.example.tasktracker.dataBase.TaskRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = Room.databaseBuilder(
            applicationContext,
            TaskDatabase::class.java,
            "tasks_database.db"
        )
            .allowMainThreadQueries()
            .build()

        val taskRepository = TaskRepository(database.taskDao())

        setContent {
            AppNavigation(repository = taskRepository)
        }
    }
}