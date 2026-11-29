package com.proect.memorylabyrinth.feature.menu


data class MenuState(
    val versionName: String = ""
)

sealed interface MenuEvent {
    data object Load : MenuEvent
}