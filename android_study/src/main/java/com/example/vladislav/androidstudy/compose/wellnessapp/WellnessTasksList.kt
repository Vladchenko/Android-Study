package com.example.vladislav.androidstudy.compose.wellnessapp

class WellnessTaskList {
    fun getWellnessTasks() = List(30) { i -> WellnessTask(i, "Task # $i") }
}