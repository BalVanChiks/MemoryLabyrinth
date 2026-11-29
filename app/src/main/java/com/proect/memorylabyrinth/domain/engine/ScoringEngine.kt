package com.proect.memorylabyrinth.domain.engine


import com.proect.memorylabyrinth.domain.model.LevelConfig
import kotlin.math.max

class ScoringEngine {

    data class ScoreBreakdown(
        val base: Int,
        val timeBonus: Int,
        val mistakePenalty: Int,
        val hintPenalty: Int,
        val total: Int
    )

    /**
     * Простая формула:
     * - base растёт от длины пути
     * - бонус за скорость
     * - штраф за ошибки
     * - штраф за подсказки (если есть)
     */
    fun calculate(
        config: LevelConfig,
        durationMillis: Long,
        mistakes: Int,
        usedHints: Boolean
    ): ScoreBreakdown {
        val base = config.pathLength * 100

        // ожидаемое "нормальное" время: чем длиннее путь, тем больше
        val expected = (config.pathLength * 900L) // 0.9 сек на шаг условно
        val delta = (expected - durationMillis).coerceIn(-expected, expected)

        val timeBonus = if (delta > 0) (delta / 50L).toInt() else 0 // быстрее -> больше бонус
        val mistakePenalty = max(0, mistakes) * 120
        val hintPenalty = if (usedHints) (config.pathLength * 30) else 0

        val total = max(0, base + timeBonus - mistakePenalty - hintPenalty)
        return ScoreBreakdown(base, timeBonus, mistakePenalty, hintPenalty, total)
    }
}