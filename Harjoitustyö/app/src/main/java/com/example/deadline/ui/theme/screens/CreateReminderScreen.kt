package com.example.deadline.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.deadline.model.Category
import com.example.deadline.model.Reminder
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateReminderScreen(
    onBack: () -> Unit,
    onSave: (Reminder) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    var category by remember {
        mutableStateOf(Category.OTHER)
    }

    var categoryExpanded by remember {
        mutableStateOf(false)
    }

    var firstReminder by remember {
        mutableStateOf(
            LocalDateTime.now()
                .plusHours(1)
                .withSecond(0)
                .withNano(0)
        )
    }

    var hasDeadline by remember {
        mutableStateOf(false)
    }

    var deadline by remember {
        mutableStateOf(
            LocalDateTime.now()
                .plusDays(1)
                .withSecond(0)
                .withNano(0)
        )
    }

    var automaticReminders by remember {
        mutableStateOf(false)
    }

    val validReminder =
        firstReminder.isAfter(LocalDateTime.now())

    val validDeadline =
        !hasDeadline || deadline.isAfter(firstReminder)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Uusi muistutus") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("←")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Nimi") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = {
                    categoryExpanded = !categoryExpanded
                }
            ) {
                OutlinedTextField(
                    value = category.label,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Kategoria") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults
                            .TrailingIcon(categoryExpanded)
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType
                                .PrimaryNotEditable
                        )
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = {
                        categoryExpanded = false
                    }
                ) {
                    Category.entries.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item.label) },
                            onClick = {
                                category = item
                                categoryExpanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = {
                    Text("Kuvaus (valinnainen)")
                },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )

            DateTimeSelector(
                label = "Ensimmäinen muistutus",
                value = firstReminder,
                onValueChange = {
                    firstReminder = it
                }
            )

            if (!validReminder) {
                Text(
                    text = "Muistutuksen tulee olla tulevaisuudessa.",
                    color = MaterialTheme.colorScheme.error
                )
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Aseta deadline")

                Switch(
                    checked = hasDeadline,
                    onCheckedChange = {
                        hasDeadline = it

                        if (!it) {
                            automaticReminders = false
                        }
                    }
                )
            }

            if (hasDeadline) {

                DateTimeSelector(
                    label = "Deadline",
                    value = deadline,
                    onValueChange = {
                        deadline = it
                    }
                )

                if (!validDeadline) {
                    Text(
                        text = "Deadlinen tulee olla ensimmäisen muistutuksen jälkeen.",
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Automaattiset muistutukset",
                        modifier = Modifier.weight(1f)
                    )

                    Switch(
                        checked = automaticReminders,
                        onCheckedChange = {
                            automaticReminders = it
                        }
                    )
                }
            }

            Button(
                onClick = {
                    val reminder = Reminder(
                        title = title.trim(),
                        category = category,
                        description = description.trim()
                            .ifBlank { null },
                        firstReminder = firstReminder,
                        deadline = if (hasDeadline) {
                            deadline
                        } else {
                            null
                        },
                        automaticReminders =
                            hasDeadline && automaticReminders
                    )

                    onSave(reminder)
                },
                enabled = title.isNotBlank() &&
                        validReminder &&
                        validDeadline,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tallenna")
            }
        }
    }
}

@Composable
fun DateTimeSelector(
    label: String,
    value: LocalDateTime,
    onValueChange: (LocalDateTime) -> Unit
) {
    val context = LocalContext.current

    val formatter = DateTimeFormatter.ofPattern(
        "dd.MM.yyyy HH:mm"
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(label)

        OutlinedButton(
            onClick = {

                DatePickerDialog(
                    context,
                    { _, year, month, day ->

                        TimePickerDialog(
                            context,
                            { _, hour, minute ->

                                onValueChange(
                                    LocalDateTime.of(
                                        year,
                                        month + 1,
                                        day,
                                        hour,
                                        minute
                                    )
                                )
                            },
                            value.hour,
                            value.minute,
                            true
                        ).show()
                    },
                    value.year,
                    value.monthValue - 1,
                    value.dayOfMonth
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(value.format(formatter))
        }
    }
}