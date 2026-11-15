
package com.example.weatherproject.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Nykyisen sään API-vastaus
@Serializable
data class CurrentWeatherDto(
    val name: String,
    val main: WeatherMainDto,
    val weather: List<WeatherDescriptionDto>,
    val wind: WeatherWindDto
)

// Lämpötila ja ilmankosteus
@Serializable
data class WeatherMainDto(
    val temp: Double,
    @SerialName("feels_like")
    val feelsLike: Double = 0.0,
    val humidity: Int = 0,
    @SerialName("temp_min")
    val tempMin: Double = 0.0,
    @SerialName("temp_max")
    val tempMax: Double = 0.0
)

// Sääkuvaus
@Serializable
data class WeatherDescriptionDto(
    val main: String,
    val description: String,
    val icon: String
)

// Tuulitiedot
@Serializable
data class WeatherWindDto(
    val speed: Double
)

// Viiden päivän ennusteen API-vastaus
@Serializable
data class ForecastResponseDto(
    val list: List<ForecastItemDto>
)

// Yksittäinen ennustetieto
@Serializable
data class ForecastItemDto(
    val dt: Long,
    @SerialName("dt_txt")
    val dateText: String,
    val main: WeatherMainDto,
    val weather: List<WeatherDescriptionDto>
)
