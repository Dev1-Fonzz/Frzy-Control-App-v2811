package com.frzy.control.location

import android.content.Context
import android.location.Location
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.tasks.await

class LocationManager(private val context: Context) {
    private val client = LocationServices.getFusedLocationProviderClient(context)
    
    suspend fun getCurrentLocation(): Location? = try {
        client.lastLocation.await()
    } catch (e: Exception) {
        null
    }
}
