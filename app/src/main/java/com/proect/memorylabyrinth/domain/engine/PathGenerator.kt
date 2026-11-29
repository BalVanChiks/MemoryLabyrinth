package com.proect.memorylabyrinth.domain.engine


import com.proect.memorylabyrinth.domain.model.Cell
import com.proect.memorylabyrinth.domain.model.Direction
import com.proect.memorylabyrinth.domain.model.GridSize
import com.proect.memorylabyrinth.domain.model.Path
import kotlin.random.Random

class PathGenerator(
    private val random: Random = Random.Default
) {

    /**
     * Генерирует маршрут (self-avoiding walk по умолчанию).
     * Использует бэктрекинг, чтобы не "застревать" на длинных путях.
     */
    fun generate(
        grid: GridSize,
        length: Int,
        rules: MazeRules = MazeRules(),
        start: Cell? = null,
        maxRestarts: Int = 200
    ): Path {
        require(length >= 2) { "length must be >= 2" }
        require(length <= grid.width * grid.height || rules.allowRevisit) {
            "length too large for grid without revisits"
        }

        repeat(maxRestarts) {
            val startCell = start ?: grid.allCells().random(random)
            val path = backtrackingWalk(grid, length, rules, startCell)
            if (path != null) return Path(path)
        }

        error("Failed to generate path: grid=$grid length=$length rules=$rules. Try relaxing rules or increasing grid.")
    }

    private fun backtrackingWalk(
        grid: GridSize,
        length: Int,
        rules: MazeRules,
        start: Cell
    ): List<Cell>? {
        val result = ArrayList<Cell>(length)
        val visited = HashSet<Cell>(length)

        fun dfs(current: Cell, prevDir: Direction?): Boolean {
            result.add(current)
            if (!rules.allowRevisit) visited.add(current)

            if (result.size == length) return true

            val dirs = rules.allowedDirections.shuffled(random)
            for (dir in dirs) {
                if (!rules.allowImmediateBacktrack && prevDir != null && dir == prevDir.opposite()) continue

                val next = current.moved(dir)
                if (!grid.contains(next)) continue
                if (!rules.allowRevisit && next in visited) continue

                if (dfs(next, dir)) return true
            }

            // backtrack
            val removed = result.removeAt(result.lastIndex)
            if (!rules.allowRevisit) visited.remove(removed)
            return false
        }

        return if (dfs(start, null)) result else null
    }
}