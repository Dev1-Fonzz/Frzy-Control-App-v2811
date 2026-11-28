package com.frzy.control.device

import android.content.Context
import android.os.Build
import com.frzy.control.data.NetworkClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

data class DeviceInfo(
    val deviceId: String,
    val manufacturer: String = Build.MANUFACTURER,
    val model: String = Build.MODEL,
    val androidVersion: Int = Build.VERSION.SDK_INT,
    val brand: String = Build.BRAND,
    val hardware: String = Build.HARDWARE,
    val product: String = Build.PRODUCT,
    val device: String = Build.DEVICE,
    val fingerprint: String = Build.FINGERPRINT,
    val buildId: String = Build.ID,
    val displayName: String = Build.DISPLAY,
    val buildType: String = Build.TYPE,
    val buildTags: String = Build.TAGS,
    val cpuAbi: String = Build.CPU_ABI
)

class DeviceInfoReporter(
    private val context: Context,
    private val deviceId: String,
    private val networkClient: NetworkClient
) {
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    
    fun reportDeviceInfo() {
        scope.launch {
            val info = DeviceInfo(deviceId)
            try {
                networkClient.post("/device/info", info)
            } catch (e: Exception) {
                // Silently fail
            }
        }
    }
}
