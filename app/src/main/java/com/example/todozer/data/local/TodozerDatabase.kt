package com.example.todozer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [TaskEntity::class, DailySummaryEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(PriorityConverter::class)
abstract class TodozerDatabase : RoomDatabase() {
    abstract val taskDao: TaskDao
    abstract val dailySummaryDao: DailySummaryDao

    companion object {
        const val DATABASE_NAME = "todozer_db"
    }
}
