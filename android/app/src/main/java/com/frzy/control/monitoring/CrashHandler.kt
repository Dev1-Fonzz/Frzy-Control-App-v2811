package com.frzy.control.monitoring

import android.content.Context
import android.util.Log
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class CrashHandler(private val context: Context) : Thread.UncaughtExceptionHandler {
    private val crashDir = File(context.cacheDir, "crashes")
    
    override fun uncaughtException(t: Thread, e: Throwable) {
        val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date())
        val crashLog = "$timestamp\n${e.stackTraceToString()}"
        
        crashDir.mkdirs()
        File(crashDir, "crash_${System.currentTimeMillis()}.log").writeText(crashLog)
        
        Log.e("CrashHandler", "Uncaught exception", e)
    }
    
    fun getCrashLogs(): List<File> = crashDir.listFiles()?.toList() ?: emptyList()
    
    fun clearCrashLogs() = crashDir.deleteRecursively()
}
