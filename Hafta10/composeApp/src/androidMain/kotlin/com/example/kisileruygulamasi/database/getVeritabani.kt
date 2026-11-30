package com.example.kisileruygulamasi.database

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.kisileruygulamasi.room.Veritabani

fun getVeritabani(context: Context): Veritabani {
    val dbFile = context.getDatabasePath("rehber.db")
    return Room.databaseBuilder<Veritabani>(
        context = context.applicationContext,
        name = dbFile.absolutePath
    ).setDriver(BundledSQLiteDriver()).build()
}