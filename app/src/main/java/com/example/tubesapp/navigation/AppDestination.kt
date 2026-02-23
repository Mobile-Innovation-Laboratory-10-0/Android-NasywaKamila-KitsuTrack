package com.example.tubesapp.navigation

import androidx.navigation.NavController
import kotlinx.serialization.Serializable

@Serializable
object Home
@Serializable
object HomeDest
@Serializable
object MyListDest
@Serializable
object ProfileDest
@Serializable
data class SearchDest(
    val isAnime: Boolean = true,
    val isManga: Boolean = false
)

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
@Serializable
data class AnimeDetailsDest(
    val animeId: Int
)

@Serializable
object LoginDest
@Serializable
object RegisterDest