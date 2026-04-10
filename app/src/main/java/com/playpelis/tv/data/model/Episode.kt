package com.playpelis.tv.data.model

import com.google.gson.annotations.SerializedName

data class Episode(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("episode_number") val episodeNumber: Int = 0,
    @SerializedName("season_number") val seasonNumber: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("overview") val overview: String = "",
    @SerializedName("still_path") val stillPath: String? = null,
    @SerializedName("air_date") val airDate: String? = null,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("runtime") val runtime: Int? = null
) {
    fun getStillUrl(size: String = "w300"): String? {
        return stillPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getEpisodeLabel(): String = "E${episodeNumber.toString().padStart(2, '0')}"

    fun getRatingFormatted(): String = String.format("%.1f", voteAverage)
}
