package com.frzy.control.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "commands")
data class CommandEntity(
    @PrimaryKey val id: String,
    val action: String,
    val payload: String?,
    val status: String,
    val createdAt: Long,
    val retryCount: Int = 0
)

@Entity(tableName = "locations")
data class LocationEntity(
    @PrimaryKey val id: String,
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val recordedAt: Long,
    val synced: Boolean = false
)

@Entity(tableName = "app_usage")
data class AppUsageEntity(
    @PrimaryKey val id: String,
    val packageName: String,
    val appName: String,
    val totalTimeMs: Long,
    val recordedDate: String,
    val synced: Boolean = false
)
