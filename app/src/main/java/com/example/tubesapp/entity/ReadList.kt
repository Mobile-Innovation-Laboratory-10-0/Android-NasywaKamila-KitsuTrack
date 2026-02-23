package com.example.tubesapp.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "read_list")
data class ReadList(
    @PrimaryKey val id : Int,
    val tittle : String,
    val rank : Int?,
    val chapters : Int?,
    val status : String,
    val type : String?,
    val synopsis : String?,
    val imageUrl: String,
    val score : Double?,
    val userId: String
)
