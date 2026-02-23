package com.example.tubesapp.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tubesapp.dao.ReadListDao
import com.example.tubesapp.dao.WatchListDao
import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.WatchList

@Database(
    entities = [ReadList::class, WatchList::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun readListDao() : ReadListDao
    abstract fun watchListDao() : WatchListDao
}