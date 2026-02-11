package com.example.mycmpphoneapplication

import android.app.Application
import com.example.mycmpphoneapplication.di.initKoin
import org.koin.android.ext.koin.androidContext

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        initKoin {  androidContext(this@MyApplication) }
    }
}