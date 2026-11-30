package com.example.kisileruygulamasi

import android.app.Application
import com.example.kisileruygulamasi.di.initializeKoin
import org.koin.android.ext.koin.androidContext

class KisilerApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        initializeKoin{
            androidContext(this@KisilerApplication)
        }
    }

}