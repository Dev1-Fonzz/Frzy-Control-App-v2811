package com.frzy.control.location

import android.content.Context

data class GeofenceRule(
    val id: String,
    val latitude: Double,
    val longitude: Double,
    val radiusMeter: Float,
    val onEnter: String?,
    val onExit: String?
)

class GeofenceManager(private val context: Context) {
    private val rules = mutableListOf<GeofenceRule>()
    
    fun addRule(rule: GeofenceRule) {
        rules.add(rule)
    }
    
    fun getRules(): List<GeofenceRule> = rules.toList()
}
