package com.example.ariatime.presentation.viewmodel

import androidx.lifecycle.*
import com.example.ariatime.application.service.TimerService
import com.example.ariatime.domain.entity.Timer
import com.example.ariatime.domain.valueobject.TimerMode
import com.example.ariatime.domain.valueobject.TimerState
import kotlinx.coroutines.launch

class TimerViewModel(
    private val timerService: TimerService
) : ViewModel() {

    private val _uiState = MutableLiveData<TimerUiState>()
    val uiState: LiveData<TimerUiState> = _uiState

    init {
        viewModelScope.launch {
            // Observar mudanças no timer
            timerService.timerState.collect { timer ->
                timer?.let { updateUiState(it) }
            }
        }

        // Carregar timer salvo
        loadSavedTimer()
    }

    private fun updateUiState(timer: Timer) {
        val (minutes, seconds) = timer.currentTime.toMinutesAndSeconds()
        _uiState.value = TimerUiState(
            minutes = minutes,
            seconds = seconds,
            isRunning = timer.isRunning(),
            isPaused = timer.state == TimerState.PAUSED,
            isFinished = timer.isFinished(),
            mode = timer.mode,
            canStart = timer.state == TimerState.IDLE || timer.state == TimerState.PAUSED,
            canPause = timer.state == TimerState.RUNNING,
            canReset = timer.state != TimerState.IDLE
        )
    }

    fun setTimer(minutes: Int, seconds: Int, mode: TimerMode) {
        viewModelScope.launch {
            val totalSeconds = (minutes * 60) + seconds
            timerService.initializeTimer(totalSeconds, mode)
        }
    }

    fun startTimer() {
        viewModelScope.launch {
            timerService.startTimer()
        }
    }

    fun pauseTimer() {
        viewModelScope.launch {
            timerService.pauseTimer()
        }
    }

    fun resetTimer() {
        viewModelScope.launch {
            timerService.resetTimer()
        }
    }

    private fun loadSavedTimer() {
        viewModelScope.launch {
            val savedTimer = timerService.loadSavedTimer()
            if (savedTimer != null) {
                updateUiState(savedTimer)
            } else {
                // Timer padrão
                setTimer(5, 0, TimerMode.COUNTDOWN)
            }
        }
    }
}