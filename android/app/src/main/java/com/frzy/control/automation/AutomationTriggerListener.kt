package com.frzy.control.automation

import android.location.Location
import com.frzy.control.location.GeofenceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class AutomationTriggerListener(
    private val automationExecutor: AutomationExecutor,
    private val geofenceManager: GeofenceManager
) {
    private val scope = CoroutineScope(Dispatchers.Default + Job())
    
    fun onLocationUpdate(location: Location) {
        scope.launch {
            val rules = automationExecutor.getRules()
            rules.filterIsInstance<AutomationRule>().forEach { rule ->
                if (rule.trigger is RuleTrigger.LocationTrigger) {
                    val trigger = rule.trigger as RuleTrigger.LocationTrigger
                    if (geofenceManager.isLocationInGeofence(location, 
                        com.frzy.control.location.GeofenceRule(
                            rule.id, rule.name, trigger.latitude, trigger.longitude, trigger.radiusMeter, null, null
                        ))) {
                        automationExecutor.executeRule(rule)
                    }
                }
            }
        }
    }
    
    fun onAppLaunched(packageName: String) {
        scope.launch {
            val rules = automationExecutor.getRules()
            rules.filterIsInstance<AutomationRule>().forEach { rule ->
                if (rule.trigger is RuleTrigger.AppLaunchTrigger) {
                    val trigger = rule.trigger as RuleTrigger.AppLaunchTrigger
                    if (trigger.packageName == packageName) {
                        automationExecutor.executeRule(rule)
                    }
                }
            }
        }
    }
}
