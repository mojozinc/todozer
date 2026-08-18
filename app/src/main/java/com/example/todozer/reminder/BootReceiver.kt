package com.example.todozer.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.todozer.TodozerApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            rescheduleAlarms(context)
        }
    }

    private fun rescheduleAlarms(context: Context) {
        val app = context.applicationContext as TodozerApplication
        val repository = app.repository
        val reminderManager = app.reminderManager

        scope.launch {
            val tasks = repository.allTasks.first()
            tasks.forEach { task ->
                if (!task.isCompleted && task.reminderTime != null) {
                    reminderManager.scheduleReminder(task)
                }
            }
        }
    }
}
