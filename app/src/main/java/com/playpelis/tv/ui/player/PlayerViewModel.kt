package com.playpelis.tv.ui.player

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playpelis.tv.App
import kotlinx.coroutines.launch

class PlayerViewModel : ViewModel() {

    private val playerRepo = App.instance.playerRepository

    private val _savedPosition = MutableLiveData<Long>(0L)
    val savedPosition: LiveData<Long> = _savedPosition

    fun loadSavedPosition(contentId: Int) {
        viewModelScope.launch {
            _savedPosition.value = playerRepo.getPlaybackPosition(contentId)
        }
    }

    fun savePosition(contentId: Int, positionMs: Long) {
        viewModelScope.launch {
            playerRepo.savePlaybackPosition(contentId, positionMs)
        }
    }

    fun clearPosition(contentId: Int) {
        viewModelScope.launch {
            playerRepo.clearPlaybackPosition(contentId)
        }
    }

    fun saveLastWatched(contentId: Int, type: String, title: String) {
        viewModelScope.launch {
            playerRepo.saveLastWatched(contentId, type, title)
        }
    }
}
