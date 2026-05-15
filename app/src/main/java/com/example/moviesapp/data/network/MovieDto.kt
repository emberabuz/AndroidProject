package com.example.moviesapp.data.network

import com.google.gson.annotations.SerializedName
import com.example.moviesapp.data.model.Film
import com.example.moviesapp.data.model.Image

data class FirestoreResponse(
    @SerializedName("documents")
    val documents: List<FirestoreDocument>? = null
)

data class FirestoreDocument(
    @SerializedName("name")
    val name: String,
    @SerializedName("fields")
    val fields: MovieFields
)

data class MovieFields(
    @SerializedName("primaryTitle")
    val primaryTitle: FString? = null,
    @SerializedName("startYear")
    val startYear: FInt? = null,
    @SerializedName("plot")
    val plot: FString? = null,
    @SerializedName("primaryImage")
    val primaryImage: FMap? = null
)

data class FString(
    @SerializedName("stringValue")
    val stringValue: String? = null
)

data class FInt(
    @SerializedName("integerValue")
    val integerValue: Int? = null
)

data class FMap(
    @SerializedName("mapValue")
    val mapValue: FMapFields? = null
)

data class FMapFields(
    @SerializedName("fields")
    val fields: MapUrl? = null
)

data class MapUrl(
    @SerializedName("url")
    val url: FString? = null
)

// Функция-маппер для преобразования документа Firestore в объект Film
fun FirestoreDocument.toDomain(): Film {
    return Film(
        id = name.substringAfterLast("/"),
        type = "movie",
        title = fields.primaryTitle?.stringValue ?: "Без названия",
        year = fields.startYear?.integerValue,
        plot = fields.plot?.stringValue ?: "",
        image = fields.primaryImage?.mapValue?.fields?.url?.stringValue?.let { urlString ->
            Image(url = urlString)
        }
    )
}