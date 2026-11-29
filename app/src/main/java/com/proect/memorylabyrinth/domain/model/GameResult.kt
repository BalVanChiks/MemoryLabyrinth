package com.proect.memorylabyrinth.domain.model

data class GameResult(
    val mode: GameMode,
    val levelNumber: Int,
    val success: Boolean,
    val gridSize: GridSize,
    val pathLength: Int,
    val mistakes: Int,
    val durationMillis: Long,
    val score: Int,
    val usedHints: Boolean,
    val timestampMillis: Long = System.currentTimeMillis()
)