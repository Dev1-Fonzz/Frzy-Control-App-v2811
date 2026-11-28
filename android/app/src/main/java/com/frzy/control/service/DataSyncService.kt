package com.frzy.control.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class DataSyncService : Service() {
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startSync()
        return START_STICKY
    }
    
    private fun startSync() {
        scope.launch {
            while (true) {
                // Sync data periodically
                kotlinx.coroutines.delay(30000)
            }
        }
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
}
