package com.example.tubesapp.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tubesapp.entity.WatchList

import kotlinx.coroutines.flow.Flow

@Dao
interface WatchListDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWatchList(watchList: WatchList)
    @Query("SELECT * FROM watch_list WHERE userId = :uid")
    fun getAllWatchList(uid: String): Flow<List<WatchList>>
    @Query("DELETE FROM watch_list WHERE id = :id AND userId = :uid")
    suspend fun deleteWatchList(id : Int, uid: String)
    @Query("SELECT COUNT(*) > 0 FROM watch_list WHERE id = :id AND userId = :uid")
    fun isInWatchList(id : Int, uid: String): Flow<Boolean>
}