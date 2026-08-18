package com.example.todozer.widget

import android.content.Context
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.*
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.lazy.LazyColumn
import androidx.glance.appwidget.lazy.items
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.example.todozer.TodozerApplication
import com.example.todozer.domain.model.Task
import androidx.glance.text.FontWeight
import androidx.glance.appwidget.CheckBox
import androidx.glance.appwidget.updateAll
import androidx.glance.appwidget.LinearProgressIndicator
import androidx.glance.GlanceTheme
import androidx.glance.unit.ColorProvider
import androidx.glance.text.TextDecoration
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.components.Scaffold

class TodayWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val repository = (context.applicationContext as TodozerApplication).repository
        
        provideContent {
            val pendingFlow = remember { repository.getTasksForToday() }
            val completedFlow = remember { repository.getCompletedToday() }
            
            val pendingTasks by pendingFlow.collectAsState(initial = emptyList())
            val completedTasks by completedFlow.collectAsState(initial = emptyList())
            
            GlanceTheme {
                TodayWidgetContent(pendingTasks, completedTasks)
            }
        }
    }

    @Composable
    private fun TodayWidgetContent(pendingTasks: List<Task>, completedTasks: List<Task>) {
        val total = pendingTasks.size + completedTasks.size
        val progress = if (total == 0) 0f else completedTasks.size.toFloat() / total.toFloat()
        
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .padding(16.dp)
                .background(GlanceTheme.colors.surface)
                .cornerRadius(16.dp)
        ) {
            // Header with title and percentage
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = GlanceModifier.defaultWeight()) {
                    Text(
                        text = "Today's Tasks",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = GlanceTheme.colors.onSurface,
                            fontSize = 18.sp
                        )
                    )
                    Text(
                        text = "${completedTasks.size} of $total completed",
                        style = TextStyle(
                            color = GlanceTheme.colors.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                    )
                }
                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = TextStyle(
                        color = GlanceTheme.colors.primary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                )
            }
            
            Spacer(modifier = GlanceModifier.height(12.dp))
            
            // Premium Smooth Progress Bar
            LinearProgressIndicator(
                progress = progress,
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .cornerRadius(4.dp),
                color = GlanceTheme.colors.primary,
                backgroundColor = GlanceTheme.colors.secondaryContainer
            )
            
            Spacer(modifier = GlanceModifier.height(16.dp))
            
            if (pendingTasks.isEmpty() && completedTasks.isEmpty()) {
                Box(modifier = GlanceModifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "No tasks for today",
                        style = TextStyle(color = GlanceTheme.colors.onSurfaceVariant)
                    )
                }
            } else {
                LazyColumn(modifier = GlanceModifier.fillMaxSize()) {
                    if (pendingTasks.isNotEmpty()) {
                        item {
                            SectionHeader("Pending", pendingTasks.size)
                        }
                        items(pendingTasks) { task ->
                            TaskItem(task)
                        }
                    }
                    
                    if (completedTasks.isNotEmpty()) {
                        item {
                            Spacer(modifier = GlanceModifier.height(16.dp))
                            SectionHeader("Done", completedTasks.size)
                        }
                        items(completedTasks) { task ->
                            TaskItem(task)
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun SectionHeader(title: String, count: Int) {
        Row(
            modifier = GlanceModifier.fillMaxWidth().padding(bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    color = GlanceTheme.colors.primary,
                    fontSize = 14.sp
                )
            )
            Spacer(modifier = GlanceModifier.width(8.dp))
            Text(
                text = "($count)",
                style = TextStyle(
                    color = GlanceTheme.colors.onSurfaceVariant,
                    fontSize = 12.sp
                )
            )
        }
    }

    @Composable
    private fun TaskItem(task: Task) {
        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CheckBox(
                checked = task.isCompleted,
                onCheckedChange = actionRunCallback<ToggleTaskAction>(
                    actionParametersOf(TaskIdKey to task.id)
                )
            )
            Spacer(modifier = GlanceModifier.width(12.dp))
            Text(
                text = task.title,
                style = TextStyle(
                    color = if (task.isCompleted) GlanceTheme.colors.onSurfaceVariant else GlanceTheme.colors.onSurface,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    fontSize = 15.sp
                )
            )
        }
    }


    companion object {
        val TaskIdKey = ActionParameters.Key<Long>("task_id")
    }
}

class ToggleTaskAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val taskId = parameters[TodayWidget.TaskIdKey] ?: return
        val repository = (context.applicationContext as TodozerApplication).repository
        val task = repository.getTaskById(taskId) ?: return
        repository.updateTask(task.copy(
            isCompleted = !task.isCompleted,
            completionTimestamp = if (!task.isCompleted) System.currentTimeMillis() else null
        ))
    }
}
