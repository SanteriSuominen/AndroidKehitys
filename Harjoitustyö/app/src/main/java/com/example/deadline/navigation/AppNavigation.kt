package com.example.deadline.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.deadline.ui.screens.*
import com.example.deadline.ui.theme.screens.CreateReminderScreen
import com.example.deadline.viewmodel.ReminderViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val reminderViewModel: ReminderViewModel = viewModel()

    val reminders by
    reminderViewModel.reminders.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        composable("list") {
            ReminderListScreen(
                reminders = reminders,
                onCreateReminder = {
                    navController.navigate("create")
                },
                onOpenReminder = { id ->
                    navController.navigate("details/$id")
                }
            )
        }

        composable("create") {
            CreateReminderScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSave = { reminder ->
                    reminderViewModel.addReminder(reminder)
                    navController.popBackStack()
                }
            )
        }

        composable("details/{id}") { backStackEntry ->

            val id = backStackEntry.arguments
                ?.getString("id")

            val reminder = reminders.find {
                it.id == id
            }

            if (reminder != null) {
                ReminderDetailsScreen(
                    reminder = reminder,
                    onBack = {
                        navController.popBackStack()
                    },
                    onEdit = {
                        navController.navigate(
                            "edit/${reminder.id}"
                        )
                    },
                    onComplete = {
                        reminderViewModel.removeReminder(
                            reminder.id
                        )
                    }
                )
            } else {
                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
        }

        composable("edit/{id}") { backStackEntry ->

            val id = backStackEntry.arguments
                ?.getString("id")

            val reminder = reminders.find {
                it.id == id
            }

            if (reminder != null) {
                CreateReminderScreen(
                    existingReminder = reminder,
                    onBack = {
                        navController.popBackStack()
                    },
                    onSave = { updatedReminder ->
                        reminderViewModel.updateReminder(
                            updatedReminder
                        )

                        navController.popBackStack()
                    }
                )
            } else {
                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
        }
    }
}