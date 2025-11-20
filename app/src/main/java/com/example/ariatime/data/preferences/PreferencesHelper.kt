package com.example.ariatime.data.preferences

import android.content.Context
import android.content.SharedPreferences
import com.example.ariatime.domain.entity.Timer
import com.example.ariatime.domain.valueobject.Duration
import com.example.ariatime.domain.valueobject.TimerMode
import com.example.ariatime.domain.valueobject.TimerState

class PreferencesHelper(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("timer_prefs", Context.MODE_PRIVATE)

    fun saveTimer(timer: Timer) {
        prefs.edit().apply {
            putInt("duration", timer.duration.seconds)
            putInt("current_time", timer.currentTime.seconds)
            putString("mode", timer.mode.name)
            putString("state", timer.state.name)
            apply()
        }
    }

    fun getTimer(): Timer? {
        if (!prefs.contains("duration")) return null

        val duration = prefs.getInt("duration", 0)
        val currentTime = prefs.getInt("current_time", 0)
        val mode = TimerMode.valueOf(prefs.getString("mode", "COUNTDOWN") ?: "COUNTDOWN")
        val state = TimerState.valueOf(prefs.getString("state", "IDLE") ?: "IDLE")

        return Timer(
            duration = Duration(duration),
            currentTime = Duration(currentTime),
            mode = mode,
            state = state
        )
    }

    fun saveLastUsedMode(mode: TimerMode) {
        prefs.edit().putString("last_mode", mode.name).apply()
    }

    fun getLastUsedMode(): TimerMode {
        val modeName = prefs.getString("last_mode", "COUNTDOWN")
        return TimerMode.valueOf(modeName ?: "COUNTDOWN")
    }
}