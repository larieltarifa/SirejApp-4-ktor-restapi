package com.grupo1lapaz.sirejapp.data.repository

import com.grupo1lapaz.sirejapp.data.remote.OpenMeteoApi
import com.grupo1lapaz.sirejapp.data.remote.dto.CurrentWeatherDto
import com.grupo1lapaz.sirejapp.domain.model.CurrentWeather
import com.grupo1lapaz.sirejapp.domain.model.WeatherCondition
import com.grupo1lapaz.sirejapp.domain.model.WeatherLocation
import com.grupo1lapaz.sirejapp.domain.repository.WeatherRepository
import kotlinx.datetime.LocalDateTime

class OpenMeteoWeatherRepository(
    private val api: OpenMeteoApi,
) : WeatherRepository {

    override suspend fun getCurrentWeather(location: WeatherLocation): CurrentWeather =
        api.getCurrentWeather(location.latitude, location.longitude).current.toDomain()
}

private fun CurrentWeatherDto.toDomain() = CurrentWeather(
    temperature = temperature,
    windSpeed = windSpeed,
    condition = WeatherCondition.fromWmoCode(weatherCode),
    // ISO-8601 parsing; seconds are optional, so "2026-12-11T12:00" is valid.
    observedAt = LocalDateTime.parse(time),
)
