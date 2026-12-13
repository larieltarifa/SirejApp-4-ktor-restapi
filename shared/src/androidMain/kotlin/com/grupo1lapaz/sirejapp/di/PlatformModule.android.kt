package com.grupo1lapaz.sirejapp.di

import com.grupo1lapaz.sirejapp.data.local.DriverFactory
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    single { DriverFactory(androidContext()) }
    single<HttpClientEngine> { OkHttp.create() }
}
