package com.example.tubesapp.mapper

import com.example.tubesapp.dto.TopAnimeDto
import com.example.tubesapp.entity.TopAnime

fun TopAnimeDto.toDomain() : TopAnime{
    return TopAnime(
        id = this.malId ?: 0,
        title = this.title,
        type = this.type,
        episodes = this.episodes,
        score = this.score,
        rank = this.rank,
        imageUrl = this.images?.jpg?.imageUrl ?: ""
    )
}

