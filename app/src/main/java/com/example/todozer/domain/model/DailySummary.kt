package com.example.todozer.domain.model

data class DailySummary(
    val date: Long, // Using Long for timestamp consistency
    val totalTasks: Int,
    val completedTasks: Int
)
