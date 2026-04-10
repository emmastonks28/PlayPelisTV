package com.playpelis.tv.data.repository

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository for player-related operations such as
 * saving/restoring playback positions.
 *
 * Stream resolution from cuevana3/pelisplushd is handled
 * via WebView scraping in PlayerActivity. This repository
 * manages local state only.
 */
class PlayerRepository(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREF_NAME, Context.MODE_PRIVATE
    )

    suspend fun savePlaybackPosition(contentId: Int, positionMs: Long) = withContext(Dispatchers.IO) {
        prefs.edit().putLong("pos_$contentId", positionMs).apply()
    }

    suspend fun getPlaybackPosition(contentId: Int): Long = withContext(Dispatchers.IO) {
        prefs.getLong("pos_$contentId", 0L)
    }

    suspend fun clearPlaybackPosition(contentId: Int) = withContext(Dispatchers.IO) {
        prefs.edit().remove("pos_$contentId").apply()
    }

    suspend fun saveLastWatched(contentId: Int, contentType: String, title: String) = withContext(Dispatchers.IO) {
        prefs.edit()
            .putInt(KEY_LAST_ID, contentId)
            .putString(KEY_LAST_TYPE, contentType)
            .putString(KEY_LAST_TITLE, title)
            .putLong(KEY_LAST_TIME, System.currentTimeMillis())
            .apply()
    }

    fun getLastWatchedId(): Int = prefs.getInt(KEY_LAST_ID, -1)
    fun getLastWatchedType(): String? = prefs.getString(KEY_LAST_TYPE, null)
    fun getLastWatchedTitle(): String? = prefs.getString(KEY_LAST_TITLE, null)

    companion object {
        private const val PREF_NAME = "player_prefs"
        private const val KEY_LAST_ID = "last_content_id"
        private const val KEY_LAST_TYPE = "last_content_type"
        private const val KEY_LAST_TITLE = "last_content_title"
        private const val KEY_LAST_TIME = "last_watch_time"
    }
}
