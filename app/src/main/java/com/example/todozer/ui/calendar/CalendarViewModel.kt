package com.example.todozer.ui.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todozer.data.repository.TaskRepository
import com.example.todozer.domain.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar

class CalendarViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _selectedDate = MutableStateFlow(Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis)
    val selectedDate: StateFlow<Long> = _selectedDate.asStateFlow()

    private val _tasksForSelectedDate = MutableStateFlow<List<Task>>(emptyList())
    val tasksForSelectedDate: StateFlow<List<Task>> = _tasksForSelectedDate.asStateFlow()

    private val _taskDensity = MutableStateFlow<Set<Long>>(emptySet())
    val taskDensity: StateFlow<Set<Long>> = _taskDensity.asStateFlow()

    init {
        observeTasksForSelectedDate()
        observeTaskDensity()
    }

    private fun observeTasksForSelectedDate() {
        viewModelScope.launch {
            selectedDate.collectLatest { date ->
                val endOfDay = Calendar.getInstance().apply {
                    timeInMillis = date
                    set(Calendar.HOUR_OF_DAY, 23)
                    set(Calendar.MINUTE, 59)
                    set(Calendar.SECOND, 59)
                    set(Calendar.MILLISECOND, 999)
                }.timeInMillis
                repository.getTasksForDate(date, endOfDay).collect { tasks ->
                    _tasksForSelectedDate.value = tasks
                }
            }
        }
    }

    private fun observeTaskDensity() {
        viewModelScope.launch {
            // Fetch for a wide range (e.g., current year or just current month)
            // For simplicity, let's fetch for the current month and surrounding
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.DAY_OF_MONTH, 1)
            calendar.add(Calendar.MONTH, -1)
            val start = calendar.timeInMillis
            
            calendar.add(Calendar.MONTH, 3)
            val end = calendar.timeInMillis
            
            repository.getDueDatesInRange(start, end).collect { dates ->
                _taskDensity.value = dates.map { 
                    Calendar.getInstance().apply {
                        timeInMillis = it
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }.timeInMillis
                }.toSet()
            }
        }
    }

    fun onDateSelected(date: Long) {
        _selectedDate.value = date
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task.copy(isCompleted = !task.isCompleted, completionTimestamp = if (!task.isCompleted) System.currentTimeMillis() else null))
        }
    }
}
