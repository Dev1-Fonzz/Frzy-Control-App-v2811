package com.frzy.control.notification

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

class NotificationCenter(private val context: Context) {
    private val notificationManager = context.getSystemService(NotificationManager::class.java)
    private var nextId = 100
    
    fun showNotification(title: String, message: String, channel: String = "alerts"): Int {
        val id = nextId++
        val notification = NotificationCompat.Builder(context, channel)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setAutoCancel(true)
            .build()
        notificationManager?.notify(id, notification)
        return id
    }
    
    fun updateNotification(id: Int, title: String, message: String) {
        val notification = NotificationCompat.Builder(context, "alerts")
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()
        notificationManager?.notify(id, notification)
    }
    
    fun cancelNotification(id: Int) {
        notificationManager?.cancel(id)
    }
}
