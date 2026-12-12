package com.example.deadline.model

import java.time.LocalDateTime
import java.util.UUID

data class Reminder(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: Category,
    val description: String? = null,
    val firstReminder: LocalDateTime,
    val deadline: LocalDateTime? = null,
    val automaticReminders: Boolean = false
)