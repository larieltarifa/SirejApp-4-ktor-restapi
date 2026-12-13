package com.grupo1lapaz.sirejapp.di

import com.grupo1lapaz.sirejapp.data.local.DriverFactory
import com.grupo1lapaz.sirejapp.data.local.createDatabase
import com.grupo1lapaz.sirejapp.database.SirejDatabase
import org.koin.dsl.module

val databaseModule = module {
    single<SirejDatabase> { createDatabase(get<DriverFactory>()) }
}
