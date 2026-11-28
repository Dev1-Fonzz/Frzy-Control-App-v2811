package com.frzy.control.features

object FeatureFlags {
    // Stability
    var enableLocationTracking = true
    var enableGeofencing = true
    var enableAppUsageTracking = true
    var enableMicrophoneControl = true
    var enableScreenMirroring = true
    var enableAutomation = true
    var enableTerminalDSL = true
    
    // Beta features
    var enableBatchCommands = false
    var enableAdvancedAnalytics = false
    var enableA_BTesting = false
    
    // Debug
    var enableDebugLogging = false
    var enableMockApi = false
    var enableOfflineMode = true
    
    fun isFeatureEnabled(feature: String): Boolean = when (feature) {
        "location" -> enableLocationTracking
        "geofence" -> enableGeofencing
        "app_usage" -> enableAppUsageTracking
        "microphone" -> enableMicrophoneControl
        "mirror" -> enableScreenMirroring
        "automation" -> enableAutomation
        "terminal" -> enableTerminalDSL
        else -> false
    }
}
