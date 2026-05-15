package com.example.moviesapp.domain.repository

import com.example.moviesapp.data.model.Film

interface MovieRepository {
    suspend fun getFilms(): List<Film>
    suspend fun getFilmById(id: String): Film?
}