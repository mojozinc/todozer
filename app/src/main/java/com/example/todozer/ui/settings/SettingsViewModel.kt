package com.example.todozer.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todozer.data.repository.PreferencesRepository
import com.example.todozer.domain.model.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: PreferencesRepository) : ViewModel() {

    val userPreferences: StateFlow<UserPreferences> = repository.userPreferences
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences(isAmoledTheme = false, dailyResetTime = "00:00")
        )

    fun toggleAmoledTheme(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateAmoledTheme(enabled)
        }
    }
}
