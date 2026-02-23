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
    @Query("SELECT * FROM read_list WHERE userId = :uid")
    fun getAllReadList(uid: String): Flow<List<ReadList>>
    @Query("DELETE FROM read_list WHERE id = :id AND userId = :uid")
    suspend fun deleteReadList(id : Int, uid: String)
    @Query("SELECT COUNT(*) > 0 FROM read_list WHERE id = :id AND userId = :uid")
    fun isInReadList(id : Int, uid: String): Flow<Boolean>

}