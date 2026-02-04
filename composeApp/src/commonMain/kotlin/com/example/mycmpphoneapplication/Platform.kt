package com.example.mycmpphoneapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform