
package com.example.weatherproject.ui.current

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.weatherproject.model.CurrentWeatherUiModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentWeatherScreen(
    onForecastClick: () -> Unit,
    weatherViewModel: CurrentWeatherViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        weatherViewModel.loadWeather()
    }

    val weather = weatherViewModel.weather
    val isLoading = weatherViewModel.isLoading
    val errorMessage = weatherViewModel.errorMessage

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Current Weather")
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                errorMessage != null -> {
                    Text(errorMessage)

                    Button(
                        onClick = {
                            weatherViewModel.loadWeather()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Refresh weather")
                    }
                }

                weather != null -> {
                    Text(
                        text = weather.city,
                        style =
                            MaterialTheme.typography.headlineMedium
                    )

                    CurrentWeatherCard(
                        weather = weather
                    )

                    Button(
                        onClick = {
                            weatherViewModel.loadWeather()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Refresh weather")
                    }

                    Button(
                        onClick = onForecastClick,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("View forecast")
                    }
                }

                else -> {
                    Text("Weather not loaded")
                }
            }
        }
    }
}

@Composable
fun CurrentWeatherCard(
    weather: CurrentWeatherUiModel
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(
                    id = weather.iconResource
                ),
                contentDescription = weather.description,
                modifier = Modifier.size(100.dp)
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "${weather.temperature} °C",
                style =
                    MaterialTheme.typography.displayMedium
            )

            Text(
                text = weather.description,
                style =
                    MaterialTheme.typography.titleMedium
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceEvenly
            ) {
                WeatherValue(
                    label = "Feels like",
                    value = "${weather.feelsLike} °C"
                )

                WeatherValue(
                    label = "Humidity",
                    value = "${weather.humidity} %"
                )

                WeatherValue(
                    label = "Wind",
                    value = "${weather.windSpeed} m/s"
                )
            }
        }
    }
}

@Composable
fun WeatherValue(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style =
                MaterialTheme.typography.titleMedium
        )

        Text(
            text = label,
            style =
                MaterialTheme.typography.bodySmall
        )
    }
}
