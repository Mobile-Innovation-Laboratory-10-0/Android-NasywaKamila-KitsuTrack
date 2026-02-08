package com.example.tubesapp.repository

import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.mapper.toDomain
import com.example.tubesapp.service.TopMangaService

class TopMangaRepository(private val topMangaService : TopMangaService) {
    suspend fun getTopManga() : List<TopManga>{
        val response = topMangaService.getTopManga()
        if(!response.isSuccessful){
            val errorLog = "Error: ${response.code()} - ${response.message()}"
            println(errorLog) // Ini akan muncul di Logcat
            throw Exception(errorLog)
        }
        return response.body()?.data?.map{ topMangaDto ->
            topMangaDto.toDomain()
        }?: emptyList()
    }
    suspend fun getMangaById(id: Int): TopManga {
        val response = topMangaService.getMangaById(id)
        if (response.isSuccessful) {
            return response.body()?.data?.toDomain()
                ?: throw Exception("Data Manga Kosong")
        } else {
            throw Exception("Gagal ambil data: ${response.message()}")
        }
    }
}