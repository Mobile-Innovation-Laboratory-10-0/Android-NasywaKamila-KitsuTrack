package com.example.tubesapp.navigation

import androidx.navigation.NavController
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object SearchScreen

@Serializable
object MyListScreen

@Serializable
object ProfileScreen

@Serializable
object Main

@Serializable
data class MangaDetailsDest(
    val mangaId: Int
)