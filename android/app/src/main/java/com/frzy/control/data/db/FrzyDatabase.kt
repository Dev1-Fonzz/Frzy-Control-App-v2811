package com.frzy.control.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CommandEntity::class, LocationEntity::class, AppUsageEntity::class], version = 1)
abstract class FrzyDatabase : RoomDatabase() {
    abstract fun commandDao(): CommandDao
    abstract fun locationDao(): LocationDao
    abstract fun appUsageDao(): AppUsageDao
    
    companion object {
        @Volatile private var INSTANCE: FrzyDatabase? = null
        
        fun getInstance(context: Context): FrzyDatabase = INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(context, FrzyDatabase::class.java, "frzy_db")
                .fallbackToDestructiveMigration()
                .build()
                .also { INSTANCE = it }
        }
    }
}
