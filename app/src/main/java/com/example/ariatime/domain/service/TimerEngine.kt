package com.example.ariatime.domain.service

import com.example.ariatime.domain.entity.Timer
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class TimerEngine {
    private val _timerFlow = MutableStateFlow<Timer?>(null)
    val timerFlow: StateFlow<Timer?> = _timerFlow.asStateFlow()

    private var timerJob: Job? = null

    fun startTimer(timer: Timer) {
        _timerFlow.value = timer.start()

        timerJob?.cancel()
        timerJob = CoroutineScope(Dispatchers.Main).launch {
            while (_timerFlow.value?.isRunning() == true) {
                delay(1000L)
                _timerFlow.value?.let { currentTimer ->
                    val newTimer = currentTimer.tick()
                    _timerFlow.value = newTimer
                }


                if (_timerFlow.value?.isFinished() == true) {
                    break
                }
            }
        }
    }

    fun pauseTimer() {
        _timerFlow.value = _timerFlow.value?.pause()
        timerJob?.cancel()
    }

    fun resetTimer() {
        timerJob?.cancel()
        _timerFlow.value = _timerFlow.value?.reset()
    }

    fun setTimer(timer: Timer) {
        timerJob?.cancel()
        _timerFlow.value = timer
    }

    fun cleanup() {
        timerJob?.cancel()
    }
}