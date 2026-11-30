package com.example.kisileruygulamasi.di

import com.example.kisileruygulamasi.data.datasource.KisilerDataSource
import com.example.kisileruygulamasi.data.repo.KisilerRepository
import com.example.kisileruygulamasi.ui.viewmodel.AnasayfaViewModel
import com.example.kisileruygulamasi.ui.viewmodel.KisiDetayViewModel
import com.example.kisileruygulamasi.ui.viewmodel.KisiKayitViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule= module {

    single { KisilerDataSource() }
    single { KisilerRepository(get()) }

    viewModel { AnasayfaViewModel(get()) }
    viewModel { KisiDetayViewModel(get()) }
    viewModel { KisiKayitViewModel(get()) }

}

fun initializeKoin(config:KoinAppDeclaration?=null)=
    startKoin {
        config?.invoke(this)
        modules (appModule)
    }