package com.frzy.control.control

import android.app.admin.DevicePolicyManager
import android.content.Context

class DeviceControl(private val context: Context) {
    private val devicePolicyManager = context.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
    
    fun lockDevice() {
        devicePolicyManager.lockNow()
    }
    
    fun setPassword(password: String): Boolean {
        return try {
            devicePolicyManager.resetPassword(password, 0)
            true
        } catch (e: Exception) {
            false
        }
    }
}
