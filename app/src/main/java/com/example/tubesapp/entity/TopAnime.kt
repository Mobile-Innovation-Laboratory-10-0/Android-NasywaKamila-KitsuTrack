package com.example.tubesapp.entity

data class TopAnime(
    val id : Int,
    val title : String,
    val type : String?,
    val episodes : Int?,
    val score : Double?,
    val rank : Int?,
    val imageUrl: String,
    val synopsis : String?
)
