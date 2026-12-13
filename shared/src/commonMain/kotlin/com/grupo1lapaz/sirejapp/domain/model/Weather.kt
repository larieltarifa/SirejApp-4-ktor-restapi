package com.grupo1lapaz.sirejapp.domain.model

import kotlinx.datetime.LocalDateTime

/** A Bolivian department whose weather is represented by its capital's coordinates. */
data class WeatherLocation(
    val name: String,
    val latitude: Double,
    val longitude: Double,
) {
    companion object {
        val LaPaz = WeatherLocation(name = "La Paz", latitude = -16.4897, longitude = -68.1193)
        val Cochabamba = WeatherLocation(name = "Cochabamba", latitude = -17.3895, longitude = -66.1568)
        val SantaCruz = WeatherLocation(name = "Santa Cruz", latitude = -17.7833, longitude = -63.1821)
        val Oruro = WeatherLocation(name = "Oruro", latitude = -17.9647, longitude = -67.1060)
        val Potosi = WeatherLocation(name = "Potosí", latitude = -19.5836, longitude = -65.7531)
        val Chuquisaca = WeatherLocation(name = "Chuquisaca", latitude = -19.0196, longitude = -65.2619)
        val Tarija = WeatherLocation(name = "Tarija", latitude = -21.5355, longitude = -64.7296)
        val Beni = WeatherLocation(name = "Beni", latitude = -14.8333, longitude = -64.9000)
        val Pando = WeatherLocation(name = "Pando", latitude = -11.0267, longitude = -68.7692)

        /** Department capitals used as representative weather coordinates. */
        val departments: List<WeatherLocation> = listOf(
            Chuquisaca,
            LaPaz,
            Cochabamba,
            Oruro,
            Potosi,
            Tarija,
            SantaCruz,
            Beni,
            Pando,
        )
    }
}

/** Current weather at a [WeatherLocation]. */
data class CurrentWeather(
    /** Temperature in °C. */
    val temperature: Double,
    /** Wind speed in km/h. */
    val windSpeed: Double,
    val condition: WeatherCondition,
    /** Local time of the observation (the API is called with timezone=auto). */
    val observedAt: LocalDateTime,
)

/** Groups the WMO weather codes returned by Open-Meteo into readable conditions. */
enum class WeatherCondition(val description: String, val emoji: String) {
    CLEAR("Despejado", "☀️"),
    MAINLY_CLEAR("Mayormente despejado", "🌤️"),
    PARTLY_CLOUDY("Parcialmente nublado", "⛅"),
    OVERCAST("Nublado", "☁️"),
    FOG("Niebla", "🌫️"),
    DRIZZLE("Llovizna", "🌦️"),
    RAIN("Lluvia", "🌧️"),
    SNOW("Nieve", "❄️"),
    SHOWERS("Chubascos", "🌦️"),
    THUNDERSTORM("Tormenta", "⛈️"),
    UNKNOWN("Condición desconocida", "🌡️");

    companion object {
        /** See the "WMO Weather interpretation codes" table in the Open-Meteo docs. */
        fun fromWmoCode(code: Int): WeatherCondition = when (code) {
            0 -> CLEAR
            1 -> MAINLY_CLEAR
            2 -> PARTLY_CLOUDY
            3 -> OVERCAST
            45, 48 -> FOG
            51, 53, 55, 56, 57 -> DRIZZLE
            61, 63, 65, 66, 67 -> RAIN
            71, 73, 75, 77, 85, 86 -> SNOW
            80, 81, 82 -> SHOWERS
            95, 96, 99 -> THUNDERSTORM
            else -> UNKNOWN
        }
    }
}
