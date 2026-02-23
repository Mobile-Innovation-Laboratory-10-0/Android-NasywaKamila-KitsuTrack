package com.example.tubesapp.mapper

import com.example.tubesapp.dto.TopAnimeDto
import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.entity.WatchList

fun TopAnimeDto.toDomain() : TopAnime{
    return TopAnime(
        id = this.malId ?: 0,
        title = this.title,
        type = this.type,
        episodes = this.episodes,
        score = this.score,
        rank = this.rank,
        imageUrl = this.images?.jpg?.imageUrl ?: "",
        synopsis = this.synopsis
    )
}
fun TopAnime.toWatchList(uid: String): WatchList{
    return WatchList(
        id = this.id,
        episodes = this.episodes,
        imageUrl = this.imageUrl,
        rank = this.rank,
        score = this.score,
        title = this.title,
        type = this.type,
        synopsis = this.synopsis,
        userId = uid
    )
}

fun WatchList.toDomain(): TopAnime{
    return TopAnime(
        id = this.id,
        episodes = this.episodes,
        imageUrl = this.imageUrl,
        rank = this.rank,
        score = this.score,
        title = this.title,
        type = this.type,
        synopsis = this.synopsis
    )
}
