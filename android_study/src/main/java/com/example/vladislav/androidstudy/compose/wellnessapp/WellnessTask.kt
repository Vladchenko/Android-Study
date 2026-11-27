package com.example.vladislav.androidstudy.compose.wellnessapp

/**
 * Data model for a single wellness task.
 *
 * @property id unique task identifier
 * @property checked completion status (checked / unchecked)
 * @property label text label for the task
 */
data class WellnessTask(
    val id: Int,
    val checked: Boolean,
    val label: String
)