package com.example.deadline.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.deadline.model.Category
import com.example.deadline.model.Reminder
import com.example.deadline.ui.theme.*
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderListScreen(
    reminders: List<Reminder>,
    onCreateReminder: () -> Unit,
    onOpenReminder: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    val filteredReminders = reminders.filter {
        selectedCategory == null || it.category == selectedCategory
    }

    Scaffold(
        containerColor = BackgroundBlack,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = { DeadlineTopBar("Deadline") },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCreateReminder,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(12.dp)
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    CategoryChip("Kaikki", OutlineOrange, selectedCategory == null) {
                        selectedCategory = null
                    }
                }
                items(Category.entries) { category ->
                    CategoryChip(category.label, getCategoryColor(category), selectedCategory == category) {
                        selectedCategory = category
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            if (filteredReminders.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Ei muistutuksia", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(filteredReminders, key = { it.id }) { reminder ->
                        ReminderCard(reminder) { onOpenReminder(reminder.id) }
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryChip(label: String, color: Color, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, color = color) },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = BackgroundBlack,
            selectedContainerColor = color.copy(alpha = 0.15f)
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = color,
            selectedBorderColor = color,
            borderWidth = 1.dp,
            selectedBorderWidth = 2.dp
        )
    )
}

@Composable
fun ReminderCard(
    reminder: Reminder,
    onClick: () -> Unit
) {
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")

    OutlinedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(
            1.5.dp,
            getCategoryColor(reminder.category)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = reminder.category.label,
                color = getCategoryColor(reminder.category)
            )

            Text(
                text = reminder.title,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "Muistutus: ${reminder.firstReminder.format(formatter)}",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            reminder.deadline?.let {
                Text(
                    text = "Deadline: ${it.format(formatter)}"
                )
            }
        }
    }
}
