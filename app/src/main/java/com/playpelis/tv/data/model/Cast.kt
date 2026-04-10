package com.playpelis.tv.data.model

import com.google.gson.annotations.SerializedName

data class Cast(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("character") val character: String = "",
    @SerializedName("profile_path") val profilePath: String? = null,
    @SerializedName("order") val order: Int = 0,
    @SerializedName("cast_id") val castId: Int? = null
) {
    fun getProfileUrl(size: String = "w185"): String? {
        return profilePath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
}
