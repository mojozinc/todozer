package com.example.todozer.data.repository

import com.example.todozer.data.local.DailySummaryDao
import com.example.todozer.data.local.TaskDao
import com.example.todozer.data.local.toDomain
import com.example.todozer.data.local.toEntity
import com.example.todozer.domain.model.DailySummary
import com.example.todozer.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar

class TaskRepository(
    private val taskDao: TaskDao,
    private val dailySummaryDao: DailySummaryDao
) {

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks().map { entities ->
        entities.map { it.toDomain() }
    }

    fun getTasksForToday(): Flow<List<Task>> {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
        }
        return taskDao.getTasksForToday(calendar.timeInMillis).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun getCompletedToday(): Flow<List<Task>> {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
        }
        return taskDao.getCompletedToday(calendar.timeInMillis).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    val backlogTasks: Flow<List<Task>> = taskDao.getBacklogTasks().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun insertTask(task: Task): Long {
        return taskDao.insertTask(task.toEntity())
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task.toEntity())
    }

    suspend fun getTaskById(id: Long): Task? {
        return taskDao.getTaskById(id)?.toDomain()
    }

    fun getTasksForDate(startOfDay: Long, endOfDay: Long): Flow<List<Task>> {
        return taskDao.getTasksForDate(startOfDay, endOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun getStatsForDate(startOfDay: Long, endOfDay: Long): Pair<Int, Int> {
        val total = taskDao.getTotalTasksCountForDate(startOfDay, endOfDay)
        val completed = taskDao.getCompletedTasksCountForDate(startOfDay, endOfDay)
        return total to completed
    }

    fun getDueDatesInRange(start: Long, end: Long): Flow<List<Long>> {
        return taskDao.getDueDatesInRange(start, end)
    }

    suspend fun insertSummary(summary: DailySummary) {
        dailySummaryDao.insertSummary(summary.toEntity())
    }

    fun getAllSummaries(): Flow<List<DailySummary>> {
        return dailySummaryDao.getAllSummaries().map { entities ->
            entities.map { it.toDomain() }
        }
    }
}
