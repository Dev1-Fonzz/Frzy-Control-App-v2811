package com.frzy.control.core.recovery

import kotlin.math.min
import kotlin.random.Random

data class RetryPolicy(
    val maxRetries: Int = 3,
    val initialDelayMs: Long = 1000,
    val maxDelayMs: Long = 30000,
    val multiplier: Double = 2.0
) {
    fun getDelayMs(attemptNumber: Int): Long {
        val baseDelay = (initialDelayMs * kotlin.math.pow(multiplier, attemptNumber.toDouble())).toLong()
        val jitterMs = Random.nextLong(baseDelay / 2)
        return min(baseDelay + jitterMs, maxDelayMs)
    }
    
    fun shouldRetry(attemptNumber: Int): Boolean = attemptNumber < maxRetries
}

suspend inline fun <T> withRetry(policy: RetryPolicy, block: suspend () -> T): T {
    var lastException: Exception? = null
    
    repeat(policy.maxRetries) { attempt ->
        try {
            return block()
        } catch (e: Exception) {
            lastException = e
            if (policy.shouldRetry(attempt + 1)) {
                kotlinx.coroutines.delay(policy.getDelayMs(attempt))
            }
        }
    }
    
    throw lastException ?: Exception("Max retries exceeded")
}
