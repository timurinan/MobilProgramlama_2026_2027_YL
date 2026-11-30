package com.example.kisileruygulamasi.di

import com.example.kisileruygulamasi.database.getVeritabani
import com.example.kisileruygulamasi.room.Veritabani
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule()= module {
    single <Veritabani>{ getVeritabani(get()) }
}