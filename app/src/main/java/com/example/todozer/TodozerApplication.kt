package com.example.todozer

import android.app.Application
import androidx.room.Room
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.todozer.data.local.PreferencesManager
import com.example.todozer.data.local.TodozerDatabase
import com.example.todozer.data.repository.PreferencesRepository
import com.example.todozer.data.repository.TaskRepository
import com.example.todozer.reminder.ReminderManager
import com.example.todozer.worker.DailyResetWorker
import java.util.Calendar
import java.util.concurrent.TimeUnit

class TodozerApplication : Application() {

    lateinit var database: TodozerDatabase
    lateinit var repository: TaskRepository
    lateinit var preferencesRepository: PreferencesRepository
    lateinit var reminderManager: ReminderManager

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            this,
            TodozerDatabase::class.java,
            TodozerDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
        repository = TaskRepository(database.taskDao, database.dailySummaryDao)
        preferencesRepository = PreferencesRepository(PreferencesManager(this))
        reminderManager = ReminderManager(this)
        scheduleDailyReset()
    }

    private fun scheduleDailyReset() {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            add(Calendar.DAY_OF_YEAR, 1) // Next midnight
        }
        val initialDelay = calendar.timeInMillis - System.currentTimeMillis()

        val dailyResetRequest = PeriodicWorkRequestBuilder<DailyResetWorker>(1, TimeUnit.DAYS)
            .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "DailyResetWork",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyResetRequest
        )
    }
}
