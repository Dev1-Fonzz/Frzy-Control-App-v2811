package com.frzy.control.stats

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Statistics(
    val totalCommands: Int = 0,
    val successfulCommands: Int = 0,
    val failedCommands: Int = 0,
    val totalSyncTime: Long = 0,
    val lastSyncTime: Long = 0,
    val uptimeMs: Long = 0,
    val averageLatencyMs: Float = 0f
)

class StatisticsTracker {
    private val _stats = MutableStateFlow(Statistics())
    val stats: StateFlow<Statistics> = _stats
    
    fun recordCommandExecution(success: Boolean, latencyMs: Long) {
        val current = _stats.value
        _stats.value = if (success) {
            current.copy(
                totalCommands = current.totalCommands + 1,
                successfulCommands = current.successfulCommands + 1
            )
        } else {
            current.copy(
                totalCommands = current.totalCommands + 1,
                failedCommands = current.failedCommands + 1
            )
        }
    }
    
    fun recordSync(durationMs: Long) {
        val current = _stats.value
        _stats.value = current.copy(
            totalSyncTime = current.totalSyncTime + durationMs,
            lastSyncTime = System.currentTimeMillis()
        )
    }
    
    fun getSuccessRate(): Float {
        val current = _stats.value
        return if (current.totalCommands > 0) {
            (current.successfulCommands.toFloat() / current.totalCommands) * 100
        } else 0f
    }
}
