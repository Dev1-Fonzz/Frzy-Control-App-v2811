package com.frzy.control.profiling

class Profiler {
    private val measurements = mutableMapOf<String, MutableList<Long>>()
    
    fun startMeasurement(key: String): Long {
        return System.currentTimeMillis()
    }
    
    fun endMeasurement(key: String, startTime: Long) {
        val duration = System.currentTimeMillis() - startTime
        measurements.getOrPut(key) { mutableListOf() }.add(duration)
    }
    
    fun getStats(key: String): Stats? {
        val times = measurements[key] ?: return null
        return Stats(
            avg = times.average(),
            min = times.minOrNull() ?: 0,
            max = times.maxOrNull() ?: 0,
            count = times.size
        )
    }
    
    data class Stats(val avg: Double, val min: Long, val max: Long, val count: Int)
}
