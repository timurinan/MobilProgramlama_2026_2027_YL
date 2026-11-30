package com.example.kisileruygulamasi

import android.app.Application
import com.example.kisileruygulamasi.di.initializeKoin

class KisilerApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        initializeKoin()
    }

}