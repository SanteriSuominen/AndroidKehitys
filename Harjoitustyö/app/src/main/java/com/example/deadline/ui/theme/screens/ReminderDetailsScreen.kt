package com.example.deadline.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.deadline.model.Reminder
import com.example.deadline.service.ReminderScheduler
import com.example.deadline.ui.theme.BackgroundBlack
import java.time.format.DateTimeFormatter

@Composable
fun ReminderDetailsScreen(
    reminder: Reminder,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onComplete: () -> Unit
) {
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
    val upcomingReminders = ReminderScheduler.getReminderTimes(reminder)
    var showConfirmDialog by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = BackgroundBlack,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = { DeadlineTopBar("Muistutuksen tiedot", onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(reminder.category.label, color = getCategoryColor(reminder.category))
            Text(reminder.title, style = MaterialTheme.typography.headlineMedium)
            reminder.description?.let { Text(it) }
            HorizontalDivider()
            Text("Ensimmäinen muistutus")
            Text(reminder.firstReminder.format(formatter))
            HorizontalDivider()
            Text("Deadline")
            Text(reminder.deadline?.format(formatter) ?: "Ei deadlinea")
            Text(if (reminder.automaticReminders) "Automaattiset muistutukset käytössä" else "Automaattiset muistutukset pois käytöstä")
            HorizontalDivider()
            Text("Tulevat muistutukset", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            if (upcomingReminders.isEmpty()) {
                Text("Ei tulevia muistutuksia", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                upcomingReminders.forEach { time ->
                    OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(time.format(formatter), modifier = Modifier.padding(12.dp))
                    }
                }
            }
            HorizontalDivider()
            OutlinedButton(onClick = onEdit, modifier = Modifier.fillMaxWidth()) { Text("Muokkaa") }
            Button(onClick = { showConfirmDialog = true }, modifier = Modifier.fillMaxWidth()) { Text("Merkitse käsitellyksi") }
        }
    }
    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDialog = false },
            title = { Text("Merkitse käsitellyksi?") },
            text = { Text("Muistutus poistetaan pysyvästi.") },
            confirmButton = {
                TextButton(onClick = { showConfirmDialog = false; onComplete() }) { Text("Vahvista") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmDialog = false }) { Text("Peruuta") }
            }
        )
    }
}
