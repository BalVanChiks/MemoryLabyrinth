package com.proect.memorylabyrinth.domain.repository


import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.domain.model.GameResult
import kotlinx.coroutines.flow.Flow

interface StatsRepository {

    data class GameStats(
        val totalGames: Int,
        val totalWins: Int,
        val bestScore: Int,
        val bestLevelClassic: Int,
        val bestLevelTraining: Int
    )

    suspend fun saveResult(result: GameResult)

    fun observeStats(): Flow<GameStats>

    fun observeLastResults(limit: Int = 50): Flow<List<GameResult>>

    suspend fun clearAll()
}