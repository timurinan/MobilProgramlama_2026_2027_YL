package com.example.kisileruygulamasi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform