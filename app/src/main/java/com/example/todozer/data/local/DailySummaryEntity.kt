package com.example.todozer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.todozer.domain.model.DailySummary

@Entity(tableName = "daily_summaries")
data class DailySummaryEntity(
    @PrimaryKey
    val date: Long, // Start of day timestamp
    val totalTasks: Int,
    val completedTasks: Int
)

fun DailySummaryEntity.toDomain(): DailySummary = DailySummary(
    date = date,
    totalTasks = totalTasks,
    completedTasks = completedTasks
)

fun DailySummary.toEntity(): DailySummaryEntity = DailySummaryEntity(
    date = date,
    totalTasks = totalTasks,
    completedTasks = completedTasks
)
