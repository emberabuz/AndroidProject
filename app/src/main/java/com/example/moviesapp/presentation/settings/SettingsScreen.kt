package com.example.moviesapp.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.moviesapp.data.datastore.SettingsDataStore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    viewModel: SettingsViewModel
) {
    val settings by viewModel.settings.collectAsState()
    var selectedGenre by remember { mutableStateOf(settings.selectedGenre) }
    var minRating by remember { mutableStateOf(settings.minRating) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Настройки фильтрации") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    Button(onClick = {
                        viewModel.saveSettings(selectedGenre, minRating)
                        onBackClick()
                    }) {
                        Text("Готово")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Жанр", style = MaterialTheme.typography.titleMedium)
                val genres = listOf("Все", "Драма", "Криминал", "Боевик", "Фэнтези")
                var expanded by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    TextField(
                        value = selectedGenre,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        genres.forEach { genre ->
                            DropdownMenuItem(
                                text = { Text(genre) },
                                onClick = {
                                    selectedGenre = genre
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
            item {
                Text("Минимальный рейтинг", style = MaterialTheme.typography.titleMedium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("0")
                    Slider(
                        value = minRating.toFloat(),
                        onValueChange = { minRating = it.toInt() },
                        valueRange = 0f..10f,
                        steps = 10,
                        modifier = Modifier.weight(1f)
                    )
                    Text("10")
                }
                Text("Текущий рейтинг: $minRating")
            }
        }
    }
}