package com.example.moviesapp.data.network

import retrofit2.http.GET
import retrofit2.http.Query

interface FirestoreApi {
    @GET("movies")
    suspend fun getAllMovies(
        @Query("key") apiKey: String
    ): FirestoreResponse

    @GET("movies")
    suspend fun getMoviesOrdered(
        @Query("key") apiKey: String,
        @Query("orderBy") orderBy: String
    ): FirestoreResponse
}