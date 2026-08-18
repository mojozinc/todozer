package com.example.todozer.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.todozer.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferencesManager(private val context: Context) {

    private object PreferencesKeys {
        val IS_AMOLED_THEME = booleanPreferencesKey("is_amoled_theme")
        val DAILY_RESET_TIME = stringPreferencesKey("daily_reset_time")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            val isAmoledTheme = preferences[PreferencesKeys.IS_AMOLED_THEME] ?: false
            val dailyResetTime = preferences[PreferencesKeys.DAILY_RESET_TIME] ?: "00:00"
            UserPreferences(isAmoledTheme, dailyResetTime)
        }

    suspend fun updateAmoledTheme(isAmoledTheme: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_AMOLED_THEME] = isAmoledTheme
        }
    }

    suspend fun updateDailyResetTime(resetTime: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.DAILY_RESET_TIME] = resetTime
        }
    }
}
