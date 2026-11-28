package com.frzy.control.logging

import android.util.Log
import java.text.SimpleDateFormat
import java.util.*
import java.io.File

class TraceLogger(private val logsDir: File) {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)
    
    fun trace(tag: String, message: String, level: String = "INFO") {
        val timestamp = dateFormat.format(Date())
        val logLine = "$timestamp [$level] [$tag] $message"
        
        Log.println(when (level) {
            "DEBUG" -> Log.DEBUG
            "INFO" -> Log.INFO
            "WARN" -> Log.WARN
            "ERROR" -> Log.ERROR
            else -> Log.DEBUG
        }, tag, message)
        
        writeToFile(logLine)
    }
    
    private fun writeToFile(line: String) {
        try {
            logsDir.mkdirs()
            val logFile = File(logsDir, "frzy_${System.currentTimeMillis() / 86400000}.log")
            logFile.appendText(line + "
")
        } catch (e: Exception) {
            Log.e("TraceLogger", "Failed to write log", e)
        }
    }
}
