package com.frzy.control.recovery

sealed class RecoveryStrategy {
    object Retry : RecoveryStrategy()
    object Fallback : RecoveryStrategy()
    object Offline : RecoveryStrategy()
    object Queue : RecoveryStrategy()
    data class Custom(val action: suspend () -> Unit) : RecoveryStrategy()
}

class ErrorRecovery {
    suspend fun handleNetworkError(error: Exception, strategy: RecoveryStrategy) {
        when (strategy) {
            is RecoveryStrategy.Retry -> {
                // Retry with exponential backoff
            }
            is RecoveryStrategy.Fallback -> {
                // Use cached data or fallback endpoint
            }
            is RecoveryStrategy.Offline -> {
                // Queue for later sync
            }
            is RecoveryStrategy.Queue -> {
                // Add to retry queue
            }
            is RecoveryStrategy.Custom -> {
                // Custom recovery action
                strategy.action()
            }
        }
    }
}
