package com.frzy.control.network

import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.TimeUnit

class HttpClient(private val timeout: Long = 10000) {
    fun get(url: String): String = executeRequest(url, "GET")
    
    fun post(url: String, body: String): String = executeRequest(url, "POST", body)
    
    private fun executeRequest(url: String, method: String, body: String? = null): String {
        val connection = URL(url).openConnection() as HttpURLConnection
        connection.requestMethod = method
        connection.connectTimeout = timeout.toInt()
        connection.readTimeout = timeout.toInt()
        
        if (body != null) {
            connection.doOutput = true
            connection.outputStream.write(body.toByteArray())
        }
        
        return connection.inputStream.bufferedReader().use { it.readText() }
    }
}
