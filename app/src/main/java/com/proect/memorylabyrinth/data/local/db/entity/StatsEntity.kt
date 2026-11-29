package com.proect.memorylabyrinth.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stats")
data class StatsEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val mode: String,              // "CLASSIC" / "TRAINING"
    val levelNumber: Int,

    val success: Boolean,

    val gridWidth: Int,
    val gridHeight: Int,
    val pathLength: Int,

    val mistakes: Int,
    val durationMillis: Long,
    val score: Int,

    val usedHints: Boolean,
    val timestampMillis: Long
)