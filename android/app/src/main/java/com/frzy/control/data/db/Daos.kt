package com.frzy.control.data.db

import androidx.room.*

@Dao interface CommandDao {
    @Insert suspend fun insert(cmd: CommandEntity)
    @Update suspend fun update(cmd: CommandEntity)
    @Delete suspend fun delete(cmd: CommandEntity)
    @Query("SELECT * FROM commands WHERE status = 'pending' ORDER BY createdAt ASC")
    suspend fun getPendingCommands(): List<CommandEntity>
    @Query("DELETE FROM commands WHERE createdAt < :beforeTime") suspend fun deleteOldCommands(beforeTime: Long)
}

@Dao interface LocationDao {
    @Insert suspend fun insert(loc: LocationEntity)
    @Query("SELECT * FROM locations WHERE synced = 0") suspend fun getUnsyncedLocations(): List<LocationEntity>
    @Query("UPDATE locations SET synced = 1 WHERE id IN (:ids)") suspend fun markSynced(ids: List<String>)
    @Query("DELETE FROM locations WHERE recordedAt < :beforeTime") suspend fun deleteOldLocations(beforeTime: Long)
}

@Dao interface AppUsageDao {
    @Insert suspend fun insert(usage: AppUsageEntity)
    @Query("SELECT * FROM app_usage WHERE synced = 0") suspend fun getUnsyncedUsage(): List<AppUsageEntity>
    @Query("UPDATE app_usage SET synced = 1 WHERE id IN (:ids)") suspend fun markSynced(ids: List<String>)
}
