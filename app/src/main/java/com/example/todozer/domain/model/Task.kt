package com.example.todozer.domain.model

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String,
    val dueDate: Long? = null,
    val isCompleted: Boolean = false,
    val completionTimestamp: Long? = null,
    val reminderTime: Long? = null,
    val priority: Priority = Priority.MEDIUM,
    val createdAt: Long = System.currentTimeMillis()
)
