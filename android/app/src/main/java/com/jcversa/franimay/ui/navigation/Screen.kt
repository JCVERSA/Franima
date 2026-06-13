package com.jcversa.franimay.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Browse : Screen("browse")
    object Downloads : Screen("downloads")
    object Library : Screen("library")
    object Detail : Screen("detail/{slug}") {
        fun createRoute(slug: String) = "detail/$slug"
    }
    object Player : Screen("player/{url}") {
        fun createRoute(url: String) = "player/${java.net.URLEncoder.encode(url, "UTF-8")}"
    }
    object Settings : Screen("settings")
}
