package com.grupo1lapaz.sirejapp

import android.app.Application
import com.grupo1lapaz.sirejapp.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class SirejApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@SirejApplication)
        }
    }
}
