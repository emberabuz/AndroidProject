package com.example.moviesapp.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.moviesapp.data.datastore.SettingsDataStore
import com.example.moviesapp.presentation.details.FilmDetailsScreen
import com.example.moviesapp.presentation.details.FilmDetailsViewModel
import com.example.moviesapp.presentation.favorites.FavoritesScreen
import com.example.moviesapp.presentation.films.FilmsScreen
import com.example.moviesapp.presentation.search.SearchScreen
import com.example.moviesapp.presentation.settings.SettingsScreen
import com.example.moviesapp.presentation.settings.SettingsViewModel
import com.example.moviesapp.presentation.settings.SettingsViewModelFactory
import androidx.compose.runtime.remember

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
                    },
                    onSettingsClick = {
                        navController.navigate(Screen.Settings.route)
                    }
                )
            }

            composable(route = Screen.Favorites.route) {
                FavoritesScreen()
            }

            composable(route = Screen.Search.route) {
                SearchScreen()
            }

            composable(route = Screen.Settings.route) {
                val context = LocalContext.current
                val dataStore = remember { SettingsDataStore(context) }
                val viewModel: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(dataStore))
                SettingsScreen(
                    onBackClick = { navController.popBackStack() },
                    viewModel = viewModel
                )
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