package com.example.vladislav.androidstudy.compose.wellnessapp

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vladislav.androidstudy.compose.wellnessapp.ui.theme.AndroidStudyTheme

/**
 * Stateful [Composable] — a wrapper around [StatelessWellnessTaskItem] for state encapsulation.
 *
 * Displays a single wellness task with a checkbox and a close button.
 *
 * @param taskName the task name
 * @param checked the current checkbox state
 * @param onClose callback when the task is dismissed
 * @param onCheckedChange callback when the checkbox state changes
 */
@Composable
fun WellnessTaskItem(
    taskName: String,
    checked: Boolean,
    onClose: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
) {
    StatelessWellnessTaskItem(
        taskName = taskName,
        checked = checked,
        onClose = onClose,
        onCheckedChange = { newChecked ->
            onCheckedChange(newChecked)
        }
    )
}

/**
 * Stateless [Composable] for displaying a single task.
 *
 * Arranges elements in a [Row] from left to right:
 * [Text] with the task name → [Checkbox] → [IconButton] with the close icon.
 *
 * @param taskName the task name
 * @param checked the current checkbox state
 * @param onClose callback when the task is dismissed
 * @param onCheckedChange callback when the checkbox state changes
 */
@Composable
fun StatelessWellnessTaskItem(
    taskName: String,
    checked: Boolean,
    onClose: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp),
            text = taskName,
            style = MaterialTheme.typography.bodyLarge
        )
        Checkbox(
            checked = checked,
            onCheckedChange = { newChecked ->
                onCheckedChange.invoke(newChecked)
            }
        )
        IconButton(onClick = onClose) {
            Icon(Icons.Filled.Close, contentDescription = "Close")
        }
    }
}

/**
 * Preview for [WellnessTaskItem] — displays an unchecked task in light theme.
 */
@Preview(uiMode = UI_MODE_NIGHT_NO)
@Composable
fun WellnessTaskItemPreview() {
    AndroidStudyTheme(darkTheme = false) {
        WellnessTaskItem(taskName = "Task 1", onClose = {}, onCheckedChange = {}, checked = false)
    }
}
