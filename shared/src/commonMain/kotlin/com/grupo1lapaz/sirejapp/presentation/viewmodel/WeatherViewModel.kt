package com.grupo1lapaz.sirejapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.grupo1lapaz.sirejapp.domain.model.WeatherLocation
import com.grupo1lapaz.sirejapp.domain.repository.WeatherRepository
import com.grupo1lapaz.sirejapp.presentation.state.WeatherUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Loads the current weather for the banner of the case list.
 * It is separate from [CaseListViewModel] so a network failure never affects the case list.
 */
class WeatherViewModel(
    private val repository: WeatherRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    val availableLocations: List<WeatherLocation> = WeatherLocation.departments

    var selectedLocation by mutableStateOf(WeatherLocation.LaPaz)
        private set

    private var loadJob: Job? = null

    init {
        loadWeather()
    }

    fun onLocationSelected(location: WeatherLocation) {
        if (location == selectedLocation) return
        selectedLocation = location
        loadWeather()
    }

    /** Fetches the weather again; also used by the "Reintentar" button of the banner. */
    fun loadWeather() {
        loadJob?.cancel()
        _uiState.value = WeatherUiState.Loading
        val location = selectedLocation
        loadJob = viewModelScope.launch {
            _uiState.value = try {
                WeatherUiState.Success(
                    locationName = location.name,
                    weather = repository.getCurrentWeather(location),
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Network/parsing messages are technical; the banner shows a friendly one.
                WeatherUiState.Error("No se pudo obtener el clima de ${location.name}")
            }
        }
    }
}
