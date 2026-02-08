package com.example.tubesapp.repository

import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.mapper.toDomain
import com.example.tubesapp.service.TopAnimeService

class TopAnimeRepository (private val animeService: TopAnimeService) {
    suspend fun getTopAnime() : List<TopAnime> {
        val response = animeService.getTopAnime()
        if (!response.isSuccessful) {
            throw Exception("Failed to fetch data")
        }
        return response.body()?.data?.map { animeDto ->
            animeDto.toDomain()

        } ?: emptyList()
    }
}