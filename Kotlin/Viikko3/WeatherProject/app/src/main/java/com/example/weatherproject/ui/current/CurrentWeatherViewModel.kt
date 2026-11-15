
package com.example.weatherproject.ui.current

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.weatherproject.BuildConfig
import com.example.weatherproject.model.CurrentWeatherUiModel
import com.example.weatherproject.model.toUiModel
import com.example.weatherproject.network.RetrofitInstance

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class CurrentWeatherViewModel : ViewModel() {

    var weather by mutableStateOf<CurrentWeatherUiModel?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadWeather() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val response =
                    RetrofitInstance.weatherApi.getWeather(
                        latitude = 61.4978,
                        longitude = 23.7610,
                        apiKey = BuildConfig.OPEN_WEATHER_API_KEY
                    )

                weather = response.toUiModel()

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorMessage =
                    e.message ?: "Loading failed"
            } finally {
                isLoading = false
            }
        }
    }
}
