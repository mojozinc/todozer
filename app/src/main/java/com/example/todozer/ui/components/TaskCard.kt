package com.example.todozer.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todozer.domain.model.Priority
import com.example.todozer.domain.model.Task
import com.example.todozer.ui.theme.PriorityHigh
import com.example.todozer.ui.theme.PriorityLow
import com.example.todozer.ui.theme.PriorityMedium
import com.example.todozer.ui.theme.TodozerTheme

@Composable
fun TaskCard(
    task: Task,
    onToggleCompletion: (Task) -> Unit,
    modifier: Modifier = Modifier,
    onDelete: (() -> Unit)? = null
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggleCompletion(task) }
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null,
                    color = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                )
                if (task.description.isNotBlank()) {
                    Text(
                        text = task.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Icon(
                imageVector = Icons.Default.Flag,
                contentDescription = "Priority",
                tint = when (task.priority) {
                    Priority.HIGH -> PriorityHigh
                    Priority.MEDIUM -> PriorityMedium
                    Priority.LOW -> PriorityLow
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskCardPreview() {
    TodozerTheme {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            TaskCard(
                task = Task(title = "High Priority Task", description = "Finish the implementation plan", priority = Priority.HIGH),
                onToggleCompletion = {}
            )
            TaskCard(
                task = Task(title = "Completed Task", description = "", isCompleted = true, priority = Priority.LOW),
                onToggleCompletion = {}
            )
        }
    }
}
