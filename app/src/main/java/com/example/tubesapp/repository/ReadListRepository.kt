package com.example.tubesapp.repository

import com.example.tubesapp.dao.ReadListDao
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.mapper.toDomain
import com.example.tubesapp.mapper.toReadListEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ReadListRepository(private val dao : ReadListDao) {
    fun getAllReadList(): Flow<List<TopManga>>{
        return dao.getAllReadList().map { listEntity->
            listEntity.map{it.toDomain()}
        }
    }

    suspend fun addToReadList(manga : TopManga){
        dao.insertReadList(manga.toReadListEntity())
    }

    suspend fun removeFromReadList(id : Int){
        dao.deleteReadList(id = id)
    }

    fun isInReadList(id: Int) : Flow<Boolean>{
        return dao.isInReadList(id)
    }
}