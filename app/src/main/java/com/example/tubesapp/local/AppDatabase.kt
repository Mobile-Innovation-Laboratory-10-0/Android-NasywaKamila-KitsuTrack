package com.example.tubesapp.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tubesapp.dao.ReadListDao
import com.example.tubesapp.entity.ReadList

@Database(entities = [ReadList::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun readListDao() : ReadListDao
}