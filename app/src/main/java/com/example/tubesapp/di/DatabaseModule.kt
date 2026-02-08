package com.example.tubesapp.di

import androidx.room.Room
import com.example.tubesapp.local.AppDatabase
import com.example.tubesapp.repository.ReadListRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module{
    single{
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "app_database"
        ).fallbackToDestructiveMigration()
            .build()
    }

    single{
        get<AppDatabase>().readListDao()
    }
    single{
        ReadListRepository(dao = get())
    }

}