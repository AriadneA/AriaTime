package com.example.ariatime.domain.repository

import com.example.ariatime.domain.entity.Timer
import com.example.ariatime.domain.valueobject.TimerMode

interface TimerRepository {
    suspend fun getTimer(): Timer?
    suspend fun saveTimer(timer: Timer)
    suspend fun getLastUsedMode(): TimerMode
    suspend fun saveLastUsedMode(mode: TimerMode)
}