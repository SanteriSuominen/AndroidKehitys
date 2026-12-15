package com.example.deadline.data

import android.content.Context
import com.example.deadline.model.Category
import com.example.deadline.model.Reminder
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDateTime

class ReminderStorage(context: Context) {

    private val preferences =
        context.getSharedPreferences(
            "deadline_storage",
            Context.MODE_PRIVATE
        )

    fun saveReminders(reminders: List<Reminder>) {

        val jsonArray = JSONArray()

        reminders.forEach { reminder ->

            val json = JSONObject().apply {
                put("id", reminder.id)
                put("title", reminder.title)
                put("category", reminder.category.name)

                put(
                    "description",
                    reminder.description ?: JSONObject.NULL
                )

                put(
                    "firstReminder",
                    reminder.firstReminder.toString()
                )

                put(
                    "deadline",
                    reminder.deadline?.toString()
                        ?: JSONObject.NULL
                )

                put(
                    "automaticReminders",
                    reminder.automaticReminders
                )
            }

            jsonArray.put(json)
        }

        preferences.edit()
            .putString("reminders", jsonArray.toString())
            .apply()
    }

    fun loadReminders(): List<Reminder> {

        val savedData = preferences.getString(
            "reminders",
            null
        ) ?: return emptyList()

        val jsonArray = JSONArray(savedData)

        return List(jsonArray.length()) { index ->

            val json = jsonArray.getJSONObject(index)

            Reminder(
                id = json.getString("id"),
                title = json.getString("title"),

                category = Category.valueOf(
                    json.getString("category")
                ),

                description = if (
                    json.isNull("description")
                ) {
                    null
                } else {
                    json.getString("description")
                },

                firstReminder = LocalDateTime.parse(
                    json.getString("firstReminder")
                ),

                deadline = if (
                    json.isNull("deadline")
                ) {
                    null
                } else {
                    LocalDateTime.parse(
                        json.getString("deadline")
                    )
                },

                automaticReminders = json.getBoolean(
                    "automaticReminders"
                )
            )
        }
    }
}