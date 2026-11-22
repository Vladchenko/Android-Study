package com.example.vladislav.androidstudy.kotlin.sometasks.timer2

import androidx.annotation.StringRes

sealed class Timer2ButtonsUiState {
    data class Running(@field:StringRes val startStopButtonName: Int) : Timer2ButtonsUiState()
    data class Paused(@field:StringRes val pauseMeterButtonName: Int) : Timer2ButtonsUiState()
    data class Stopped(
        @field:StringRes
        val startStopButtonName: Int,
        @field:StringRes
        val pauseMeterButtonName: Int
    ) : Timer2ButtonsUiState()
}