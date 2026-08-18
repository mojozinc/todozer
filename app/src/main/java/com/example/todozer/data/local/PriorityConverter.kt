package com.example.todozer.data.local

import androidx.room.TypeConverter
import com.example.todozer.domain.model.Priority

class PriorityConverter {
    @TypeConverter
    fun fromPriority(priority: Priority): String {
        return priority.name
    }

    @TypeConverter
    fun toPriority(name: String): Priority {
        return Priority.valueOf(name)
    }
}
