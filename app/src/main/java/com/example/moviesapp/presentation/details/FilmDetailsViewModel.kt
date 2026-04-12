package com.example.moviesapp.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.repository.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FilmDetailsViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = FilmRepository()

    private val _film = MutableStateFlow<Film?>(null)
    val film: StateFlow<Film?> = _film.asStateFlow()

    init {
        val filmId = savedStateHandle.get<String>("filmId")
        filmId?.let { loadFilm(it) }
    }

    private fun loadFilm(id: String) {
        _film.value = repository.getFilmById(id)
    }
}