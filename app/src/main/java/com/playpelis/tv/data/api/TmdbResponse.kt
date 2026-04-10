package com.playpelis.tv.data.api

import com.google.gson.annotations.SerializedName
import com.playpelis.tv.data.model.ContentItem
import com.playpelis.tv.data.model.Movie
import com.playpelis.tv.data.model.TvShow

data class MovieListResponse(
    @SerializedName("page") val page: Int = 1,
    @SerializedName("results") val results: List<Movie> = emptyList(),
    @SerializedName("total_pages") val totalPages: Int = 0,
    @SerializedName("total_results") val totalResults: Int = 0
)

data class TvShowListResponse(
    @SerializedName("page") val page: Int = 1,
    @SerializedName("results") val results: List<TvShow> = emptyList(),
    @SerializedName("total_pages") val totalPages: Int = 0,
    @SerializedName("total_results") val totalResults: Int = 0
)

data class TrendingResponse(
    @SerializedName("page") val page: Int = 1,
    @SerializedName("results") val results: List<TrendingItem> = emptyList(),
    @SerializedName("total_pages") val totalPages: Int = 0,
    @SerializedName("total_results") val totalResults: Int = 0
)

data class TrendingItem(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("title") val title: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("overview") val overview: String = "",
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("first_air_date") val firstAirDate: String? = null,
    @SerializedName("media_type") val mediaType: String = "movie",
    @SerializedName("genre_ids") val genreIds: List<Int> = emptyList()
) {
    fun getDisplayTitle(): String = title ?: name ?: "Sin título"

    fun getReleaseYear(): String {
        val date = releaseDate ?: firstAirDate ?: ""
        return if (date.length >= 4) date.substring(0, 4) else date
    }

    fun toContentItem(): ContentItem = ContentItem(
        id = id,
        title = getDisplayTitle(),
        posterPath = posterPath,
        backdropPath = backdropPath,
        overview = overview,
        voteAverage = voteAverage,
        mediaType = mediaType,
        releaseDate = releaseDate ?: firstAirDate ?: "",
        genreIds = genreIds
    )
}

data class MultiSearchResponse(
    @SerializedName("page") val page: Int = 1,
    @SerializedName("results") val results: List<SearchResult> = emptyList(),
    @SerializedName("total_pages") val totalPages: Int = 0,
    @SerializedName("total_results") val totalResults: Int = 0
)

data class SearchResult(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("title") val title: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("overview") val overview: String = "",
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("first_air_date") val firstAirDate: String? = null,
    @SerializedName("media_type") val mediaType: String = "movie",
    @SerializedName("genre_ids") val genreIds: List<Int> = emptyList()
) {
    fun getDisplayTitle(): String = title ?: name ?: "Sin título"

    fun getYear(): String {
        val date = releaseDate ?: firstAirDate ?: ""
        return if (date.length >= 4) date.substring(0, 4) else date
    }

    fun toContentItem(): ContentItem = ContentItem(
        id = id,
        title = getDisplayTitle(),
        posterPath = posterPath,
        backdropPath = backdropPath,
        overview = overview,
        voteAverage = voteAverage,
        mediaType = if (mediaType == "movie" || mediaType == "tv") mediaType else "movie",
        releaseDate = releaseDate ?: firstAirDate ?: "",
        genreIds = genreIds
    )
}

data class CreditsResponse(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("cast") val cast: List<com.playpelis.tv.data.model.Cast> = emptyList(),
    @SerializedName("crew") val crew: List<com.playpelis.tv.data.model.Crew> = emptyList()
)
