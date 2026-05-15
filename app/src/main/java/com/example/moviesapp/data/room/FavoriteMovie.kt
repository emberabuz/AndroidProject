package com.example.moviesapp.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class FavoriteMovie(
    @PrimaryKey
    val filmId: String,
    val title: String,
    val posterUrl: String?,
    val year: Int?,
    val rating: Double?,
    val genres: String?
)
