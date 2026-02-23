package com.example.tubesapp.repository

import com.example.tubesapp.dao.ReadListDao
import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.mapper.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ReadListRepository(private val dao : ReadListDao) {

    fun getAllReadList(uid: String): Flow<List<TopManga>> {
        return dao.getAllReadList(uid).map { listEntity ->
            listEntity.map { it.toDomain() }
        }
    }

        suspend fun addToReadList(readList: ReadList) {
        dao.insertReadList(readList)
    }

    suspend fun removeFromReadList(id: Int, uid: String) {
        dao.deleteReadList(id, uid)
    }

    fun isInReadList(id: Int, uid: String): Flow<Boolean> {
        return dao.isInReadList(id, uid)
    }
}