package com.example.tubesapp.mapper

import com.example.tubesapp.dto.TopMangaDto
import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.TopManga


//mapping API/DTO ke Domain/UI
fun TopMangaDto.toDomain() : TopManga {
    return TopManga(
        id = this.malId ?: 0,
        // Tambahkan ?: "" (Elvis Operator) supaya kalau API ngasih null, app gak crash
        tittle = this.tittle ?: "No Title",
        rank = this.rank ?: 0,
        chapters = this.chapters ?: 0,
        images = this.images?.jpg?.imageUrl ?: "",
        status = this.status ?: "Unknown",
        synopsis = this.synopsis ?: "",
        type = this.type ?: "",
        score = this.score
    )
}

//mapping dari domain/ui ke database room
fun TopManga.toReadListEntity(uid: String): ReadList{
    return ReadList(
        id = this.id,
        tittle = this.tittle,
        chapters = this.chapters,
        rank = this.rank,
        status = this.status,
        synopsis = this.synopsis,
        type = this.type,
        imageUrl = this.images,
        score = this.score,
        userId = uid

    )
}

fun ReadList.toDomain(): TopManga{
    return TopManga(
        id = this.id,
        tittle = this.tittle,
        chapters = this.chapters,
        rank = this.rank,
        status = this.status,
        synopsis = this.synopsis,
        type = this.type,
        images = this.imageUrl,
        score = this.score

    )
}

