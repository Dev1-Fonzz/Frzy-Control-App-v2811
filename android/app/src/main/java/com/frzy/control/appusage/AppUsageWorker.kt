package com.frzy.control.appusage

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class AppUsageWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    override suspend fun doWork(): Result = try {
        Result.success()
    } catch (e: Exception) {
        Result.retry()
    }
}
