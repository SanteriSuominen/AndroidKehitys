package com.example.deadline.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.deadline.ui.theme.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            ReminderListScreen(
                onCreateReminder = {
                    navController.navigate("create")
                },
                onOpenReminder = {
                    navController.navigate("details")
                }
            )
        }

        composable("create") {
            CreateReminderScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("details") {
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