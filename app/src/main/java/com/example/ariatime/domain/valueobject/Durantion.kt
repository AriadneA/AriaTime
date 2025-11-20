package com.example.ariatime.domain.valueobject

data class Duration(val seconds: Int) {
    fun toMinutesAndSeconds(): Pair<Int, Int> {
        return Pair(seconds / 60, seconds % 60)
    }

    fun isValid(): Boolean = seconds >= 0

    fun decrease(): Duration = if (seconds > 0) Duration(seconds - 1) else this
}