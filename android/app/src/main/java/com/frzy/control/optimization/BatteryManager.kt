package com.frzy.control.optimization

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BatteryManager(private val context: Context) {
    private val _batteryPercent = MutableStateFlow(100)
    val batteryPercent: StateFlow<Int> = _batteryPercent
    
    fun getBatteryLevel(): Int {
        val ifilter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        val batteryStatus = context.registerReceiver(null, ifilter) ?: return 100
        return batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, 100)
    }
    
    fun isLowBattery(): Boolean = getBatteryLevel() < 20
    
    fun isChargingStatus(): Boolean {
        val ifilter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        val batteryStatus = context.registerReceiver(null, ifilter) ?: return false
        val status = batteryStatus.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
        return status == BatteryManager.BATTERY_STATUS_CHARGING || status == BatteryManager.BATTERY_STATUS_FULL
    }
    
    fun optimizeForBattery() {
        // Reduce sync frequency, disable unnecessary features
    }
    
    fun optimizeForAC() {
        // Enable all features
    }
}
