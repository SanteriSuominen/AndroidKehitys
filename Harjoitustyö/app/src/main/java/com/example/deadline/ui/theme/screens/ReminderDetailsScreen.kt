package com.example.deadline.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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

            OutlinedButton(
                onClick = onEdit,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Muokkaa")
            }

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