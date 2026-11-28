package com.frzy.control.di

import android.content.Context
import com.frzy.control.data.NetworkClient
import com.frzy.control.network.ConnectionManager
import com.frzy.control.security.SecurityManager
import com.frzy.control.sync.SyncManager
import com.frzy.control.offline.OfflineManager
import com.frzy.control.cache.CacheManager
import com.frzy.control.monitoring.CrashHandler
import com.frzy.control.monitoring.PerformanceMonitor
import com.frzy.control.optimization.BatteryManager

class AppContainer(context: Context) {
    val networkClient = NetworkClient("https://your-api.com", "api-key")
    val connectionManager = ConnectionManager(context)
    val securityManager = SecurityManager(context)
    val syncManager = SyncManager(context, connectionManager, networkClient)
    val offlineManager = OfflineManager(context)
    val cacheManager = CacheManager(context)
    val crashHandler = CrashHandler(context)
    val performanceMonitor = PerformanceMonitor(context)
    val batteryManager = BatteryManager(context)
    
    init {
        Thread.setDefaultUncaughtExceptionHandler(crashHandler)
        syncManager.startAutoSync()
    }
}
