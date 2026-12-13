package com.grupo1lapaz.sirejapp.data.local

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.grupo1lapaz.sirejapp.database.SirejDatabase

actual class DriverFactory {
    actual fun createDriver(): SqlDriver =
        NativeSqliteDriver(SirejDatabase.Schema, DATABASE_NAME)
}
