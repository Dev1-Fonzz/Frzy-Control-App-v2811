package com.frzy.control.auth

import android.content.Context
import com.frzy.control.core.Prefs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Session(
    val userId: String,
    val email: String,
    val token: String,
    val refreshToken: String,
    val expiresAt: Long
)

class SessionManager(context: Context) {
    private val prefs = Prefs(context)
    private val _session = MutableStateFlow<Session?>(null)
    val session: StateFlow<Session?> = _session
    
    fun saveSession(session: Session) {
        prefs.setString("session_user_id", session.userId)
        prefs.setString("session_email", session.email)
        prefs.setString("session_token", session.token)
        prefs.setString("session_refresh_token", session.refreshToken)
        prefs.setLong("session_expires_at", session.expiresAt)
        _session.value = session
    }
    
    fun getSession(): Session? {
        val userId = prefs.getString("session_user_id")
        if (userId.isEmpty()) return null
        
        return Session(
            userId = userId,
            email = prefs.getString("session_email"),
            token = prefs.getString("session_token"),
            refreshToken = prefs.getString("session_refresh_token"),
            expiresAt = prefs.getLong("session_expires_at")
        ).also { _session.value = it }
    }
    
    fun isSessionValid(): Boolean {
        val session = getSession() ?: return false
        return System.currentTimeMillis() < session.expiresAt
    }
    
    fun clearSession() {
        prefs.remove("session_user_id")
        prefs.remove("session_email")
        prefs.remove("session_token")
        prefs.remove("session_refresh_token")
        prefs.remove("session_expires_at")
        _session.value = null
    }
}
