package com.frzy.control.data

import android.content.Context
import java.io.File

class SessionStore(private val context: Context) {
    private val file = File(context.filesDir, "session.dat")
    
    fun saveSession(deviceId: String, email: String) {
        file.writeText("$deviceId|$email")
    }
    
    fun getSession(): Pair<String, String>? {
        return if (file.exists()) {
            val parts = file.readText().split("|")
            if (parts.size == 2) Pair(parts[0], parts[1]) else null
        } else null
    }
    
    fun clearSession() {
        file.delete()
    }
}
