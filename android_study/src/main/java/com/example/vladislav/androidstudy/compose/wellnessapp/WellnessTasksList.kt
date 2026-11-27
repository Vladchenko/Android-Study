package com.example.vladislav.androidstudy.compose.wellnessapp

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable

/**
 * [Composable] for displaying a list of wellness tasks using [LazyColumn].
 *
 * Uses stable keys based on [WellnessTask.id] for optimized
 * rendering when the list changes.
 *
 * @param tasks the list of tasks to display
 * @param onClose callback when a task is removed
 * @param onCheckedChange callback when a task's checkbox state changes
 */
@Composable
fun WellnessTasksList(
    tasks: List<WellnessTask>,
    onClose: (WellnessTask) -> Unit,
    onCheckedChange: (WellnessTask, Boolean) -> Unit,
) {
    LazyColumn {
        items(items = tasks, key = { it.id }) { task ->
            WellnessTaskItem(
                taskName = task.label,
                checked = task.checked,
                onClose = { onClose.invoke(task) },
                onCheckedChange = { checked -> onCheckedChange.invoke(task, checked) }
            )
        }
    }
}