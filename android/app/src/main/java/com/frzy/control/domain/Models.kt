package com.frzy.control.domain

import kotlinx.serialization.Serializable

@Serializable data class Device(val id: String, val name: String, val model: String, val androidVersion: Int)
@Serializable data class User(val id: String, val email: String, val role: String)
@Serializable data class PairingInfo(val deviceId: String, val publicKey: String, val timestamp: Long)
@Serializable data class CommandResult(val id: String, val status: String, val result: String?, val error: String?)
@Serializable data class LocationData(val lat: Double, val lon: Double, val accuracy: Float, val timestamp: Long)
@Serializable data class AppUsageStats(val packageName: String, val appName: String, val timeMs: Long, val lastUsed: Long)
@Serializable data class AutomationTriggerEvent(val ruleId: String, val triggeredAt: Long, val triggerType: String)
@Serializable data class SyncState(val lastSyncTime: Long, val pendingCommands: Int, val lastError: String?)
@Serializable data class EncryptedPayload(val iv: String, val ciphertext: String, val tag: String)
@Serializable data class DeviceCapabilities(val supportedFeatures: List<String>, val apiVersion: String)
