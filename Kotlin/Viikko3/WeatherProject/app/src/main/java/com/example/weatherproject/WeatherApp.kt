
package com.example.weatherproject

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.weatherproject.ui.current.CurrentWeatherScreen
import com.example.weatherproject.ui.forecast.ForecastScreen

@Composable
fun WeatherApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "current"
    ) {

        composable("current") {

            CurrentWeatherScreen(
                onForecastClick = {
                    navController.navigate(
                        "forecast/Tampere"
                    )
                }
            )
        }

        composable(
            route = "forecast/{city}",
            arguments = listOf(
                navArgument("city") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val city = backStackEntry.arguments
                ?.getString("city") ?: "Tampere"

            ForecastScreen(
                city = city,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
