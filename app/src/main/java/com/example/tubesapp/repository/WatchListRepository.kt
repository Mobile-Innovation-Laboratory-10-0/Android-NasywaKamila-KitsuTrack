package com.example.tubesapp.repository

import com.example.tubesapp.dao.WatchListDao
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.WatchList
import com.example.tubesapp.mapper.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WatchListRepository(private val dao : WatchListDao) {

    fun getAllWatchList(uid: String): Flow<List<TopAnime>>{
        return dao.getAllWatchList(uid).map { listEntity->
            listEntity.map{it.toDomain()}
        }
    }

    suspend fun addToWatchList(watchList: WatchList){
        dao.insertWatchList(watchList)
    }

    suspend fun removeFromWatchList(id : Int, uid: String){
        dao.deleteWatchList(id, uid)
    }

    fun isInWatchList(id: Int, uid: String) : Flow<Boolean>{
        return dao.isInWatchList(id, uid)
    }
}