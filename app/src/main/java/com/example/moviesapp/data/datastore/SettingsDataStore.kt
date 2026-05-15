package com.example.moviesapp.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsDataStore(private val context: Context) {

    companion object {
        val SELECTED_GENRE = stringPreferencesKey("selected_genre")
        val MIN_RATING = intPreferencesKey("min_rating")
    }

    val settingsFlow: Flow<Settings> = context.dataStore.data.map { preferences ->
        Settings(
            selectedGenre = preferences[SELECTED_GENRE] ?: "Все",
            minRating = preferences[MIN_RATING] ?: 0
        )
    }

    suspend fun saveGenre(genre: String) {
        context.dataStore.edit { preferences ->
            preferences[SELECTED_GENRE] = genre
        }
    }

    suspend fun saveMinRating(rating: Int) {
        context.dataStore.edit { preferences ->
            preferences[MIN_RATING] = rating
        }
    }
}

data class Settings(
    val selectedGenre: String,
    val minRating: Int
)