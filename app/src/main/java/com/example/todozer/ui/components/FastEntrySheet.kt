package com.example.todozer.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todozer.domain.model.Priority
import com.example.todozer.domain.model.Task
import com.example.todozer.ui.theme.PriorityHigh
import com.example.todozer.ui.theme.PriorityLow
import com.example.todozer.ui.theme.PriorityMedium
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FastEntrySheet(
    onDismiss: () -> Unit,
    onSave: (Task) -> Unit,
    initialDueDate: Long? = null
) {
    val sheetState = rememberModalBottomSheetState()
    var title by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(Priority.MEDIUM) }
    var reminderTime by remember { mutableStateOf<Long?>(null) }
    var showTimePicker by remember { mutableStateOf(false) }

    val timePickerState = rememberTimePickerState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .imePadding()
                .navigationBarsPadding()
        ) {
            Text(
                text = "Fast Entry",
                style = MaterialTheme.typography.titleLarge
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task Title") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Priority", style = MaterialTheme.typography.labelLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Priority.entries.forEach { p ->
                    FilterChip(
                        selected = priority == p,
                        onClick = { priority = p },
                        label = { Text(p.name) },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Flag,
                                contentDescription = null,
                                tint = when (p) {
                                    Priority.HIGH -> PriorityHigh
                                    Priority.MEDIUM -> PriorityMedium
                                    Priority.LOW -> PriorityLow
                                }
                            )
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))

            Text("Reminder", style = MaterialTheme.typography.labelLarge)
            AssistChip(
                onClick = { showTimePicker = true },
                label = { 
                    Text(
                        reminderTime?.let { 
                            SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(it)) 
                        } ?: "Set Reminder"
                    ) 
                },
                leadingIcon = { Icon(Icons.Default.Alarm, contentDescription = null) },
                trailingIcon = if (reminderTime != null) {
                    {
                        IconButton(onClick = { reminderTime = null }) {
                            Icon(Icons.Default.Flag, contentDescription = "Clear") // Should use clear icon
                        }
                    }
                } else null
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onSave(Task(
                            title = title, 
                            description = "", 
                            priority = priority, 
                            dueDate = initialDueDate,
                            reminderTime = reminderTime
                        ))
                        onDismiss()
                    }
                },
                modifier = Modifier.align(Alignment.End),
                enabled = title.isNotBlank()
            ) {
                Text("Save Task")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val calendar = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                        set(Calendar.MINUTE, timePickerState.minute)
                        set(Calendar.SECOND, 0)
                    }
                    reminderTime = calendar.timeInMillis
                    showTimePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancel")
                }
            },
            text = {
                TimePicker(state = timePickerState)
            }
        )
    }
}
