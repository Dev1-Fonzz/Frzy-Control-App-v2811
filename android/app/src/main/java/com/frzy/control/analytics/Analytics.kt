package com.frzy.control.analytics

import android.content.Context
import java.io.File

data class AnalyticsEvent(
    val name: String,
    val params: Map<String, String>,
    val timestamp: Long = System.currentTimeMillis()
)

class Analytics(private val context: Context) {
    private val analyticsDir = File(context.cacheDir, "analytics")
    
    init { analyticsDir.mkdirs() }
    
    fun logEvent(name: String, params: Map<String, String> = emptyMap()) {
        val event = AnalyticsEvent(name, params)
        val file = File(analyticsDir, "${System.currentTimeMillis()}_$name.json")
        // Write event to file
    }
    
    fun logFeatureUsage(featureName: String) {
        logEvent("feature_used", mapOf("feature" to featureName))
    }
    
    fun logError(errorMessage: String, errorType: String) {
        logEvent("error", mapOf("message" to errorMessage, "type" to errorType))
    }
    
    fun logNetworkRequest(endpoint: String, statusCode: Int, durationMs: Long) {
        logEvent("network_request", mapOf(
            "endpoint" to endpoint,
            "status" to statusCode.toString(),
            "duration_ms" to durationMs.toString()
        ))
    }
    
    fun exportAnalytics(): String {
        return analyticsDir.listFiles()?.map { it.readText() }?.joinToString("
") ?: ""
    }
}
