package com.proect.memorylabyrinth.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.proect.memorylabyrinth.data.local.db.entity.StatsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StatsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: StatsEntity): Long

    @Query("SELECT * FROM stats ORDER BY timestampMillis DESC LIMIT :limit")
    fun observeLastResults(limit: Int): Flow<List<StatsEntity>>

    @Query("SELECT * FROM stats ORDER BY timestampMillis DESC")
    fun observeAllResults(): Flow<List<StatsEntity>>

    @Query("DELETE FROM stats")
    suspend fun clearAll()
}