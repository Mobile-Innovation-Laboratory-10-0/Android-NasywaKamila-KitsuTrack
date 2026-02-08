package com.example.tubesapp.di

import com.example.tubesapp.service.AppConfig
import org.koin.dsl.module

val networkModule = module{
    single { AppConfig.getTopMangaService() }
    single { AppConfig.getTopAnimeService() }
}