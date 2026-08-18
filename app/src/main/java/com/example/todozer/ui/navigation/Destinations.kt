package com.example.todozer.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Destination : NavKey {
    @Serializable
    data object Today : Destination
    @Serializable
    data object Backlog : Destination
    @Serializable
    data object Calendar : Destination
    @Serializable
    data object Settings : Destination
}
