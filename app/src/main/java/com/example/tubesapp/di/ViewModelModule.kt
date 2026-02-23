package com.example.tubesapp.di

import com.example.tubesapp.repository.AuthRepository
import com.example.tubesapp.view.AnimeDetailsViewModel
import com.example.tubesapp.view.AuthViewModel
import com.example.tubesapp.view.HomepageViewModel
import com.example.tubesapp.view.MangaDetails
import com.example.tubesapp.view.MangaDetailsViewModel
import com.example.tubesapp.view.MyListViewModel
import com.example.tubesapp.view.SeachScreenViewModel
import com.example.tubesapp.view.SearchScreen
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module{
    viewModel{
        HomepageViewModel(
            mangaRepository = get(), // ini untuk repo top manga
            readListRepository = get(), // ini untuk repo read list
            animeRepository = get(),
            auth = get(),
            firestore = get()

        )
    }
    viewModel {
        MangaDetailsViewModel(
            mangaRepository = get(),
            readListRepository = get(),
            auth = get()
        )
    }
    viewModel {
        AnimeDetailsViewModel(
            animeRepository = get(),
            watchListRepository = get(),
            auth = get()
        )
    }
    viewModel{
        MyListViewModel(
            readListRepository = get(),
            watchListRepository = get(),
            auth = get()
        )
    }
    viewModel{
        SeachScreenViewModel(
            mangaRepository = get(),
            animeRepository = get(),
        )
    }
    viewModel {
        AuthViewModel(
            repository = get(),
            auth = get(),
            firestore = get())
    }


}