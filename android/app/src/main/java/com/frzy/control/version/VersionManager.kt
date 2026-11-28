package com.frzy.control.version

object VersionManager {
    const val APP_VERSION = "3.0.0"
    const val BUILD_NUMBER = 300
    const val API_VERSION = "v1"
    const val MIN_SERVER_VERSION = "3.0.0"
    const val MIN_DEVICE_API = 21
    const val TARGET_DEVICE_API = 34
    
    fun isVersionCompatible(serverVersion: String): Boolean {
        return compareVersions(serverVersion, MIN_SERVER_VERSION) >= 0
    }
    
    private fun compareVersions(v1: String, v2: String): Int {
        val parts1 = v1.split(".").map { it.toIntOrNull() ?: 0 }
        val parts2 = v2.split(".").map { it.toIntOrNull() ?: 0 }
        
        for (i in 0 until maxOf(parts1.size, parts2.size)) {
            val p1 = parts1.getOrNull(i) ?: 0
            val p2 = parts2.getOrNull(i) ?: 0
            if (p1 != p2) return p1 - p2
        }
        return 0
    }
}
