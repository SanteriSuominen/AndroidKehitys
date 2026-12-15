package com.example.deadline.service

import android.app.AlarmManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.deadline.data.ReminderStorage

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {
        if (
            intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action ==
            AlarmManager.ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED
        ) {
            val storage = ReminderStorage(context)

            val reminders = storage.loadReminders()

            reminders.forEach { reminder ->

                NotificationScheduler.cancel(
                    context,
                    reminder.id
                )

                NotificationScheduler.schedule(
                    context,
                    reminder
                )
            }
        }
    }
}