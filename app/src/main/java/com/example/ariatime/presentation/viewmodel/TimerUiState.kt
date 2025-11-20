package com.example.ariatime.presentation.viewmodel

import com.example.ariatime.domain.valueobject.TimerMode

data class TimerUiState(
    val minutes: Int = 0,
    val seconds: Int = 0,
    val isRunning: Boolean = false,
    val isPaused: Boolean = false,
    val isFinished: Boolean = false,
    val mode: TimerMode = TimerMode.COUNTDOWN,
    val canStart: Boolean = true,
    val canPause: Boolean = false,
    val canReset: Boolean = false
)