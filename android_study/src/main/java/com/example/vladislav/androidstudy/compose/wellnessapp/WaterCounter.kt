package com.example.vladislav.androidstudy.compose.wellnessapp

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vladislav.androidstudy.compose.wellnessapp.ui.theme.AndroidStudyTheme

/**
 * [Composable] for displaying and managing a water intake counter,
 * as well as showing a walk reminder.
 *
 * Displays the number of glasses consumed (if > 0), an "Add one" button
 * (disabled when count >= 10), and a reset button.
 * On first display, shows a reminder card for a 15-minute walk ([WellnessTaskItem]),
 * which can be dismissed.
 *
 * @param modifier the layout modifier
 * @param count the current number of glasses consumed
 * @param onClearWaterCount callback for resetting the counter
 * @param onIncreaseWaterCount callback for incrementing the counter
 */
@Composable
fun WaterCounter(
    modifier: Modifier = Modifier,
    count: Int,
    onClearWaterCount: () -> Unit,
    onIncreaseWaterCount: () -> Unit,
) {
    val showTask: MutableState<Boolean> = rememberSaveable { mutableStateOf(true) }
    var checked by rememberSaveable { mutableStateOf(false) }
    Column(modifier = modifier.padding(16.dp)) {
        if (count > 0) {
            if (showTask.value) {
                WellnessTaskItem(
                    taskName = "Have you taken your 15 minute walk today?",
                    onClose = {
                        showTask.value = false
                    },
                    checked = checked,
                    onCheckedChange = {
                        checked = !checked
                    }
                )
            }
            Text(
                text = "You've had ${count} glasses.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Row(modifier = Modifier.padding(top = 8.dp)) {
            Button(
                onClick = onIncreaseWaterCount,
                enabled = count < 10
            ) {
                Text(
                    text = "Add one",
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            Button(
                modifier = Modifier.padding(start = 8.dp),
                onClick = onClearWaterCount
            ) {
                Text(
                    text = "Clear water count",
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}

/**
 * Preview for [WaterCounter] — displays with counter = 0 in dark theme.
 */
@Preview(uiMode = UI_MODE_NIGHT_NO, widthDp = 640)
@Composable
fun WaterCounterPreview() {
    AndroidStudyTheme(darkTheme = true) {
        WaterCounter(
            count = 0,
            onClearWaterCount = {},
            onIncreaseWaterCount = {}
        )
    }
}