package com.frzy.control.monitoring

import android.app.ActivityManager
import android.content.Context
import android.os.Debug
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class PerformanceMetrics(
    val memoryUsageMB: Int,
    val nativeMemoryMB: Int,
    val batteryPercent: Int,
    val cpuUsagePercent: Float
)

class PerformanceMonitor(private val context: Context) {
    private val activityManager = context.getSystemService(ActivityManager::class.java)
    private val _metrics = MutableStateFlow<PerformanceMetrics?>(null)
    val metrics: StateFlow<PerformanceMetrics?> = _metrics
    
    fun captureMetrics(): PerformanceMetrics {
        val runtime = Runtime.getRuntime()
        val usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024
        val nativeHeap = Debug.getNativeHeap().sumOf { it.sizeMB }
        
        return PerformanceMetrics(
            memoryUsageMB = usedMemory.toInt(),
            nativeMemoryMB = nativeHeap,
            batteryPercent = getBatteryPercent(),
            cpuUsagePercent = getCpuUsage()
        ).also { _metrics.value = it }
    }
    
    private fun getBatteryPercent(): Int {
        val batteryManager = context.getSystemService(android.os.BatteryManager::class.java)
        return batteryManager?.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CHARGE_COUNTER) ?: 0
    }
    
    private fun getCpuUsage(): Float = 0f // Placeholder
}
