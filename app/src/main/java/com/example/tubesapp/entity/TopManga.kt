package com.example.tubesapp.entity

data class TopManga(
    val id : Int,
    val tittle : String,
    val rank : Int?,
    val chapters : Int?,
    val status : String,
    val type : String?,
    val score : Double?,
    val synopsis : String?,
    val images : String
)
