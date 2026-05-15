package com.example.moviesapp.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteMovieDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(movie: FavoriteMovie)

    @Query("DELETE FROM favorite_movies WHERE filmId = :filmId")
    suspend fun removeFromFavorites(filmId: String)

    @Query("SELECT * FROM favorite_movies")
    suspend fun getAllFavorites(): List<FavoriteMovie>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_movies WHERE filmId = :filmId)")
    suspend fun isFavorite(filmId: String): Boolean

    @Query("SELECT * FROM favorite_movies")
    fun getAllFavoritesFlow(): Flow<List<FavoriteMovie>>
}