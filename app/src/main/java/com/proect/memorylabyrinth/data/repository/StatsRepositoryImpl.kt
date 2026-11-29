package com.proect.memorylabyrinth.data.repository

import com.proect.memorylabyrinth.data.local.db.dao.StatsDao
import com.proect.memorylabyrinth.data.mapper.StatsMapper
import com.proect.memorylabyrinth.domain.model.GameMode
import com.proect.memorylabyrinth.domain.model.GameResult
import com.proect.memorylabyrinth.domain.repository.StatsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StatsRepositoryImpl @Inject constructor(
    private val dao: StatsDao
) : StatsRepository {

    override suspend fun saveResult(result: GameResult) {
        dao.insert(StatsMapper.toEntity(result))
    }

    override fun observeLastResults(limit: Int): Flow<List<GameResult>> =
        dao.observeLastResults(limit).map { list ->
            list.map(StatsMapper::fromEntity)
        }

    override fun observeStats(): Flow<StatsRepository.GameStats> =
        dao.observeAllResults().map { results ->
            val mapped = results.map(StatsMapper::fromEntity)

            val totalGames = mapped.size
            val totalWins = mapped.count { it.success }
            val bestScore = mapped.maxOfOrNull { it.score } ?: 0

            val bestLevelClassic = mapped
                .filter { it.mode == GameMode.CLASSIC && it.success }
                .maxOfOrNull { it.levelNumber } ?: 0

            val bestLevelTraining = mapped
                .filter { it.mode == GameMode.TRAINING && it.success }
                .maxOfOrNull { it.levelNumber } ?: 0

            StatsRepository.GameStats(
                totalGames = totalGames,
                totalWins = totalWins,
                bestScore = bestScore,
                bestLevelClassic = bestLevelClassic,
                bestLevelTraining = bestLevelTraining
            )
        }

    override suspend fun clearAll() {
        dao.clearAll()
    }
}