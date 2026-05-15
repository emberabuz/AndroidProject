package com.example.moviesapp.presentation.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.moviesapp.data.room.AppDatabase
import com.example.moviesapp.data.repository.FavoritesRepositoryImpl
import kotlinx.coroutines.launch

@Composable
fun FavoritesScreen() {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val repository = remember { FavoritesRepositoryImpl(db) }
    val viewModel: FavoritesViewModel = viewModel(factory = FavoritesViewModel.provideFactory(repository))
    val favorites by viewModel.favorites.collectAsState()
    val coroutineScope = rememberCoroutineScope() // <-- вынесли сюда

    if (favorites.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Нет избранных фильмов")
        }
    } else {
        LazyColumn {
            items(favorites, key = { it.filmId }) { fav ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(modifier = Modifier.padding(8.dp)) {
                        AsyncImage(
                            model = fav.posterUrl,
                            contentDescription = fav.title,
                            modifier = Modifier.size(80.dp, 120.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(fav.title, style = MaterialTheme.typography.titleMedium)
                            fav.year?.let { Text("Год: $it") }
                            fav.rating?.let { Text("Рейтинг: $it") }
                        }
                        Button(onClick = {
                            coroutineScope.launch {
                                viewModel.removeFromFavorites(fav.filmId)
                            }
                        }) {
                            Text("Удалить")
                        }
                    }
                }
            }
        }
    }
}