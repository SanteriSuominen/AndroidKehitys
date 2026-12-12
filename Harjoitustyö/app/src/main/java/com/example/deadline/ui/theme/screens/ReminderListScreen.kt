package com.example.deadline.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderListScreen(
    onCreateReminder: () -> Unit,
    onOpenReminder: () -> Unit
) {
    var selectedCategory by remember {
        mutableStateOf("Kaikki")
    }

    val categories = listOf(
        "Kaikki", "Koulu", "Työ", "Koti", "Muu"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Deadline") }
            )
        },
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
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                categories.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = category
                        },
                        label = { Text(category) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedCard(
                onClick = onOpenReminder,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Koulu",
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text("Palauta harjoitustyö")
                    Text("17.12.2026")
                }
            }
        }
    }
}