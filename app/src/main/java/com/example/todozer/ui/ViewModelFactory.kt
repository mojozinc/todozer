package com.example.todozer.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todozer.data.repository.PreferencesRepository
import com.example.todozer.data.repository.TaskRepository
import com.example.todozer.reminder.ReminderManager
import com.example.todozer.ui.today.TodayViewModel
import com.example.todozer.ui.list.BacklogViewModel
import com.example.todozer.ui.calendar.CalendarViewModel
import com.example.todozer.ui.settings.SettingsViewModel

class ViewModelFactory(
    private val repository: TaskRepository,
    private val preferencesRepository: PreferencesRepository,
    private val reminderManager: ReminderManager
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(TodayViewModel::class.java) -> TodayViewModel(repository, reminderManager) as T
            modelClass.isAssignableFrom(BacklogViewModel::class.java) -> BacklogViewModel(repository) as T
            modelClass.isAssignableFrom(CalendarViewModel::class.java) -> CalendarViewModel(repository) as T
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> SettingsViewModel(preferencesRepository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
