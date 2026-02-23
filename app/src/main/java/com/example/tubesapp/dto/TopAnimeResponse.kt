package com.example.tubesapp.dto

import com.google.gson.annotations.SerializedName

data class TopAnimeResponse(
    @SerializedName("data") val data :List<TopAnimeDto>
)
data class AnimeDetailsResponse(
    val data: TopAnimeDto
)
