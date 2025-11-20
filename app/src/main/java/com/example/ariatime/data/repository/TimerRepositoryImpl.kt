package com.example.ariatime.data.repository

import com.example.ariatime.data.preferences.PreferencesHelper
import com.example.ariatime.domain.entity.Timer
import com.example.ariatime.domain.repository.TimerRepository
import com.example.ariatime.domain.valueobject.TimerMode

class TimerRepositoryImpl(
    private val preferencesHelper: PreferencesHelper
) : TimerRepository {

    override suspend fun getTimer(): Timer? {
        return preferencesHelper.getTimer()
    }

    override suspend fun saveTimer(timer: Timer) {
        preferencesHelper.saveTimer(timer)
    }

    override suspend fun getLastUsedMode(): TimerMode {
        return preferencesHelper.getLastUsedMode()
    }

    override suspend fun saveLastUsedMode(mode: TimerMode) {
        preferencesHelper.saveLastUsedMode(mode)
    }
}