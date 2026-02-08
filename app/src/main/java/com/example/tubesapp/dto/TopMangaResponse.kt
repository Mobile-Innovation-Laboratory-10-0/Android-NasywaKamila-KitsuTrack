package com.example.tubesapp.dto

import com.google.gson.annotations.SerializedName

data class TopMangaResponse(
    @SerializedName("data") val data :List<TopMangaDto>
)
data class MangaDetailResponse(
    val data: TopMangaDto
)
