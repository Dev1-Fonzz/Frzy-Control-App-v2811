package com.frzy.control.offline

import android.content.Context
import com.frzy.control.data.db.FrzyDatabase
import com.frzy.control.data.db.CommandEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class OfflineManager(private val context: Context) {
    private val db = FrzyDatabase.getInstance(context)
    private val _offlineQueue = MutableStateFlow<List<CommandEntity>>(emptyList())
    val offlineQueue: StateFlow<List<CommandEntity>> = _offlineQueue
    
    suspend fun queueOfflineCommand(id: String, action: String, payload: String?) {
        val cmd = CommandEntity(
            id = id,
            action = action,
            payload = payload,
            status = "offline_pending",
            createdAt = System.currentTimeMillis()
        )
        db.commandDao().insert(cmd)
        _offlineQueue.value = db.commandDao().getPendingCommands()
    }
    
    suspend fun processOfflineQueue(sync: suspend (CommandEntity) -> Boolean) {
        val pending = db.commandDao().getPendingCommands()
        for (cmd in pending) {
            if (sync(cmd)) {
                db.commandDao().update(cmd.copy(status = "synced"))
            }
        }
        _offlineQueue.value = db.commandDao().getPendingCommands()
    }
    
    fun getOfflineQueueSize(): Int = _offlineQueue.value.size
}
