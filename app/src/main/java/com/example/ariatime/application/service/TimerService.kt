package com.example.ariatime.application.service

import com.example.ariatime.domain.entity.Timer
import com.example.ariatime.domain.repository.TimerRepository
import com.example.ariatime.domain.service.TimerEngine
import com.example.ariatime.domain.valueobject.Duration
import com.example.ariatime.domain.valueobject.TimerMode
import com.example.ariatime.domain.valueobject.TimerState

class TimerService(
    private val repository: TimerRepository,
    private val timerEngine: TimerEngine
) {
    val timerState = timerEngine.timerFlow

    suspend fun initializeTimer(initialDuration: Int, mode: TimerMode) {
        val duration = Duration(initialDuration)
        val timer = Timer(
            duration = duration,
            currentTime = if (mode == TimerMode.COUNTDOWN) duration else Duration(0),
            mode = mode,
            state = TimerState.IDLE
        )

        timerEngine.setTimer(timer)
        repository.saveTimer(timer)
        repository.saveLastUsedMode(mode)
    }

    suspend fun startTimer() {
        timerState.value?.let { timer ->
            timerEngine.startTimer(timer)
            repository.saveTimer(timer)
        }
    }

    suspend fun pauseTimer() {
        timerEngine.pauseTimer()
        timerState.value?.let { repository.saveTimer(it) }
    }

    suspend fun resetTimer() {
        timerEngine.resetTimer()
        timerState.value?.let { repository.saveTimer(it) }
    }

    suspend fun loadSavedTimer(): Timer? {
        return repository.getTimer()
    }

    suspend fun getLastUsedMode(): TimerMode {
        return repository.getLastUsedMode()
    }
}