package com.example.todozer.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.todozer.TodozerApplication
import com.example.todozer.domain.model.DailySummary
import java.util.Calendar

class DailyResetWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val repository = (applicationContext as TodozerApplication).repository

        val calendar = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, -1) // Summarize yesterday
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val startOfDay = calendar.timeInMillis
        
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        val endOfDay = calendar.timeInMillis

        val (total, completed) = repository.getStatsForDate(startOfDay, endOfDay)

        repository.insertSummary(
            DailySummary(
                date = startOfDay,
                totalTasks = total,
                completedTasks = completed
            )
        )

        return Result.success()
    }
}
