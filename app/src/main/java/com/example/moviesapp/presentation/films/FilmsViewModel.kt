package com.example.moviesapp.presentation.films

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.repository.MovieRepositoryImpl
import com.example.moviesapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class FilmsUiState {
    object Loading : FilmsUiState()
    data class Success(val films: List<Film>) : FilmsUiState()
    data class Error(val message: String) : FilmsUiState()
}

class FilmsViewModel(
    private val repository: MovieRepository = MovieRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow<FilmsUiState>(FilmsUiState.Loading)
    val uiState: StateFlow<FilmsUiState> = _uiState.asStateFlow()

    init {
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
            _uiState.value = FilmsUiState.Success(films)
        }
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
            _uiState.value = FilmsUiState.Success(films)
        }
    }
}