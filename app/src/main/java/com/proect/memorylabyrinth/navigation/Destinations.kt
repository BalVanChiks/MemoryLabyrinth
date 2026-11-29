package com.proect.memorylabyrinth.navigation

object Destinations {

    const val MENU = "menu"
    const val GAME = "game"
    const val TRAINING = "training"
    const val STATS = "stats"
    const val SETTINGS = "settings"

    object GameArgs {
        const val MODE = "mode"        // classic | training
        const val SHOW_MS = "showMs"   // Long
        const val PATH_LEN = "pathLen" // Int
    }

    // game/{mode}?showMs={showMs}&pathLen={pathLen}
    const val GAME_ROUTE = "$GAME/{${GameArgs.MODE}}?${GameArgs.SHOW_MS}={${GameArgs.SHOW_MS}}&${GameArgs.PATH_LEN}={${GameArgs.PATH_LEN}}"

    fun gameRoute(mode: String, showMs: Long? = null, pathLen: Int? = null): String {
        val ms = showMs ?: -1L
        val len = pathLen ?: -1
        return "$GAME/$mode?${GameArgs.SHOW_MS}=$ms&${GameArgs.PATH_LEN}=$len"
    }
}