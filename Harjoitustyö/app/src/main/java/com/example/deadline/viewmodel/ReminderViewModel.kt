package com.example.deadline.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.deadline.model.Reminder
import com.example.deadline.data.ReminderStorage

class ReminderViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val storage = ReminderStorage(application)

    private val _reminders =
        MutableStateFlow<List<Reminder>>(
            storage.loadReminders()
        )

    val reminders = _reminders.asStateFlow()

    fun addReminder(reminder: Reminder) {

        _reminders.update { list ->
            list + reminder
        }

        saveReminders()
    }

    fun updateReminder(reminder: Reminder) {

        _reminders.update { list ->
            list.map {
                if (it.id == reminder.id) reminder else it
            }
        }

        saveReminders()
    }

    fun removeReminder(id: String) {

        _reminders.update { list ->
            list.filter { it.id != id }
        }

        saveReminders()
    }

    fun getReminder(id: String): Reminder? {
        return _reminders.value.find { it.id == id }
    }

    private fun saveReminders() {
        storage.saveReminders(_reminders.value)
    }
}