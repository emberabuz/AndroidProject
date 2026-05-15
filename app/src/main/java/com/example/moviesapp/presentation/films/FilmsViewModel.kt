package com.example.moviesapp.presentation.films

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.moviesapp.data.datastore.Settings
import com.example.moviesapp.data.datastore.SettingsDataStore
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.repository.MovieRepositoryImpl
import com.example.moviesapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

sealed class FilmsUiState {
    object Loading : FilmsUiState()
    data class Success(val films: List<Film>) : FilmsUiState()
    data class Error(val message: String) : FilmsUiState()
}

class FilmsViewModel(
    private val repository: MovieRepository = MovieRepositoryImpl(),
    private val settingsDataStore: SettingsDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow<FilmsUiState>(FilmsUiState.Loading)
    val uiState: StateFlow<FilmsUiState> = _uiState.asStateFlow()

    private val _isFilterChanged = MutableStateFlow(false)
    val isFilterChanged: StateFlow<Boolean> = _isFilterChanged.asStateFlow()

    private var allFilms: List<Film> = emptyList()
    private var currentSettings: Settings = Settings("Все", 0)

    init {
        viewModelScope.launch {
            settingsDataStore.settingsFlow
                .onEach { settings ->
                    currentSettings = settings
                    applyFilters()
                }
                .launchIn(viewModelScope)
        }
        loadFilms()
    }

    fun loadFilms() {
        viewModelScope.launch {
            _uiState.value = FilmsUiState.Loading
            val films = try {
                repository.getFilms()
            } catch (e: Exception) {
                _uiState.value = FilmsUiState.Error(e.message ?: "Неизвестная ошибка")
                return@launch
            }
            allFilms = films
            applyFilters()
        }
    }

    private fun applyFilters() {
        val filtered = allFilms.filter { film ->
            val genreOk = currentSettings.selectedGenre == "Все" ||
                    film.genres?.contains(currentSettings.selectedGenre) == true
            val ratingOk = (film.rating?.aggregateRating ?: 0.0) >= currentSettings.minRating
            genreOk && ratingOk
        }
        _uiState.value = FilmsUiState.Success(filtered)

        // Обновляем бейдж
        val changed = currentSettings.selectedGenre != "Все" || currentSettings.minRating != 0
        _isFilterChanged.value = changed
    }

    fun loadFilmsSorted(orderBy: String) {
        viewModelScope.launch {
            _uiState.value = FilmsUiState.Loading
            val films = try {
                (repository as? MovieRepositoryImpl)?.getFilmsSorted(orderBy) ?: repository.getFilms()
            } catch (e: Exception) {
                _uiState.value = FilmsUiState.Error(e.message ?: "Ошибка сортировки")
                return@launch
            }
            allFilms = films
            applyFilters()
        }
    }

    companion object {
        fun provideFactory(repository: MovieRepository, settingsDataStore: SettingsDataStore): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return FilmsViewModel(repository, settingsDataStore) as T
                }
            }
    }
}