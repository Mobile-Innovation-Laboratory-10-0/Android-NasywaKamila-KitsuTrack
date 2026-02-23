package com.example.tubesapp.dto

import com.google.gson.annotations.SerializedName

data class TopAnimeDto(
    @SerializedName("mal_id") val malId : Int?,
    @SerializedName("title") val title: String,
    @SerializedName("type") val type : String?,
    @SerializedName("synopsis") val synopsis : String?,
    @SerializedName("episodes") val episodes : Int?,
    @SerializedName("score") val score : Double?,
    @SerializedName("rank") val rank : Int?,
    @SerializedName("images") val images : AnimeImagesDto?
)

data class AnimeImagesDto(
    @SerializedName("jpg") val jpg :JpgImageAnimeDto
)

data class JpgImageAnimeDto(
    @SerializedName("image_url") val imageUrl : String
)