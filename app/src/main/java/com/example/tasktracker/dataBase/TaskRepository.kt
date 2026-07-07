package com.example.tasktracker.dataBase

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    val allTasksRecords : Flow<List<TaskCompleteHistory>>
        get() = taskDao.getAllTasksRecords()

    suspend fun addTask(name: String, description: String, icon: String) {
        val newTask = TaskEntity(name = name, description = description, icon = icon)
        taskDao.addTask(newTask)
    }

    suspend fun CompleteTaskStatus(taskId: Long, dateTimestamp: Long, isTrue: Boolean) {
        taskDao.deleteCompleteRecord(taskId, dateTimestamp)

        if (isTrue) {
            val record = TaskCompleteEntity(taskId = taskId, dateTimestamp = dateTimestamp)
            taskDao.addCompleteRecord(record)
        }
    }

    suspend fun deleteTask(task : TaskEntity) {
        taskDao.deleteTask(task)
    }
}