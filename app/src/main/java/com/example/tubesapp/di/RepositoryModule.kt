package com.example.tubesapp.di

import com.example.tubesapp.repository.TopAnimeRepository
import com.example.tubesapp.repository.TopMangaRepository
import org.koin.dsl.module

val repositoryModule = module{
    single{ TopMangaRepository(get()) }
    single { TopAnimeRepository(get()) }
}