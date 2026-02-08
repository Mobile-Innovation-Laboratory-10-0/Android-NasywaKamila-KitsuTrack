package com.example.tubesapp.service

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object AppConfig {
    // 1. Client ini sudah punya durasi 30 detik
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    // 2. Buat satu instance Retrofit saja supaya efisien
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.jikan.moe/v4/")
        .client(client) // Kunci agar tidak 504
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun getTopMangaService(): TopMangaService {
        return retrofit.create(TopMangaService::class.java)
    }

    fun getTopAnimeService(): TopAnimeService {
        return retrofit.create(TopAnimeService::class.java)
    }
}