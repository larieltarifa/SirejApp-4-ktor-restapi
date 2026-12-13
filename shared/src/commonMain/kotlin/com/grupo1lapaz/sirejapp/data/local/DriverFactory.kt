package com.grupo1lapaz.sirejapp.data.local

import app.cash.sqldelight.db.SqlDriver
import com.grupo1lapaz.sirejapp.database.SirejDatabase

/**
 * Creates the platform-specific SQLite driver.
 * Android needs a Context; iOS needs no parameters.
 */
expect class DriverFactory {
    fun createDriver(): SqlDriver
}

internal const val DATABASE_NAME = "sirej.db"

fun createDatabase(driverFactory: DriverFactory): SirejDatabase =
    SirejDatabase(driverFactory.createDriver())
