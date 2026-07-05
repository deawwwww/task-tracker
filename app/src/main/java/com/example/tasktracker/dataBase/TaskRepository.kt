package com.example.tasktracker.dataBase

class TaskRepository(private val taskDao: TaskDao) {

    val allTasksRecords : List<TaskCompleteHistory>
        get() = taskDao.getAllTasksRecords()

    fun addTask(name: String, description: String, icon: String) {
        val newTask = TaskEntity(name = name, description = description, icon = icon)
        taskDao.addTask(newTask)
    }

    fun CompleteTaskStatus(taskId: Long, dateTimestamp: Long, isTrue: Boolean) {
        if (isTrue) {
            val record = TaskCompleteEntity(taskId = taskId, dateTimestamp = dateTimestamp)
            taskDao.addCompleteRecord(record)
        } else {
            taskDao.deleteCompleteRecord(taskId, dateTimestamp)
        }
    }
    fun deleteTask(task : TaskEntity) {
        taskDao.deleteTask(task)
    }
}