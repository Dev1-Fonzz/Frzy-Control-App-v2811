package com.frzy.control.util

object FormatUtils {
    fun formatBytes(bytes: Long): String = when {
        bytes <= 0 -> "0 B"
        bytes < 1024 -> "$bytes B"
        bytes < 1024 * 1024 -> "${"%.1f".format(bytes / 1024.0)} KB"
        bytes < 1024 * 1024 * 1024 -> "${"%.1f".format(bytes / 1024.0 / 1024.0)} MB"
        else -> "${"%.1f".format(bytes / 1024.0 / 1024.0 / 1024.0)} GB"
    }
    
    fun formatDuration(ms: Long): String = when {
        ms < 1000 -> "$ms ms"
        ms < 60000 -> "${"%.1f".format(ms / 1000.0)} s"
        else -> "${"%.1f".format(ms / 60000.0)} min"
    }
    
    fun formatPercent(value: Float): String = "${"%.1f".format(value)}%"
}
