package com.frzy.control.notification

import android.app.NotificationChannel
import android.app.NotificationManager as AndroidNotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat

class NotificationManager(private val context: Context) {
    private val notificationManager = context.getSystemService(AndroidNotificationManager::class.java)
    
    init {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channels = listOf(
                NotificationChannel("commands", "Commands", AndroidNotificationManager.IMPORTANCE_HIGH),
                NotificationChannel("alerts", "Alerts", AndroidNotificationManager.IMPORTANCE_DEFAULT),
                NotificationChannel("sync", "Sync Status", AndroidNotificationManager.IMPORTANCE_LOW)
            )
            channels.forEach { notificationManager?.createNotificationChannel(it) }
        }
    }
    
    fun showCommandNotification(title: String, message: String) {
        val notification = NotificationCompat.Builder(context, "commands")
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setAutoCancel(true)
            .build()
        notificationManager?.notify(1, notification)
    }
    
    fun showAlertNotification(title: String, message: String, action: String) {
        val notification = NotificationCompat.Builder(context, "alerts")
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .addAction(0, action, PendingIntent.getActivity(context, 0, Intent(), PendingIntent.FLAG_IMMUTABLE))
            .build()
        notificationManager?.notify(2, notification)
    }
    
    fun showSyncNotification(message: String, progress: Int? = null) {
        val builder = NotificationCompat.Builder(context, "sync")
            .setContentTitle("Syncing...")
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
        
        if (progress != null) {
            builder.setProgress(100, progress, false)
        }
        
        notificationManager?.notify(3, builder.build())
    }
}
