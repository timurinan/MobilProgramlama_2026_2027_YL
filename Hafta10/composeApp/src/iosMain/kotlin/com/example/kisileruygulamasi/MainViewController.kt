package com.example.kisileruygulamasi

import androidx.compose.ui.window.ComposeUIViewController
import com.example.kisileruygulamasi.di.initializeKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initializeKoin()
    }
) {
    App()
}