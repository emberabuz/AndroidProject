package com.example.moviesapp.data.repository

import android.util.Log
import com.example.moviesapp.BuildConfig
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.network.NetworkModule
import com.example.moviesapp.data.network.toDomain
import com.example.moviesapp.domain.repository.MovieRepository

class MovieRepositoryImpl : MovieRepository {

    private val api = NetworkModule.provideApiService()
    private val apiKey = BuildConfig.FIREBASE_API_KEY

    override suspend fun getFilms(): List<Film> {
        // НЕ перехватываем исключение — пусть оно уйдёт во ViewModel
        val response = api.getAllMovies(apiKey)
        return response.documents?.mapNotNull { doc ->
            try {
                doc.toDomain()
            } catch (e: Exception) {
                Log.e("Firestore", "Error mapping document: ${doc.name}", e)
                null
            }
        } ?: emptyList()
    }

    override suspend fun getFilmById(id: String): Film? {
        return getFilms().find { it.id == id }
    }

    suspend fun getFilmsSorted(orderBy: String): List<Film> {
        val response = api.getMoviesOrdered(apiKey, orderBy)
        return response.documents?.mapNotNull { it.toDomain() } ?: emptyList()
    }
}