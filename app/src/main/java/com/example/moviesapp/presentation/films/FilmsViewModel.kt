package com.example.moviesapp.presentation.films

import androidx.lifecycle.ViewModel
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.repository.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FilmsViewModel : ViewModel() {

    private val repository = FilmRepository()

    private val _films = MutableStateFlow<List<Film>>(emptyList())
    val films: StateFlow<List<Film>> = _films.asStateFlow()

    init {
        loadFilms()
    }

    private fun loadFilms() {
        _films.value = repository.getAllFilms()
    }
}