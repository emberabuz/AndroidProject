package com.example.moviesapp.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.moviesapp.presentation.details.FilmDetailsScreen
import com.example.moviesapp.presentation.details.FilmDetailsViewModel
import com.example.moviesapp.presentation.favorites.FavoritesScreen
import com.example.moviesapp.presentation.films.FilmsScreen
import com.example.moviesapp.presentation.search.SearchScreen

@Composable
fun AppNavigation(
    navController: NavHostController
) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Films.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(route = Screen.Films.route) {
                FilmsScreen(
                    onFilmClick = { filmId ->
                        navController.navigate(Screen.FilmDetails.createRoute(filmId))
                    }
                )
            }

            composable(route = Screen.Favorites.route) {
                FavoritesScreen()
            }

            composable(route = Screen.Search.route) {
                SearchScreen()
            }

            composable(
                route = Screen.FilmDetails.route,
                arguments = listOf(
                    navArgument("filmId") { type = NavType.StringType }
                ),
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(300)
                    )
                },
                exitTransition = {
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(300)
                    )
                },
                popEnterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(300)
                    )
                },
                popExitTransition = {
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(300)
                    )
                }
            ) { backStackEntry ->
                val filmId = backStackEntry.arguments?.getString("filmId") ?: ""
                FilmDetailsScreen(
                    onBackClick = { navController.popBackStack() },
                    viewModel = FilmDetailsViewModel(filmId)
                )
            }
        }
    }
}

@Composable
private fun BottomNavigationBar(
    navController: NavHostController
) {
    NavigationBar {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = false,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(Screen.Films.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}