package com.example.tubesapp.repository

import com.example.tubesapp.entity.TopAnime
// Hati-hati di sini: pastikan mengarah ke toDomain milik Anime
import com.example.tubesapp.mapper.toDomain
import com.example.tubesapp.service.TopAnimeService

class TopAnimeRepository (private val topAnimeService: TopAnimeService) {
    suspend fun getTopAnime() : List<TopAnime> {
        val response = topAnimeService.getTopAnime()
        if (!response.isSuccessful) {
            throw Exception("Failed to fetch data")
        }
        // Mapping List DTO ke List Domain
        return response.body()?.data?.map { animeDto ->
            animeDto.toDomain()
        } ?: emptyList()
    }

    suspend fun getAnimeById(id: Int): TopAnime {
        val response = topAnimeService.getAnimeById(id)
        if (response.isSuccessful) {
            // Jika di sini masih merah, cek apakah toDomain() mengembalikan TopAnime
            return response.body()?.data?.toDomain()
                ?: throw Exception("Data Anime Kosong")
        } else {
            throw Exception("Gagal ambil data: ${response.message()}")
        }
    }
}