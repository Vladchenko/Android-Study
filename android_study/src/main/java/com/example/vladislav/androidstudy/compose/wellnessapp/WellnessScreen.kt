package com.example.vladislav.androidstudy.compose.wellnessapp

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Root [Composable] screen for the Wellness App.
 *
 * Displays [WaterCounter] for tracking water intake and
 * [WellnessTasksList] for managing a list of wellness tasks.
 * Task list management is delegated to [WellnessViewModel].
 *
 * @param modifier the layout modifier
 * @param viewModel [WellnessViewModel] for managing the task list
 */
@Composable
fun WellnessScreen(
    modifier: Modifier = Modifier,
    viewModel: WellnessViewModel = viewModel()
) {

    val count: MutableState<Int> = rememberSaveable { mutableStateOf(0) }
    //    var count by rememberSaveable { mutableStateOf(0) }
//    val list: MutableList<WellnessTask> = rememberSaveable {
//        mutableStateListOf<WellnessTask>().apply {
//            addAll(WellnessTasksList().getWellnessTasks())
//        }
//    }
//    val list: MutableList<WellnessTask> =
//        rememberSaveable { getWellnessTasks().toMutableStateList() }

    Column {
        WaterCounter(
            modifier,
            count.value,
            onClearWaterCount = {
                count.value = 0
            },
            onIncreaseWaterCount = {
                count.value++
            }
        )

        WellnessTasksList(
            tasks = viewModel.tasks,
            onClose = { task -> viewModel.removeTask(task) },
            onCheckedChange = { task, checked -> viewModel.changeTaskCheck(task, checked) }
        )
    }
}