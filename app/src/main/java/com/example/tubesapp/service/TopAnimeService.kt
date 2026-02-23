package com.example.tubesapp.service

import com.example.tubesapp.dto.AnimeDetailsResponse
import com.example.tubesapp.dto.MangaDetailResponse
import com.example.tubesapp.dto.TopAnimeResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface TopAnimeService {
    @GET("top/anime")
    suspend fun getTopAnime() : Response<TopAnimeResponse>
    @GET("anime/{id}")
    suspend fun getAnimeById(@Path("id") id: Int): Response<AnimeDetailsResponse>

}