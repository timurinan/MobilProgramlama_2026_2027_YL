package com.example.kisileruygulamasi.database

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.kisileruygulamasi.room.Veritabani
import platform.Foundation.NSHomeDirectory

fun getVeritabani(): Veritabani {
    val dbFile = NSHomeDirectory() + "/rehber.db"
    return Room.databaseBuilder<Veritabani>(
        name = dbFile,
        factory = { Veritabani::class.instantiateImpl() }
    ).setDriver(BundledSQLiteDriver()).build()
}
