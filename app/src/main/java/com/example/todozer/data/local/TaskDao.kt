package com.example.todozer.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE dueDate IS NOT NULL AND dueDate <= :endOfDay AND isCompleted = 0 ORDER BY priority DESC, dueDate ASC")
    fun getTasksForToday(endOfDay: Long): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE isCompleted = 1 AND completionTimestamp >= :startOfDay ORDER BY completionTimestamp DESC")
    fun getCompletedToday(startOfDay: Long): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE dueDate IS NULL AND isCompleted = 0 ORDER BY priority DESC, createdAt DESC")
    fun getBacklogTasks(): Flow<List<TaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): TaskEntity?

    @Query("SELECT * FROM tasks WHERE dueDate >= :startOfDay AND dueDate <= :endOfDay ORDER BY isCompleted ASC, priority DESC, dueDate ASC")
    fun getTasksForDate(startOfDay: Long, endOfDay: Long): Flow<List<TaskEntity>>

    @Query("SELECT COUNT(*) FROM tasks WHERE dueDate >= :startOfDay AND dueDate <= :endOfDay")
    suspend fun getTotalTasksCountForDate(startOfDay: Long, endOfDay: Long): Int

    @Query("SELECT COUNT(*) FROM tasks WHERE dueDate >= :startOfDay AND dueDate <= :endOfDay AND isCompleted = 1")
    suspend fun getCompletedTasksCountForDate(startOfDay: Long, endOfDay: Long): Int

    @Query("SELECT DISTINCT dueDate FROM tasks WHERE dueDate IS NOT NULL AND dueDate >= :start AND dueDate <= :end")
    fun getDueDatesInRange(start: Long, end: Long): Flow<List<Long>>
}
