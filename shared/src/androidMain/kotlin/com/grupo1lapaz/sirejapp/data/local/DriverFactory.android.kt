package com.grupo1lapaz.sirejapp.data.local

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.grupo1lapaz.sirejapp.database.SirejDatabase

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(SirejDatabase.Schema, context, DATABASE_NAME)
}
