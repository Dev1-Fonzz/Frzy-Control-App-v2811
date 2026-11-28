package com.frzy.control.config

import android.content.Context
import com.frzy.control.core.Prefs

class ConfigProvider(context: Context) {
    private val prefs = Prefs(context)
    
    fun getApiUrl(): String = prefs.getString("api_url", "https://your-api.com")
    fun setApiUrl(url: String) = prefs.setString("api_url", url)
    
    fun getLocationUpdateInterval(): Long = prefs.getLong("location_update_interval", 5000)
    fun setLocationUpdateInterval(ms: Long) = prefs.setLong("location_update_interval", ms)
    
    fun getSyncInterval(): Long = prefs.getLong("sync_interval", 30000)
    fun setSyncInterval(ms: Long) = prefs.setLong("sync_interval", ms)
    
    fun isDebugMode(): Boolean = prefs.getBoolean("debug_mode", false)
    fun setDebugMode(enabled: Boolean) = prefs.setBoolean("debug_mode", enabled)
    
    fun getBatteryThreshold(): Int = prefs.getInt("battery_threshold", 20)
    fun setBatteryThreshold(percent: Int) = prefs.setInt("battery_threshold", percent)
    
    fun isLocationTrackingEnabled(): Boolean = prefs.getBoolean("location_enabled", true)
    fun setLocationTrackingEnabled(enabled: Boolean) = prefs.setBoolean("location_enabled", enabled)
    
    fun getMaxRetries(): Int = prefs.getInt("max_retries", 3)
    fun setMaxRetries(count: Int) = prefs.setInt("max_retries", count)
}
