package com.example.tubesapp.service

import com.example.tubesapp.dto.MangaDetailResponse
import com.example.tubesapp.dto.TopAnimeResponse
import com.example.tubesapp.dto.TopMangaResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface TopMangaService {
    @GET("top/manga")
    suspend fun getTopManga() : Response<TopMangaResponse>
    @GET("manga/{id}")
    suspend fun getMangaById(@Path("id") id: Int): Response<MangaDetailResponse>

}