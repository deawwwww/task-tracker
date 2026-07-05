package com.example.tasktracker.dataBase

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TaskEntity::class, TaskCompleteEntity::class],
    version = 1,
)
abstract class TaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
}