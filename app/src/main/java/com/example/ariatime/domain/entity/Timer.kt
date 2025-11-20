package com.example.ariatime.domain.entity

import com.example.ariatime.domain.valueobject.Duration
import com.example.ariatime.domain.valueobject.TimerMode
import com.example.ariatime.domain.valueobject.TimerState

data class Timer(
    val id: String = "main_timer",
    val duration: Duration,
    val currentTime: Duration,
    val mode: TimerMode,
    val state: TimerState
) {
    fun start(): Timer = copy(state = TimerState.RUNNING)

    fun pause(): Timer = copy(state = TimerState.PAUSED)

    fun reset(): Timer = copy(
        currentTime = if (mode == TimerMode.COUNTDOWN) duration else Duration(0),
        state = TimerState.IDLE
    )

    fun tick(): Timer {
        return when (mode) {
            TimerMode.COUNTDOWN -> {
                val newTime = currentTime.decrease()
                copy(
                    currentTime = newTime,
                    state = if (newTime.seconds <= 0) TimerState.FINISHED else state
                )
            }
            TimerMode.STOPWATCH -> {
                copy(currentTime = Duration(currentTime.seconds + 1))
            }
        }
    }

    fun isFinished(): Boolean = state == TimerState.FINISHED
    fun isRunning(): Boolean = state == TimerState.RUNNING
}