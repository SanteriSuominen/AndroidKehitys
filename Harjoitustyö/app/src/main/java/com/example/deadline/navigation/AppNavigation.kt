package com.example.deadline.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.deadline.ui.screens.CreateReminderScreen
import com.example.deadline.ui.screens.ReminderListScreen
import com.example.deadline.ui.theme.screens.*
import com.example.deadline.viewmodel.ReminderViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val reminderViewModel: ReminderViewModel = viewModel()

    val reminders by reminderViewModel.reminders.collectAsState()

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

        composable("details/{id}") {
            ReminderDetailsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onEdit = {
                    navController.navigate("create")
                }
            )
        }
    }
}