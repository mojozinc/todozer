package com.example.todozer.data.repository

import com.example.todozer.data.local.PreferencesManager
import com.example.todozer.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

class PreferencesRepository(private val preferencesManager: PreferencesManager) {

    val userPreferences: Flow<UserPreferences> = preferencesManager.preferencesFlow

    suspend fun updateAmoledTheme(isAmoledTheme: Boolean) {
        preferencesManager.updateAmoledTheme(isAmoledTheme)
    }

    suspend fun updateDailyResetTime(resetTime: String) {
        preferencesManager.updateDailyResetTime(resetTime)
    }
}
