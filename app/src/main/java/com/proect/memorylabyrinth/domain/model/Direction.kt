package com.proect.memorylabyrinth.domain.model

enum class Direction(val dx: Int, val dy: Int) {
    Up(0, -1),
    Down(0, 1),
    Left(-1, 0),
    Right(1, 0);

    fun opposite(): Direction = when (this) {
        Up -> Down
        Down -> Up
        Left -> Right
        Right -> Left
    }

    companion object {
        val cardinal: Set<Direction> = setOf(Up, Down, Left, Right)
    }
}