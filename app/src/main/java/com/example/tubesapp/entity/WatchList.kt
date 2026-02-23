package com.example.tubesapp.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "watch_list")
data class WatchList(
    @PrimaryKey val id : Int,
    @ColumnInfo(name = "tittle")
    val title : String,
    val type : String?,
    val episodes : Int?,
    val score : Double?,
    val rank : Int?,
    val imageUrl: String,
    val synopsis: String?,
    val userId: String
)
