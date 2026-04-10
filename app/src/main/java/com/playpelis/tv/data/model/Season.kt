package com.playpelis.tv.data.model

import com.google.gson.annotations.SerializedName

data class Season(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("season_number") val seasonNumber: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("overview") val overview: String = "",
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("air_date") val airDate: String? = null,
    @SerializedName("episode_count") val episodeCount: Int = 0,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("episodes") val episodes: List<Episode>? = null
) {
    fun getPosterUrl(size: String = "w342"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
}

data class SeasonDetail(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("season_number") val seasonNumber: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("overview") val overview: String = "",
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("air_date") val airDate: String? = null,
    @SerializedName("episodes") val episodes: List<Episode> = emptyList()
)
