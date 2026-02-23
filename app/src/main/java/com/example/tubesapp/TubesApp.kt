package com.example.tubesapp

import android.app.Application
import com.example.tubesapp.di.FirebaseModule
import com.example.tubesapp.di.databaseModule
import com.example.tubesapp.di.networkModule
import com.example.tubesapp.di.repositoryModule
import com.example.tubesapp.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class TubesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@TubesApp)
            modules(
                listOf(
                    FirebaseModule,
                    repositoryModule,
                    networkModule,
                    viewModelModule,
                    databaseModule
                )
            )
        }
    }
}