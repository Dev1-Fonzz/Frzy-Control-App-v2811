package com.frzy.control.integrity

class DataValidator {
    fun validateCommand(action: String, payload: String?): Boolean {
        return when (action) {
            "lock", "unlock", "screen-on", "screen-off", "restart" -> true
            "get-location" -> true
            "get-app-usage" -> true
            "record-mic" -> payload?.toLongOrNull() != null
            "set-password" -> payload?.length in 4..20
            else -> false
        }
    }
    
    fun validateLocation(lat: Double, lon: Double, accuracy: Float): Boolean {
        return lat in -90.0..90.0 && lon in -180.0..180.0 && accuracy > 0
    }
    
    fun validateEmail(email: String): Boolean {
        return email.matches(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
    }
    
    fun validatePackageName(pkg: String): Boolean {
        return pkg.matches(Regex("^[a-z0-9]+(\.[a-z0-9]+)*$"))
    }
}
