package com.frzy.control.domain

import kotlinx.serialization.Serializable

@Serializable data class ApiResponse<T>(val success: Boolean, val data: T?, val error: String?)
@Serializable data class CommandResponse(val id: String, val status: String, val result: String?)
@Serializable data class LocationResponse(val latitude: Double, val longitude: Double, val accuracy: Float)
@Serializable data class AppUsageResponse(val packageName: String, val appName: String, val timeMs: Long)
@Serializable data class DeviceResponse(val id: String, val name: String, val online: Boolean)
@Serializable data class SyncResponse(val commands: List<CommandResponse>, val timestamp: Long)
