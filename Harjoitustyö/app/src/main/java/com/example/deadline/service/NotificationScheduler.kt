package com.example.deadline.service

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import com.example.deadline.model.Reminder
import java.time.ZoneId

object NotificationScheduler {

    fun schedule(
        context: Context,
        reminder: Reminder
    ) {
        val alarmManager = context.getSystemService(
            AlarmManager::class.java
        )

        val times =
            ReminderScheduler.getReminderTimes(reminder)

        times.forEachIndexed { index, time ->

            val triggerTime = time
                .atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli()

            val notificationId =
                "${reminder.id}_$index".hashCode()

            val intent = createIntent(
                context,
                reminder.id,
                index
            ).apply {
                putExtra("title", reminder.title)

                putExtra(
                    "message",
                    reminder.description
                        ?: "Muista tehtäväsi!"
                )

                putExtra(
                    "notificationId",
                    notificationId
                )
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                        PendingIntent.FLAG_IMMUTABLE
            )

            try {
                if (
                    Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
                    alarmManager.canScheduleExactAlarms()
                ) {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerTime,
                        pendingIntent
                    )
                } else {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerTime,
                        pendingIntent
                    )
                }
            } catch (e: SecurityException) {
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    pendingIntent
                )
            }
        }
    }

    fun cancel(
        context: Context,
        reminderId: String
    ) {
        val alarmManager = context.getSystemService(
            AlarmManager::class.java
        )

        repeat(7) { index ->

            val intent = createIntent(
                context,
                reminderId,
                index
            )

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                0,
                intent,
                PendingIntent.FLAG_NO_CREATE or
                        PendingIntent.FLAG_IMMUTABLE
            )

            pendingIntent?.let {
                alarmManager.cancel(it)
                it.cancel()
            }
        }
    }

    private fun createIntent(
        context: Context,
        reminderId: String,
        index: Int
    ): Intent {
        return Intent(
            context,
            NotificationReceiver::class.java
        ).apply {
            data = Uri.parse(
                "deadline://reminder/$reminderId/$index"
            )
        }
    }
}