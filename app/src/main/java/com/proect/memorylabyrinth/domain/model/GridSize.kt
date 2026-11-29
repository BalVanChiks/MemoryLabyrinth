package com.proect.memorylabyrinth.domain.model

data class GridSize(val width: Int, val height: Int) {
    init {
        require(width > 0 && height > 0) { "GridSize must be positive: $width x $height" }
    }

    fun contains(cell: Cell): Boolean =
        cell.x in 0 until width && cell.y in 0 until height

    fun allCells(): List<Cell> =
        (0 until height).flatMap { y -> (0 until width).map { x -> Cell(x, y) } }
}