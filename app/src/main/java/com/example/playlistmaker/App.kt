package com.example.playlistmaker

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                module {
                    single { NetworkClient() }
                    single<TracksRepository> { TracksRepositoryImpl(get()) }
                    viewModel { SearchViewModel(get()) }
                }
            )
        }
    }
}