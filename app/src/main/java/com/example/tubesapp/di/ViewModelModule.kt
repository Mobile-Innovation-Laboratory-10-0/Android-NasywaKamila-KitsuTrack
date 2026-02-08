package com.example.tubesapp.di

import com.example.tubesapp.view.HomepageViewModel
import com.example.tubesapp.view.MangaDetails
import com.example.tubesapp.view.MangaDetailsViewModel
import com.example.tubesapp.view.MyListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module{
    viewModel{
        HomepageViewModel(
            mangaRepository = get(), // ini untuk repo top manga
            readListRepository = get(), // ini untuk repo read list
            animeRepository = get(),

        )
    }
    viewModel {
        MangaDetailsViewModel( // Panggil Class ViewModel-nya, bukan fungsi UI-nya
            mangaRepository = get(),
            readListRepository = get() // Tambahkan ini karena ViewModel kamu butuh 2 repo
        )
    }
    viewModel{
        MyListViewModel(
            readListRepository = get()
        )
    }
}