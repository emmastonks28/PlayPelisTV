package com.playpelis.tv.data.model

import com.google.gson.annotations.SerializedName

data class Movie(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("title") val title: String = "",
    @SerializedName("original_title") val originalTitle: String = "",
    @SerializedName("overview") val overview: String = "",
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("release_date") val releaseDate: String = "",
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("vote_count") val voteCount: Int = 0,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("genre_ids") val genreIds: List<Int> = emptyList(),
    @SerializedName("genres") val genres: List<Genre>? = null,
    @SerializedName("runtime") val runtime: Int? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("tagline") val tagline: String? = null,
    @SerializedName("production_companies") val productionCompanies: List<ProductionCompany>? = null,
    @SerializedName("videos") val videos: VideoResults? = null,
    @SerializedName("credits") val credits: Credits? = null,
    @SerializedName("media_type") val mediaType: String? = "movie"
) {
    fun getPosterUrl(size: String = "w342"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getBackdropUrl(size: String = "w780"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getReleaseYear(): String {
        return if (releaseDate.length >= 4) releaseDate.substring(0, 4) else releaseDate
    }

    fun getRatingFormatted(): String = String.format("%.1f", voteAverage)
}

data class Genre(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String
)

data class ProductionCompany(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("logo_path") val logoPath: String?
)

data class VideoResults(
    @SerializedName("results") val results: List<Video> = emptyList()
)

data class Credits(
    @SerializedName("cast") val cast: List<Cast> = emptyList(),
    @SerializedName("crew") val crew: List<Crew> = emptyList()
)

data class Crew(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("job") val job: String,
    @SerializedName("department") val department: String,
    @SerializedName("profile_path") val profilePath: String?
)
