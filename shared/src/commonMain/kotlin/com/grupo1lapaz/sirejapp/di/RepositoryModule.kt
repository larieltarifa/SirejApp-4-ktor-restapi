package com.grupo1lapaz.sirejapp.di

import com.grupo1lapaz.sirejapp.data.repository.OpenMeteoWeatherRepository
import com.grupo1lapaz.sirejapp.data.repository.SqlDelightCaseRepository
import com.grupo1lapaz.sirejapp.domain.repository.CaseRepository
import com.grupo1lapaz.sirejapp.domain.repository.WeatherRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::SqlDelightCaseRepository) bind CaseRepository::class
    singleOf(::OpenMeteoWeatherRepository) bind WeatherRepository::class
}
