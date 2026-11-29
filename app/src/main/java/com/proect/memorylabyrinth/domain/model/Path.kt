package com.proect.memorylabyrinth.domain.model


data class Path(val cells: List<Cell>) {
    init {
        require(cells.isNotEmpty()) { "Path must not be empty" }
    }

    val length: Int get() = cells.size
    val start: Cell get() = cells.first()
    val end: Cell get() = cells.last()

    operator fun get(index: Int): Cell = cells[index]

    fun indexOf(cell: Cell): Int = cells.indexOf(cell)
}