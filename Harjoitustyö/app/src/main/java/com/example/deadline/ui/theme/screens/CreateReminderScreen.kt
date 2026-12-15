package com.example.deadline.ui.theme.screens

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
    onSave: (Reminder) -> Unit,
    existingReminder: Reminder? = null
) {
    var title by remember(existingReminder) {
        mutableStateOf(existingReminder?.title ?: "")
    }

    var description by remember(existingReminder) {
        mutableStateOf(existingReminder?.description ?: "")
    }

    var category by remember(existingReminder) {
        mutableStateOf(
            existingReminder?.category ?: Category.OTHER
        )
    }

    var categoryExpanded by remember {
        mutableStateOf(false)
    }

    var firstReminder by remember(existingReminder) {
        mutableStateOf(
            existingReminder?.firstReminder
                ?: LocalDateTime.now()
                    .plusHours(1)
                    .withSecond(0)
                    .withNano(0)
        )
    }

    var hasDeadline by remember(existingReminder) {
        mutableStateOf(existingReminder?.deadline != null)
    }

    var deadline by remember(existingReminder) {
        mutableStateOf(
            existingReminder?.deadline
                ?: LocalDateTime.now()
                    .plusDays(1)
                    .withSecond(0)
                    .withNano(0)
        )
    }

    var automaticReminders by remember(existingReminder) {
        mutableStateOf(
            existingReminder?.automaticReminders ?: false
        )
    }

    val validReminder =
        firstReminder.isAfter(LocalDateTime.now()) ||
                existingReminder?.firstReminder == firstReminder

    val validDeadline =
        !hasDeadline || deadline.isAfter(firstReminder)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (existingReminder == null) {
                            "Uusi muistutus"
                        } else {
                            "Muokkaa muistutusta"
                        }
                    )
                },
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

            // Deadlinen käyttöönotto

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

                // Automaattisten muistutusten käyttöönotto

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

                // Automaattisten muistutusten esikatselu

                if (automaticReminders && validDeadline) {
                    AutomaticRemindersPreview(
                        deadline = deadline,
                        firstReminder = firstReminder
                    )
                }
            }

            HorizontalDivider()

            // Muistutuksen tallentaminen

            Button(
                onClick = {
                    val reminder = Reminder(
                        id = existingReminder?.id
                            ?: java.util.UUID.randomUUID().toString(),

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


// Päivämäärän ja kellonajan valitsin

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


// Automaattisten muistutusten esikatselu

@Composable
fun AutomaticRemindersPreview(
    deadline: LocalDateTime,
    firstReminder: LocalDateTime
) {
    val formatter = DateTimeFormatter.ofPattern(
        "dd.MM.yyyy HH:mm"
    )

    val now = LocalDateTime.now()

    val reminderTimes = listOf(
        "5 päivää ennen" to deadline.minusDays(5),
        "3 päivää ennen" to deadline.minusDays(3),
        "1 päivä ennen" to deadline.minusDays(1),
        "5 tuntia ennen" to deadline.minusHours(5),
        "3 tuntia ennen" to deadline.minusHours(3),
        "1 tunti ennen" to deadline.minusHours(1)
    ).filter {
        it.second.isAfter(now) &&
                it.second != firstReminder
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Ajastettavat muistutukset",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        if (reminderTimes.isEmpty()) {
            Text(
                text = "Ei tulevia automaattisia muistutuksia",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        reminderTimes.forEach { (label, time) ->

            OutlinedCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = label,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = time.format(formatter),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}