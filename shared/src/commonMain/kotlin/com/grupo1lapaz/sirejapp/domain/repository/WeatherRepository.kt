package com.grupo1lapaz.sirejapp.domain.repository

import com.grupo1lapaz.sirejapp.domain.model.CurrentWeather
import com.grupo1lapaz.sirejapp.domain.model.WeatherLocation

interface WeatherRepository {
    /** Fetches the current weather at [location]. Throws if the request or the parsing fails. */
    suspend fun getCurrentWeather(location: WeatherLocation): CurrentWeather
}
