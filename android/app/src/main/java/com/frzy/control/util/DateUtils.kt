package com.frzy.control.util

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    fun formatTime(timeMs: Long): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)
        return sdf.format(Date(timeMs))
    }
    
    fun getHoursAgo(timeMs: Long): Int {
        return ((System.currentTimeMillis() - timeMs) / 3600000).toInt()
    }
    
    fun getDaysAgo(timeMs: Long): Int {
        return ((System.currentTimeMillis() - timeMs) / 86400000).toInt()
    }
}
