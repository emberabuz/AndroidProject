package com.example.moviesapp.data.repository

import com.example.moviesapp.data.room.AppDatabase
import com.example.moviesapp.data.room.FavoriteMovie
import com.example.moviesapp.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class FavoritesRepositoryImpl(private val db: AppDatabase) : FavoritesRepository {

    override suspend fun addToFavorites(movie: FavoriteMovie) {
        db.favoriteMovieDao().addToFavorites(movie)
    }

    override suspend fun removeFromFavorites(filmId: String) {
        db.favoriteMovieDao().removeFromFavorites(filmId)
    }

    override suspend fun getAllFavorites(): List<FavoriteMovie> {
        return db.favoriteMovieDao().getAllFavorites()
    }

    override suspend fun isFavorite(filmId: String): Boolean {
        return db.favoriteMovieDao().isFavorite(filmId)
    }

    override fun getAllFavoritesFlow(): Flow<List<FavoriteMovie>> {
        return db.favoriteMovieDao().getAllFavoritesFlow()
    }

}
