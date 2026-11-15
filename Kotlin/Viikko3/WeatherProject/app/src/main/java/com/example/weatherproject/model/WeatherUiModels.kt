package com.example.weatherproject.model

import com.example.weatherproject.R


data class CurrentWeatherUiModel(
    val city: String,
    val temperature: Double,
    val feelsLike: Double,
    val description: String,
    val humidity: Int,
    val windSpeed: Double,
    val iconResource: Int
)

data class ForecastUiModel(
    val date: String,
    val minimumTemperature: Double,
    val maximumTemperature: Double,
    val description: String,
    val iconResource: Int
)


fun CurrentWeatherDto.toUiModel(): CurrentWeatherUiModel {
    val icon = when (weather.firstOrNull()?.main) {
        "Clear" -> R.drawable.weather_clear
        "Clouds" -> R.drawable.weather_cloudy
        "Rain", "Drizzle", "Thunderstorm" ->
            R.drawable.weather_rain
        "Snow" -> R.drawable.weather_snow
        else -> R.drawable.weather_unknown
    }

    return CurrentWeatherUiModel(
        city = name,
        temperature = main.temp,
        feelsLike = main.feelsLike,
        description = weather.firstOrNull()?.description
            ?: "Unknown",
        humidity = main.humidity,
        windSpeed = wind.speed,
        iconResource = icon
    )
}


fun ForecastResponseDto.toUiModels(): List<ForecastUiModel> {

    return list
        .groupBy { it.dateText.substring(0, 10) }
        .entries
        .take(5)
        .map { (date, items) ->

            val item = items.minByOrNull {
                kotlin.math.abs(
                    it.dateText.substring(11, 13).toInt() - 12
                )
            } ?: items.first()

            val weatherType = item.weather.firstOrNull()?.main

            val icon = when (weatherType) {
                "Clear" -> R.drawable.weather_clear
                "Clouds" -> R.drawable.weather_cloudy
                "Rain", "Drizzle", "Thunderstorm" ->
                    R.drawable.weather_rain
                "Snow" -> R.drawable.weather_snow
                else -> R.drawable.weather_unknown
            }

            ForecastUiModel(
                date = date,
                minimumTemperature = items.minOf {
                    it.main.tempMin
                },
                maximumTemperature = items.maxOf {
                    it.main.tempMax
                },
                description = item.weather.firstOrNull()
                    ?.description ?: "Unknown",
                iconResource = icon
            )
        }
}


