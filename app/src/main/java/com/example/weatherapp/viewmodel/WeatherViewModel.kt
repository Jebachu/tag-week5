package com.example.weatherapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class WeatherUiState(
    val city: String = "",
    val weatherResponse: WeatherResponse? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class WeatherViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun onCityChanged(newCity: String) {
        _uiState.value = _uiState.value.copy(city = newCity)
    }

    fun fetchWeather() {
        val city = _uiState.value.city
        if (city.isBlank()) return  // ei tehdä pyyntöä tyhjällä tekstillä

        _uiState.value = _uiState.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                val response: WeatherResponse = RetrofitInstance.api.getWeather(city)
                _uiState.value = _uiState.value.copy(
                    weatherResponse = response,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Virhe haettaessa säätä: ${e.message}"
                )
            }
        }
    }
}
