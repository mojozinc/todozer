package com.example.todozer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.todozer.domain.model.Priority
import com.example.todozer.domain.model.Task

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val dueDate: Long? = null,
    val isCompleted: Boolean = false,
    val completionTimestamp: Long? = null,
    val reminderTime: Long? = null,
    val priority: Priority,
    val createdAt: Long
)

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    dueDate = dueDate,
    isCompleted = isCompleted,
    completionTimestamp = completionTimestamp,
    reminderTime = reminderTime,
    priority = priority,
    createdAt = createdAt
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    dueDate = dueDate,
    isCompleted = isCompleted,
    completionTimestamp = completionTimestamp,
    reminderTime = reminderTime,
    priority = priority,
    createdAt = createdAt
)
