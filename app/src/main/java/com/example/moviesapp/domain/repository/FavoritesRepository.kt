package com.example.moviesapp.domain.repository

import com.example.moviesapp.data.room.FavoriteMovie
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    suspend fun addToFavorites(movie: FavoriteMovie)
    suspend fun removeFromFavorites(filmId: String)
    suspend fun getAllFavorites(): List<FavoriteMovie>
    suspend fun isFavorite(filmId: String): Boolean
    fun getAllFavoritesFlow(): Flow<List<FavoriteMovie>>
}
