package com.frzy.control.backup

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

class BackupScheduler(private val context: Context) {
    fun scheduleAutomaticBackup() {
        val backupWork = PeriodicWorkRequestBuilder<BackupWorker>(
            1, TimeUnit.DAYS
        ).build()
        
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "automatic_backup",
            ExistingPeriodicWorkPolicy.KEEP,
            backupWork
        )
    }
    
    fun scheduleBackupCleanup() {
        val cleanupWork = PeriodicWorkRequestBuilder<BackupCleanupWorker>(
            7, TimeUnit.DAYS
        ).build()
        
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "backup_cleanup",
            ExistingPeriodicWorkPolicy.KEEP,
            cleanupWork
        )
    }
}

class BackupWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    override suspend fun doWork(): Result = try {
        Result.success()
    } catch (e: Exception) {
        Result.retry()
    }
}

class BackupCleanupWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    override suspend fun doWork(): Result = try {
        Result.success()
    } catch (e: Exception) {
        Result.retry()
    }
}
