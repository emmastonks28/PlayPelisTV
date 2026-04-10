package com.playpelis.tv.data.model

import com.google.gson.annotations.SerializedName

data class TvShow(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("original_name") val originalName: String = "",
    @SerializedName("overview") val overview: String = "",
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("first_air_date") val firstAirDate: String = "",
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("vote_count") val voteCount: Int = 0,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("genre_ids") val genreIds: List<Int> = emptyList(),
    @SerializedName("genres") val genres: List<Genre>? = null,
    @SerializedName("number_of_seasons") val numberOfSeasons: Int? = null,
    @SerializedName("number_of_episodes") val numberOfEpisodes: Int? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("tagline") val tagline: String? = null,
    @SerializedName("seasons") val seasons: List<Season>? = null,
    @SerializedName("videos") val videos: VideoResults? = null,
    @SerializedName("credits") val credits: Credits? = null,
    @SerializedName("media_type") val mediaType: String? = "tv"
) {
    fun getPosterUrl(size: String = "w342"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getBackdropUrl(size: String = "w780"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getFirstAirYear(): String {
        return if (firstAirDate.length >= 4) firstAirDate.substring(0, 4) else firstAirDate
    }

    fun getRatingFormatted(): String = String.format("%.1f", voteAverage)
}
