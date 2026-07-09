package com.example.tasktracker.dataBase

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    //добавить задачу
    @Insert
    suspend fun addTask(task: TaskEntity): Long

    //отметить задачу выполненной
    @Insert
    suspend fun addCompleteRecord(record: TaskCompleteEntity)

    // получить задачу по ID

    @Query("SELECT * FROM TaskEntity WHERE uniqueTaskId = :id")
    suspend fun getTaskById(id: Long): TaskEntity?

    // обновить список задач на главном экране

    @Update
    suspend fun updateTask(task: TaskEntity)

    //снять отметку о выполнении (если случайно нажал)
    @Query("DELETE FROM TaskCompleteEntity WHERE taskId = :taskId AND dateTimestamp = :date")
    suspend fun deleteCompleteRecord(taskId: Long, date: Long)

    //все записи о всех задачах(для общей статы)
    @Transaction
    @Query("SELECT * FROM TaskEntity")
    fun getAllTasksRecords(): Flow<List<TaskCompleteHistory>>

    //удалить задачу
    @Delete
    suspend fun deleteTask(task: TaskEntity)
}