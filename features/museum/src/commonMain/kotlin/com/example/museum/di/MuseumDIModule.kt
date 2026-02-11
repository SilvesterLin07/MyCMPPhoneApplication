package com.example.museum.di

import com.example.museum.data.local.InMemoryMuseumStorage
import com.example.museum.data.local.MuseumStorage
import com.example.museum.data.net.KtorMuseumApi
import com.example.museum.data.net.MuseumApi
import com.example.museum.data.repository.MuseumRepository
import com.example.museum.viewmodel.MuseumDetailViewModel
import com.example.museum.viewmodel.MuseumListViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.createdAtStart
import org.koin.core.module.dsl.withOptions
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.create
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel

val museumDataModule = module {
    single { create(::buildClient) }
    single<KtorMuseumApi>() bind MuseumApi::class
    single<InMemoryMuseumStorage>() bind MuseumStorage::class
    single<MuseumRepository>() withOptions { createdAtStart() }
}

val museumViewModelModule = module {
    viewModel<MuseumListViewModel>()
    viewModel<MuseumDetailViewModel>()
}

private fun buildClient(): HttpClient {
    val json = Json { ignoreUnknownKeys = true }
    return HttpClient {
        install(ContentNegotiation) {
            json(json, contentType = ContentType.Any)
        }
    }
}
