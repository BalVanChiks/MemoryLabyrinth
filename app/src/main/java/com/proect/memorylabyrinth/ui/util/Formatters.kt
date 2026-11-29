package com.proect.memorylabyrinth.ui.util


import kotlin.math.max

object Formatters {

    /** 65_000ms -> "01:05" */
    fun formatMillisToMmSs(ms: Long): String {
        val totalSeconds = max(0, ms / 1000)
        return formatSecondsToMmSs(totalSeconds.toInt())
    }

    /** 65 -> "01:05" */
    fun formatSecondsToMmSs(totalSeconds: Int): String {
        val s = max(0, totalSeconds)
        val minutes = s / 60
        val seconds = s % 60
        return "%02d:%02d".format(minutes, seconds)
    }

    /** 3 -> "3" */
    fun int(value: Int): String = value.toString()
}