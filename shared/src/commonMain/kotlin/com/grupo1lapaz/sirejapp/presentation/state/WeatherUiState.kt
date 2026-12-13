package com.grupo1lapaz.sirejapp.presentation.state

import com.grupo1lapaz.sirejapp.domain.model.CurrentWeather

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val locationName: String, val weather: CurrentWeather) : WeatherUiState
    data class Error(val errorMessage: String) : WeatherUiState
}
