package com.example.deadline.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class NotificationReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {
        val title = intent.getStringExtra("title")
            ?: return

        val message = intent.getStringExtra("message")
            ?: "Sinulla on muistutus!"

        val notificationId =
            intent.getIntExtra("notificationId", 0)

        NotificationService.showNotification(
            context = context,
            notificationId = notificationId,
            title = title,
            message = message
        )
    }
}