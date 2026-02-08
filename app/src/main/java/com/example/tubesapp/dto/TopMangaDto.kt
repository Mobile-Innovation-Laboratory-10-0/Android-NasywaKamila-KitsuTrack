package com.example.tubesapp.dto

import com.google.gson.annotations.SerializedName

data class TopMangaDto(
    @SerializedName("mal_id") val malId : Int?,
    @SerializedName("title") val tittle : String?,
    @SerializedName("rank") val rank : Int?,
    @SerializedName("chapters") val chapters : Int?,
    @SerializedName("status") val status : String,
    @SerializedName("type") val type : String?,
    @SerializedName("score") val score : Double?,
    @SerializedName("synopsis") val synopsis: String?,
    @SerializedName("images") val images : MangaImageDto?
)

data class MangaImageDto(
    @SerializedName("jpg") val jpg :JpgImageDto
)

data class JpgImageDto(
    @SerializedName("image_url") val imageUrl : String
)
