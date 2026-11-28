package com.frzy.control.config

data class RemoteConfigData(
    val locationUpdateIntervalMs: Long = 5000,
    val syncIntervalMs: Long = 30000,
    val batteryThreshold: Int = 20,
    val maxRetries: Int = 3,
    val commandTimeoutMs: Long = 10000,
    val enableNewFeatures: Boolean = false,
    val maintenanceMode: Boolean = false,
    val minAppVersion: String = "3.0.0"
)

class RemoteConfig(private val networkClient: com.frzy.control.data.NetworkClient) {
    private var config = RemoteConfigData()
    
    suspend fun fetchConfig() {
        try {
            val response = networkClient.get("/config")
            // Parse and update config
        } catch (e: Exception) {
            // Use defaults
        }
    }
    
    fun getConfig() = config
    
    fun isMaintenanceMode() = config.maintenanceMode
}
