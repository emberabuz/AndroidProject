package com.example.moviesapp.presentation.films

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.moviesapp.data.datastore.SettingsDataStore
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.room.AppDatabase
import com.example.moviesapp.data.room.FavoriteMovie
import com.example.moviesapp.data.repository.FavoritesRepositoryImpl
import com.example.moviesapp.data.repository.MovieRepositoryImpl
import kotlinx.coroutines.launch
import android.widget.Toast

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmsScreen(
    onFilmClick: (String) -> Unit,
    onSettingsClick: () -> Unit
) {
    val context = LocalContext.current
    val dataStore = remember { SettingsDataStore(context) }
    val repository = remember { MovieRepositoryImpl() }
    val viewModel: FilmsViewModel = viewModel(factory = FilmsViewModel.provideFactory(repository, dataStore))
    val uiState by viewModel.uiState.collectAsState()
    val isFilterChanged by viewModel.isFilterChanged.collectAsState()

    // Для добавления в избранное
    val db = remember { AppDatabase.getDatabase(context) }
    val favoritesRepository = remember { FavoritesRepositoryImpl(db) }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Фильмы") },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        BadgedBox(badge = { if (isFilterChanged) Badge() }) {
                            Icon(Icons.Default.Settings, contentDescription = "Настройки")
                        }
                    }
                    IconButton(onClick = { viewModel.loadFilmsSorted("startYear desc") }) {
                        Icon(Icons.AutoMirrored.Filled.Sort, contentDescription = "Сортировать по году")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            when (val state = uiState) {
                is FilmsUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is FilmsUiState.Success -> {
                    LazyColumn {
                        items(state.films, key = { it.id }) { film ->
                            FilmItem(
                                film = film,
                                onClick = { onFilmClick(film.id) },
                                onFavoriteClick = {
                                    Toast.makeText(context, "Добавлено: ${film.title}", Toast.LENGTH_SHORT).show()
                                    coroutineScope.launch {
                                        val favorite = FavoriteMovie(
                                            filmId = film.id,
                                            title = film.title,
                                            posterUrl = film.image?.url,
                                            year = film.year,
                                            rating = film.rating?.aggregateRating,
                                            genres = film.genres?.joinToString(",")
                                        )
                                        favoritesRepository.addToFavorites(favorite)
                                    }
                                }
                            )
                        }
                    }
                }
                is FilmsUiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "Ошибка: ${state.message}")
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.loadFilms() }) {
                            Text("Повторить")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilmItem(
    film: Film,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable(onClick = onClick)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = film.image?.url,
                contentDescription = film.title,
                modifier = Modifier.size(80.dp, 120.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = film.title, style = MaterialTheme.typography.titleMedium)
                film.year?.let { Text(text = it.toString()) }
            }
            IconButton(onClick = onFavoriteClick) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "В избранное")
            }
        }
    }
}