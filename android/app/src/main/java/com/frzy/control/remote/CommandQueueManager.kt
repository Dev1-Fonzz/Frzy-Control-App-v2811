package com.frzy.control.remote

import com.frzy.control.data.db.FrzyDatabase
import com.frzy.control.data.db.CommandEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CommandQueueManager(private val database: FrzyDatabase) {
    private val _queueSize = MutableStateFlow(0)
    val queueSize: StateFlow<Int> = _queueSize
    
    suspend fun queueCommand(id: String, action: String, payload: String? = null) {
        val cmd = CommandEntity(
            id = id,
            action = action,
            payload = payload,
            status = "pending",
            createdAt = System.currentTimeMillis(),
            retryCount = 0
        )
        database.commandDao().insert(cmd)
        updateQueueSize()
    }
    
    suspend fun markExecuted(id: String) {
        val pending = database.commandDao().getPendingCommands()
        pending.find { it.id == id }?.let {
            database.commandDao().update(it.copy(status = "executed"))
            updateQueueSize()
        }
    }
    
    suspend fun retryFailed() {
        val pending = database.commandDao().getPendingCommands()
        pending.filter { it.retryCount < 3 }.forEach {
            database.commandDao().update(it.copy(retryCount = it.retryCount + 1))
        }
    }
    
    private suspend fun updateQueueSize() {
        _queueSize.value = database.commandDao().getPendingCommands().size
    }
}
