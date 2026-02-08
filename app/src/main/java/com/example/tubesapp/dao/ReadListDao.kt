package com.example.tubesapp.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.tubesapp.entity.ReadList
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadListDao {
    @Insert
    suspend fun insertReadList(readList : ReadList)
    @Query("SELECT * FROM read_list")
    fun getAllReadList(): Flow<List<ReadList>>
    @Query("DELETE FROM read_list WHERE id = :id")
    suspend fun deleteReadList(id : Int)
    @Query("SELECT COUNT(*) > 0 FROM read_list WHERE id = :id")
    fun isInReadList(id : Int): Flow<Boolean>

}