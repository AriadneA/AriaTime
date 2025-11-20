package com.example.ariatime.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ariatime.application.service.TimerService

class TimerViewModelFactory(
    private val timerService: TimerService
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TimerViewModel::class.java)) {
            return TimerViewModel(timerService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}