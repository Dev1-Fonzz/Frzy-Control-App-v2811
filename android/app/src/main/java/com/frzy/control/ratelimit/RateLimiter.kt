package com.frzy.control.ratelimit

class RateLimiter(private val maxRequests: Int, private val windowMs: Long) {
    private val requestTimestamps = mutableListOf<Long>()
    
    fun allowRequest(): Boolean {
        val now = System.currentTimeMillis()
        requestTimestamps.removeAll { now - it > windowMs }
        
        return if (requestTimestamps.size < maxRequests) {
            requestTimestamps.add(now)
            true
        } else {
            false
        }
    }
    
    fun getRemainingRequests(): Int = maxRequests - requestTimestamps.size
    
    fun getResetTimeMs(): Long {
        return if (requestTimestamps.isNotEmpty()) {
            requestTimestamps.first() + windowMs - System.currentTimeMillis()
        } else 0
    }
    
    fun reset() = requestTimestamps.clear()
}
