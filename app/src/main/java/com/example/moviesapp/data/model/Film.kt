package com.example.moviesapp.data.model

data class Film(
    val id: String,
    val type: String = "movie",
    val title: String,
    val originalTitle: String? = null,
    val image: Image? = null,
    val year: Int? = null,
    val runtimeSeconds: Int? = null,
    val genres: List<String>? = null,
    val rating: Rating? = null,
    val plot: String? = null,
    val directors: List<Person>? = null,
    val writers: List<Person>? = null,
    val stars: List<Person>? = null,
    val countries: List<Country>? = null,
    val languages: List<Language>? = null
) {
    val runtimeFormatted: String
        get() = runtimeSeconds?.let { seconds ->
            val hours = seconds / 3600
            val minutes = (seconds % 3600) / 60
            if (hours > 0) "${hours}ч ${minutes}мин" else "${minutes} мин"
        } ?: "N/A"

    val genresFormatted: String
        get() = genres?.joinToString(", ") ?: "N/A"

    val ratingFormatted: String
        get() = rating?.aggregateRating?.toString() ?: "N/A"

    val actorsFormatted: String
        get() = stars?.take(3)?.joinToString(", ") { it.displayName } ?: "N/A"

    val directorsFormatted: String
        get() = directors?.joinToString(", ") { it.displayName } ?: "N/A"

    val countriesFormatted: String
        get() = countries?.joinToString(", ") { it.name } ?: "N/A"
}

data class Image(
    val url: String,
    val width: Int? = null,
    val height: Int? = null
)

data class Rating(
    val aggregateRating: Double,
    val voteCount: Int
)

data class Person(
    val id: String,
    val displayName: String,
    val image: Image? = null,
    val professions: List<String>? = null
)

data class Country(
    val code: String,
    val name: String
)

data class Language(
    val code: String,
    val name: String
)