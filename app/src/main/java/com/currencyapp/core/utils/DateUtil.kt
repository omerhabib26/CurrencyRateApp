package com.currencyapp.core.utils

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object DateUtil {
    private val timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss")

    fun getCurrentTime(): String {
        val currentTime = LocalDateTime.now()
        return currentTime.format(timeFormat)
    }
}
