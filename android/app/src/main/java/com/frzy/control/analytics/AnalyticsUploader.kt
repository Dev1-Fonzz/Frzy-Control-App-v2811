package com.frzy.control.analytics

import com.frzy.control.data.NetworkClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.io.File

class AnalyticsUploader(
    private val analytics: Analytics,
    private val networkClient: NetworkClient
) {
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    
    fun uploadAnalytics() {
        scope.launch {
            val events = analytics.exportAnalytics()
            if (events.isNotEmpty()) {
                try {
                    networkClient.post("/analytics", mapOf("events" to events))
                } catch (e: Exception) {
                    // Will retry on next sync
                }
            }
        }
    }
    
    fun uploadBatch(events: List<AnalyticsEvent>) {
        scope.launch {
            try {
                networkClient.post("/analytics/batch", events)
            } catch (e: Exception) {
                // Queue for retry
            }
        }
    }
}
