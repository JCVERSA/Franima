package com.example.franime.ui.screens

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Browse : Screen("browse")
    object Downloads : Screen("downloads")
    object Library : Screen("library")
    object AnimeDetail : Screen("anime/{slug}") {
        fun createRoute(slug: String) = "anime/$slug"
    }
    object Player : Screen("player/{slug}/{season}/{episode}/{lang}") {
        fun createRoute(slug: String, season: Int, episode: Int, lang: String) = "player/$slug/$season/$episode/$lang"
    }
}
