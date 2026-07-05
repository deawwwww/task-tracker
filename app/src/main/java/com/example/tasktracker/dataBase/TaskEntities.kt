package com.example.tasktracker.dataBase

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val uniqueTaskId: Long = 0,
    val name: String,
    val description: String,
    val icon: String
)

@Entity
data class TaskCompleteEntity(
    @PrimaryKey(autoGenerate = true) val completeId: Long = 0,
    val taskId: Long,
    val dateTimestamp: Long
)

data class TaskCompleteHistory(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "uniqueTaskId",
        entityColumn = "taskId"
    )
    val completeRecords: List<TaskCompleteEntity>
)