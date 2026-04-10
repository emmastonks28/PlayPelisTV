package com.playpelis.tv

import android.app.Application
import com.playpelis.tv.data.local.AppDatabase
import com.playpelis.tv.data.repository.ContentRepository
import com.playpelis.tv.data.repository.PlayerRepository

class App : Application() {

    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
    val contentRepository: ContentRepository by lazy { ContentRepository() }
    val playerRepository: PlayerRepository by lazy { PlayerRepository(this) }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: App
            private set
    }
}
