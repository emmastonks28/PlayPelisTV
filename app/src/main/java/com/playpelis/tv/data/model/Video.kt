package com.playpelis.tv.data.model

import com.google.gson.annotations.SerializedName

data class Video(
    @SerializedName("id") val id: String = "",
    @SerializedName("key") val key: String = "",
    @SerializedName("name") val name: String = "",
    @SerializedName("site") val site: String = "",
    @SerializedName("type") val type: String = "",
    @SerializedName("official") val official: Boolean = false,
    @SerializedName("published_at") val publishedAt: String? = null
) {
    fun isYouTubeTrailer(): Boolean = site == "YouTube" && type == "Trailer"

    fun getYouTubeUrl(): String = "https://www.youtube.com/watch?v=$key"

    fun getYouTubeThumbnail(): String = "https://img.youtube.com/vi/$key/hqdefault.jpg"
}

// Unified content model for mixed results (movies + tv shows)
data class ContentItem(
    val id: Int,
    val title: String,
    val posterPath: String?,
    val backdropPath: String?,
    val overview: String,
    val voteAverage: Double,
    val mediaType: String, // "movie" or "tv"
    val releaseDate: String,
    val genreIds: List<Int> = emptyList()
) {
    fun getPosterUrl(size: String = "w342"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getBackdropUrl(size: String = "w780"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getYear(): String {
        return if (releaseDate.length >= 4) releaseDate.substring(0, 4) else releaseDate
    }

    fun getRatingFormatted(): String = String.format("%.1f", voteAverage)

    companion object {
        fun fromMovie(movie: Movie): ContentItem = ContentItem(
            id = movie.id,
            title = movie.title,
            posterPath = movie.posterPath,
            backdropPath = movie.backdropPath,
            overview = movie.overview,
            voteAverage = movie.voteAverage,
            mediaType = "movie",
            releaseDate = movie.releaseDate,
            genreIds = movie.genreIds
        )

        fun fromTvShow(tvShow: TvShow): ContentItem = ContentItem(
            id = tvShow.id,
            title = tvShow.name,
            posterPath = tvShow.posterPath,
            backdropPath = tvShow.backdropPath,
            overview = tvShow.overview,
            voteAverage = tvShow.voteAverage,
            mediaType = "tv",
            releaseDate = tvShow.firstAirDate,
            genreIds = tvShow.genreIds
        )
    }
}
