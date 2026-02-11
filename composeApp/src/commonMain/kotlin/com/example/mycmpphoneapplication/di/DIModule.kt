package com.example.mycmpphoneapplication.di

import com.example.museum.di.museumDataModule
import com.example.museum.di.museumViewModelModule
import com.example.mycmpphoneapplication.native.NativeComponent
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.includes
import org.koin.dsl.module
import org.koin.mp.KoinPlatform
import org.koin.plugin.module.dsl.single

interface PlatformComponent {
    fun getInfo(): String
}

expect fun platformModule() : Module

val nativeComponentModule = module {
    single<NativeComponent>()
}

val appModule = module {
    includes(museumDataModule, museumViewModelModule, nativeComponentModule, platformModule())
}

fun initKoin(configuration: KoinAppDeclaration? = null) {
    startKoin {
        includes(configuration)
        modules(appModule)
        printLogger(Level.DEBUG)
    }

    val nativeComponent = KoinPlatform.getKoin().get<NativeComponent>().getInfo()
    println("-- Expect/Actual Definition -- Running on: $nativeComponent")

    val platformInfo = KoinPlatform.getKoin().get<PlatformComponent>().getInfo()
    println("-- Expect/Actual Module's + Interface Definition -- Running on: $platformInfo")
}
