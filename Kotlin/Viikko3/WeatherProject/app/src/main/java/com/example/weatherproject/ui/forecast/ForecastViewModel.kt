
package com.example.weatherproject.ui.forecast

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.weatherproject.BuildConfig
import com.example.weatherproject.model.ForecastUiModel
import com.example.weatherproject.model.toUiModels
import com.example.weatherproject.network.RetrofitInstance

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class ForecastViewModel : ViewModel() {

    var forecast by mutableStateOf<List<ForecastUiModel>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadForecast() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            forecast = emptyList()

            try {
                val response =
                    RetrofitInstance.weatherApi.getForecast(
                        latitude = 61.4978,
                        longitude = 23.7610,
                        apiKey = BuildConfig.OPEN_WEATHER_API_KEY
                    )

                forecast = response.toUiModels()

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
