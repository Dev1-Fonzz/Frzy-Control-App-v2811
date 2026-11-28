package com.frzy.control.sync

import android.content.Context
import com.frzy.control.data.db.FrzyDatabase
import com.frzy.control.network.ConnectionManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SyncManager(
    private val context: Context,
    private val connectionManager: ConnectionManager,
    private val networkClient: com.frzy.control.data.NetworkClient
) {
    private val db = FrzyDatabase.getInstance(context)
    private val scope = CoroutineScope(Dispatchers.IO)
    
    fun startAutoSync() {
        scope.launch {
            while (true) {
                if (connectionManager.isOnline.value) {
                    syncPendingCommands()
                    syncLocations()
                    syncAppUsage()
                }
                kotlinx.coroutines.delay(30000) // Sync every 30s
            }
        }
    }
    
    private suspend fun syncPendingCommands() {
        val commands = db.commandDao().getPendingCommands()
        commands.forEach { cmd ->
            try {
                networkClient.post("/commands", mapOf("id" to cmd.id, "action" to cmd.action))
                db.commandDao().update(cmd.copy(status = "synced"))
            } catch (e: Exception) {
                // Retry on next sync
            }
        }
    }
    
    private suspend fun syncLocations() {
        val locations = db.locationDao().getUnsyncedLocations()
        if (locations.isNotEmpty()) {
            try {
                networkClient.post("/locations/batch", locations)
                db.locationDao().markSynced(locations.map { it.id })
            } catch (e: Exception) {
                // Will retry
            }
        }
    }
    
    private suspend fun syncAppUsage() {
        val usage = db.appUsageDao().getUnsyncedUsage()
        if (usage.isNotEmpty()) {
            try {
                networkClient.post("/app-usage/batch", usage)
                db.appUsageDao().markSynced(usage.map { it.id })
            } catch (e: Exception) {
                // Will retry
            }
        }
    }
}
