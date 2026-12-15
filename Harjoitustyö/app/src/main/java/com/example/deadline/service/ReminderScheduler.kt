package com.example.deadline.service

import com.example.deadline.model.Reminder
import java.time.LocalDateTime

object ReminderScheduler {

    fun getReminderTimes(
        reminder: Reminder
    ): List<LocalDateTime> {

        val times = mutableListOf<LocalDateTime>()

        times.add(reminder.firstReminder)

        val deadline = reminder.deadline

        if (deadline != null && reminder.automaticReminders) {
            times.add(deadline.minusDays(5))
            times.add(deadline.minusDays(3))
            times.add(deadline.minusDays(1))

            times.add(deadline.minusHours(5))
            times.add(deadline.minusHours(3))
            times.add(deadline.minusHours(1))
        }

        val now = LocalDateTime.now()

        return times
            .filter { it.isAfter(now) }
            .distinct()
            .sorted()
    }
}