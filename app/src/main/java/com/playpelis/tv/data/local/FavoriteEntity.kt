package com.playpelis.tv.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val posterPath: String?,
    val backdropPath: String?,
    val type: String, // "movie" or "tv"
    val year: String,
    val overview: String = "",
    val rating: Double = 0.0,
    val addedAt: Long = System.currentTimeMillis()
) {
    fun getPosterUrl(size: String = "w342"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
}
