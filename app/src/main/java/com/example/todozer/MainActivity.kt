package com.example.todozer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.todozer.ui.ViewModelFactory
import com.example.todozer.ui.calendar.CalendarScreen
import com.example.todozer.ui.list.BacklogScreen
import com.example.todozer.ui.navigation.Destination
import com.example.todozer.ui.settings.SettingsViewModel
import com.example.todozer.ui.theme.TodozerTheme
import com.example.todozer.ui.today.TodayScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val app = (application as TodozerApplication)
        val factory = ViewModelFactory(app.repository, app.preferencesRepository, app.reminderManager)

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel(factory = factory)
            val userPreferences by settingsViewModel.userPreferences.collectAsStateWithLifecycle()
            
            TodozerTheme(isAmoled = userPreferences.isAmoledTheme) {
                TodozerApp(factory, settingsViewModel)
            }
        }
    }
}

@Composable
fun TodozerApp(factory: ViewModelFactory, settingsViewModel: SettingsViewModel) {
    val backStack = rememberNavBackStack(Destination.Today)
    
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            item(
                selected = backStack.last() == Destination.Today,
                onClick = { 
                    if (backStack.last() != Destination.Today) {
                        backStack.clear()
                        backStack.add(Destination.Today)
                    }
                },
                icon = { Icon(Icons.Default.Today, contentDescription = "Today") },
                label = { Text("Today") }
            )
            item(
                selected = backStack.last() == Destination.Backlog,
                onClick = { 
                    if (backStack.last() != Destination.Backlog) {
                        backStack.clear()
                        backStack.add(Destination.Backlog)
                    }
                },
                icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Backlog") },
                label = { Text("Backlog") }
            )
            item(
                selected = backStack.last() == Destination.Calendar,
                onClick = { 
                    if (backStack.last() != Destination.Calendar) {
                        backStack.clear()
                        backStack.add(Destination.Calendar)
                    }
                },
                icon = { Icon(Icons.Default.CalendarMonth, contentDescription = "Calendar") },
                label = { Text("Calendar") }
            )
            item(
                selected = backStack.last() == Destination.Settings,
                onClick = { 
                    if (backStack.last() != Destination.Settings) {
                        backStack.clear()
                        backStack.add(Destination.Settings)
                    }
                },
                icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                label = { Text("Settings") }
            )
        }
    ) {
        NavDisplay(
            backStack = backStack,
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = { key ->
                when {
                    key == Destination.Today -> NavEntry(key) { TodayScreen(viewModel(factory = factory)) }
                    key == Destination.Backlog -> NavEntry(key) { BacklogScreen(viewModel(factory = factory)) }
                    key == Destination.Calendar -> NavEntry(key) { 
                        CalendarScreen(
                            viewModel = viewModel(factory = factory),
                            onBackClick = { backStack.removeLastOrNull() }
                        ) 
                    }
                    key == Destination.Settings -> NavEntry(key) { 
                        SettingsScreen(viewModel = settingsViewModel) 
                    }
                    else -> NavEntry(key) { PlaceholderScreen("Unknown") }
                }
            }
        )
    }
}

@Composable
fun SettingsScreen(viewModel: SettingsViewModel) {
    val userPreferences by viewModel.userPreferences.collectAsStateWithLifecycle()
    
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).statusBarsPadding(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("AMOLED Mode", style = MaterialTheme.typography.titleMedium)
                    Text("Pure black background in dark theme", style = MaterialTheme.typography.bodyMedium)
                }
                Switch(
                    checked = userPreferences.isAmoledTheme,
                    onCheckedChange = { viewModel.toggleAmoledTheme(it) }
                )
            }
        }
    }
}

@Composable
fun PlaceholderScreen(name: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "$name Screen (Coming Soon)")
    }
}
