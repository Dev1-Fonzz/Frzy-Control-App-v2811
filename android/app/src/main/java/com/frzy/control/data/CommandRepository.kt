package com.frzy.control.data

import com.frzy.control.domain.RemoteCommand

class CommandRepository(private val baseUrl: String) {
    suspend fun sendCommand(cmd: RemoteCommand): Result<String> = try {
        Result.success("{}")
    } catch (e: Exception) {
        Result.failure(e)
    }
}
