
package com.example.weatherproject.ui.forecast

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.weatherproject.model.ForecastUiModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastScreen(
    city: String,
    onBackClick: () -> Unit,
    forecastViewModel: ForecastViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        forecastViewModel.loadForecast()
    }

    val forecast = forecastViewModel.forecast
    val isLoading = forecastViewModel.isLoading
    val errorMessage = forecastViewModel.errorMessage

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Weather Forecast")
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Text("←")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(
                text = city,
                style =
                    MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp)
            )

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                errorMessage != null -> {
                    Text(errorMessage)
                }

                forecast.isNotEmpty() -> {
                    ForecastList(
                        forecast = forecast,
                        modifier = Modifier.weight(1f)
                    )
                }

                else -> {
                    Text("Forecast not loaded")
                }
            }
        }
    }
}

@Composable
fun ForecastList(
    forecast: List<ForecastUiModel>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement =
            Arrangement.spacedBy(10.dp)
    ) {
        items(
            items = forecast,
            key = { item ->
                item.date
            }
        ) { item ->
            ForecastCard(item = item)
        }
    }
}

@Composable
fun ForecastCard(
    item: ForecastUiModel
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment =
                Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(
                    id = item.iconResource
                ),
                contentDescription = item.description,
                modifier = Modifier.size(56.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = item.date,
                    style =
                        MaterialTheme.typography.titleMedium
                )

                Text(
                    text = item.description
                )
            }

            Text(
                text =
                    "${item.minimumTemperature.toInt()}° / " +
                            "${item.maximumTemperature.toInt()}°",
                style =
                    MaterialTheme.typography.titleMedium
            )
        }
    }
}
