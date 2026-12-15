package com.example.deadline.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.deadline.model.Reminder

class ReminderViewModel : ViewModel() {

    private val _reminders =
        MutableStateFlow<List<Reminder>>(emptyList())

    val reminders = _reminders.asStateFlow()

    fun addReminder(reminder: Reminder) {
        _reminders.update { list ->
            list + reminder
        }
    }

    fun updateReminder(reminder: Reminder) {
        _reminders.update { list ->
            list.map {
                if (it.id == reminder.id) reminder else it
            }
        }
    }

    fun removeReminder(id: String) {
        _reminders.update { list ->
            list.filter { it.id != id }
        }
    }

    fun getReminder(id: String): Reminder? {
        return _reminders.value.find { it.id == id }
    }
}