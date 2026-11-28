package com.frzy.control.network

import com.frzy.control.version.VersionManager
import com.frzy.control.security.SecurityManager

class RequestInterceptor(private val securityManager: SecurityManager) {
    fun intercept(request: HttpRequest): HttpRequest {
        return request.apply {
            // Add version header
            addHeader("X-API-Version", VersionManager.API_VERSION)
            addHeader("X-App-Version", VersionManager.APP_VERSION)
            addHeader("X-Build-Number", VersionManager.BUILD_NUMBER.toString())
            
            // Sign request
            val timestamp = System.currentTimeMillis()
            addHeader("X-Timestamp", timestamp.toString())
            addHeader("X-Signature", signRequest(this, timestamp))
        }
    }
    
    private fun signRequest(request: HttpRequest, timestamp: Long): String {
        val dataToSign = "$timestamp${request.method}${request.url}${request.body}"
        return securityManager.signData(dataToSign)
    }
}

data class HttpRequest(
    val method: String,
    val url: String,
    val headers: MutableMap<String, String> = mutableMapOf(),
    val body: String = ""
) {
    fun addHeader(key: String, value: String) { headers[key] = value }
}
