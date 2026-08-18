package com.example.todozer.ui.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.todozer.ui.components.FastEntrySheet
import com.example.todozer.ui.components.TaskCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BacklogScreen(
    viewModel: BacklogViewModel,
    modifier: Modifier = Modifier
) {
    val tasks by viewModel.backlogTasks.collectAsStateWithLifecycle()
    var showFastEntry by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("Backlog") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showFastEntry = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tasks, key = { it.id }) { task ->
                TaskCard(
                    task = task,
                    onToggleCompletion = { viewModel.toggleTaskCompletion(it) }
                )
            }
            
            if (tasks.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Backlog is empty", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }

    if (showFastEntry) {
        FastEntrySheet(
            onDismiss = { showFastEntry = false },
            onSave = { viewModel.addTask(it) }
        )
    }
}
