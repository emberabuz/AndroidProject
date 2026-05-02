package com.example.moviesapp.presentation.films

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.moviesapp.data.model.Film

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmsScreen(
    onFilmClick: (String) -> Unit,
    viewModel: FilmsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Фильмы") },
                actions = {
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
                        items(state.films) { film ->
                            FilmItem(film) { onFilmClick(film.id) }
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
private fun FilmItem(film: Film, onClick: () -> Unit) {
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
            Column {
                Text(text = film.title, style = MaterialTheme.typography.titleMedium)
                film.year?.let { Text(text = it.toString()) }
            }
        }
    }
}