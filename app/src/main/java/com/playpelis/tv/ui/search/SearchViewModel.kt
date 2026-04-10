package com.playpelis.tv.ui.search

import androidx.lifecycle.*
import com.playpelis.tv.data.model.ContentItem
import com.playpelis.tv.data.repository.ContentRepository
import com.playpelis.tv.data.repository.Result
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val repository = ContentRepository()

    private val _results = MutableLiveData<List<ContentItem>>()
    val results: LiveData<List<ContentItem>> = _results

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _isEmpty = MutableLiveData<Boolean>(false)
    val isEmpty: LiveData<Boolean> = _isEmpty

    private var searchJob: Job? = null

    fun searchDebounced(query: String, delayMs: Long = 500L) {
        searchJob?.cancel()
        if (query.trim().length < 2) {
            _results.value = emptyList()
            _isEmpty.value = false
            return
        }
        searchJob = viewModelScope.launch {
            delay(delayMs)
            search(query)
        }
    }

    fun search(query: String) {
        if (query.trim().length < 2) return

        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            when (val result = repository.searchMulti(query.trim())) {
                is Result.Success -> {
                    val items = result.data.results
                        .filter { it.mediaType == "movie" || it.mediaType == "tv" }
                        .map { it.toContentItem() }
                    _results.value = items
                    _isEmpty.value = items.isEmpty()
                    _isLoading.value = false
                }
                is Result.Error -> {
                    _errorMessage.value = result.message
                    _isLoading.value = false
                    _isEmpty.value = false
                }
                else -> {
                    _isLoading.value = false
                }
            }
        }
    }

    fun clearResults() {
        searchJob?.cancel()
        _results.value = emptyList()
        _isEmpty.value = false
        _errorMessage.value = null
    }
}
