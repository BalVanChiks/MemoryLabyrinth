package com.proect.memorylabyrinth.domain.engine


import com.proect.memorylabyrinth.domain.model.Cell
import com.proect.memorylabyrinth.domain.model.Direction
import com.proect.memorylabyrinth.domain.model.GridSize

data class MazeRules(
    /** Разрешать ли повторное посещение клетки в пути */
    val allowRevisit: Boolean = false,

    /** Разрешать ли шаг назад сразу (A->B->A). Обычно выключаем, чтобы путь был интереснее. */
    val allowImmediateBacktrack: Boolean = false,

    /** Какими направлениями можно ходить (по умолчанию 4 стороны) */
    val allowedDirections: Set<Direction> = Direction.cardinal,
) {
    fun neighbors(cell: Cell, grid: GridSize): List<Cell> =
        allowedDirections
            .map { cell.moved(it) }
            .filter { grid.contains(it) }
}