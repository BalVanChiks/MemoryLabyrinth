package com.proect.memorylabyrinth.feature.game.model

import com.proect.memorylabyrinth.domain.model.Cell

data class CellUi(
    val cell: Cell,
    val revealed: Boolean = false,
    val selected: Boolean = false,
    val error: Boolean = false,
    val isStart: Boolean = false,
    val isEnd: Boolean = false
)