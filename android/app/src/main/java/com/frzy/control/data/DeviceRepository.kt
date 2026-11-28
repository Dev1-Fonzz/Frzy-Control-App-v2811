package com.frzy.control.data

import com.frzy.control.domain.Device
import com.frzy.control.cache.CacheManager
import com.frzy.control.core.exceptions.FrzyException

class DeviceRepository(
    private val networkClient: NetworkClient,
    private val cacheManager: CacheManager
) {
    suspend fun getDeviceInfo(): Result<Device> = try {
        val cached = cacheManager.get("device_info")
        if (cached != null) {
            return Result.success(parseDevice(cached))
        }
        
        val response = networkClient.get("/device/info")
        cacheManager.put("device_info", response, 60)
        Result.success(parseDevice(response))
    } catch (e: Exception) {
        Result.failure(FrzyException.NetworkException(e.message ?: "Unknown error"))
    }
    
    private fun parseDevice(json: String): Device {
        // Parse JSON
        return Device("id", "name", "model", 34)
    }
}
