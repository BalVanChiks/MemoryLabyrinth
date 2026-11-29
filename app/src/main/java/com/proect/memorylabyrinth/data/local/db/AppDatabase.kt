package com.proect.memorylabyrinth.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.proect.memorylabyrinth.data.local.db.dao.StatsDao
import com.proect.memorylabyrinth.data.local.db.entity.StatsEntity

@Database(
    entities = [StatsEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun statsDao(): StatsDao
}