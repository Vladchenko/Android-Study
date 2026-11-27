package com.example.vladislav.androidstudy.compose.wellnessapp

import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel

/**
 * [ViewModel] for managing a list of wellness tasks.
 *
 * Creates an initial list of 30 tasks upon initialization.
 * Provides methods for adding, removing, and updating tasks.
 * Internal state [_tasks] is encapsulated — the public [tasks] property
 * returns an immutable [List].
 *
 * @property tasks the public immutable task list
 */
class WellnessViewModel : ViewModel() {

    private val _tasks = getWellnessTasks().toMutableStateList()
    
    /**
     * Public immutable task list.
     *
     * Returns a [List] to encapsulate the internal mutable state [_tasks].
     */
    val tasks: List<WellnessTask> get() = _tasks

    /**
     * Generates the initial list of wellness tasks.
     *
     * @return a list of 30 tasks with unique [WellnessTask.id] and [checked = false]
     */
    fun getWellnessTasks() = List(30) { i ->
        WellnessTask(id = i, checked = false, label = "Task # $i")
    }

    /**
     * Adds a new task to the list.
     *
     * @param task the task to add
     */
    fun addTask(task: WellnessTask) {
        _tasks.add(task)
    }

    /**
     * Removes a task from the list by [WellnessTask.id].
     *
     * @param task the task to remove
     */
    fun removeTask(task: WellnessTask) {
        _tasks.removeAll { it.id == task.id }
    }

    /**
     * Updates the completion status of a task.
     *
     * Finds the task by [WellnessTask.id] and creates a new copy with the updated [WellnessTask.checked] field.
     *
     * @param task the task to update
     * @param checked the new completion status
     */
    fun changeTaskCheck(task: WellnessTask, checked: Boolean) {
        val index = _tasks.indexOfFirst { it.id == task.id }
        if (index != -1) _tasks[index] = _tasks[index].copy(checked = checked)
    }
}