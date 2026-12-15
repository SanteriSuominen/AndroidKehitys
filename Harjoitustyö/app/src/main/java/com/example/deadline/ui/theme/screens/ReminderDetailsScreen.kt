package com.example.deadline.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.deadline.service.ReminderScheduler
import com.example.deadline.model.Reminder
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderDetailsScreen(
    reminder: Reminder,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onComplete: () -> Unit
) {
    val formatter = DateTimeFormatter.ofPattern(
        "dd.MM.yyyy HH:mm"
    )

    val upcomingReminders =
        ReminderScheduler.getReminderTimes(reminder)

    var showConfirmDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Muistutuksen tiedot") },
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
            Text(
                text = reminder.category.label,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = reminder.title,
                style = MaterialTheme.typography.headlineMedium
            )

            reminder.description?.let {
                Text(it)
            }

            HorizontalDivider()

            Text("Ensimmäinen muistutus")

            Text(
                reminder.firstReminder.format(formatter)
            )

            HorizontalDivider()

            Text("Deadline")

            Text(
                reminder.deadline?.format(formatter)
                    ?: "Ei deadlinea"
            )

            Text(
                if (reminder.automaticReminders) {
                    "Automaattiset muistutukset käytössä"
                } else {
                    "Automaattiset muistutukset pois käytöstä"
                }
            )

            HorizontalDivider()

            // Tulevat muistutukset

            Text(
                text = "Tulevat muistutukset",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            if (upcomingReminders.isEmpty()) {
                Text(
                    text = "Ei tulevia muistutuksia",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                upcomingReminders.forEach { time ->

                    OutlinedCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = time.format(formatter),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            HorizontalDivider()

            // Muokkaaminen

            OutlinedButton(
                onClick = onEdit,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Muokkaa")
            }

            // Poistaminen

            Button(
                onClick = {
                    showConfirmDialog = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Merkitse käsitellyksi")
            }
        }
    }

    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = {
                showConfirmDialog = false
            },
            title = {
                Text("Merkitse käsitellyksi?")
            },
            text = {
                Text("Muistutus poistetaan pysyvästi.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showConfirmDialog = false
                        onComplete()
                    }
                ) {
                    Text("Vahvista")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showConfirmDialog = false
                    }
                ) {
                    Text("Peruuta")
                }
            }
        )
    }
}