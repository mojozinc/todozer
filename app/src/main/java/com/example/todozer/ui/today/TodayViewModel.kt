package com.example.todozer.ui.today

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todozer.domain.model.Task
import com.example.todozer.data.repository.TaskRepository
import com.example.todozer.reminder.ReminderManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TodayViewModel(
    private val repository: TaskRepository,
    private val reminderManager: ReminderManager
) : ViewModel() {

    val plannedToday: StateFlow<List<Task>> = repository.getTasksForToday()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val doneToday: StateFlow<List<Task>> = repository.getCompletedToday()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val progress: StateFlow<Float> = combine(plannedToday, doneToday) { planned, done ->
        val total = planned.size + done.size
        if (total == 0) 0f else done.size.toFloat() / total
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0f)

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            val updatedTask = task.copy(
                isCompleted = !task.isCompleted,
                completionTimestamp = if (!task.isCompleted) System.currentTimeMillis() else null
            )
            repository.updateTask(updatedTask)
            if (updatedTask.isCompleted) {
                reminderManager.cancelReminder(updatedTask.id)
            } else if (updatedTask.reminderTime != null) {
                reminderManager.scheduleReminder(updatedTask)
            }
        }
    }

    fun addTask(task: Task) {
        viewModelScope.launch {
            val id = repository.insertTask(task)
            val taskWithId = task.copy(id = id)
            if (taskWithId.reminderTime != null) {
                reminderManager.scheduleReminder(taskWithId)
            }
        }
    }
}
