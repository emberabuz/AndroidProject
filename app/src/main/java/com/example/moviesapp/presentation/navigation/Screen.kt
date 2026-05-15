package com.example.moviesapp.presentation.navigation

sealed class Screen(val route: String) {
    object Films : Screen("films")
    object Favorites : Screen("favorites")
    object Search : Screen("search")
    object Settings : Screen("settings")
    object FilmDetails : Screen("film/{filmId}") {
        fun createRoute(filmId: String) = "film/$filmId"
    }
}