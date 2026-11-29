package com.proect.memorylabyrinth.domain.model


data class Cell(val x: Int, val y: Int) {
    fun moved(dir: Direction): Cell = Cell(x + dir.dx, y + dir.dy)
}