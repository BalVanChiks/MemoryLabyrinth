package com.proect.memorylabyrinth.feature.game.logic


import kotlinx.coroutines.delay

class GameTimer {
    suspend fun wait(ms: Long) = delay(ms)
}