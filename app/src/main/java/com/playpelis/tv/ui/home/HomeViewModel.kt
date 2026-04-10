package com.playpelis.tv.ui.home

import androidx.lifecycle.*
import com.playpelis.tv.App
import com.playpelis.tv.data.local.FavoriteEntity
import com.playpelis.tv.data.model.ContentItem
import com.playpelis.tv.data.repository.ContentRepository
import com.playpelis.tv.data.repository.Result
import kotlinx.coroutines.launch

data class HomeContent(
    val trending: List<ContentItem> = emptyList(),
    val popularMovies: List<ContentItem> = emptyList(),
    val popularTvShows: List<ContentItem> = emptyList(),
    val upcoming: List<ContentItem> = emptyList(),
    val topRatedMovies: List<ContentItem> = emptyList(),
    val topRatedTv: List<ContentItem> = emptyList()
)

class HomeViewModel : ViewModel() {

    private val repository = ContentRepository()

    private val _homeContent = MutableLiveData<HomeContent>()
    val homeContent: LiveData<HomeContent> = _homeContent

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    val favorites: LiveData<List<FavoriteEntity>> =
        App.instance.database.favoriteDao().getAllFavorites()

    init {
        loadHomeContent()
    }

    fun loadHomeContent() {
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            val content = HomeContent()
            var hasError = false

            // Load all sections in parallel using coroutines
            val trendingResult = repository.getTrendingAll()
            val popularMoviesResult = repository.getPopularMovies()
            val popularTvResult = repository.getPopularTvShows()
            val upcomingResult = repository.getUpcomingMovies()
            val topRatedMoviesResult = repository.getTopRatedMovies()
            val topRatedTvResult = repository.getTopRatedTvShows()

            val trending = when (trendingResult) {
                is Result.Success -> trendingResult.data.results.map { it.toContentItem() }
                is Result.Error -> { hasError = true; emptyList() }
                else -> emptyList()
            }

            val popularMovies = when (popularMoviesResult) {
                is Result.Success -> popularMoviesResult.data.results.map { ContentItem.fromMovie(it) }
                else -> emptyList()
            }

            val popularTv = when (popularTvResult) {
                is Result.Success -> popularTvResult.data.results.map { ContentItem.fromTvShow(it) }
                else -> emptyList()
            }

            val upcoming = when (upcomingResult) {
                is Result.Success -> upcomingResult.data.results.map { ContentItem.fromMovie(it) }
                else -> emptyList()
            }

            val topRatedMovies = when (topRatedMoviesResult) {
                is Result.Success -> topRatedMoviesResult.data.results.map { ContentItem.fromMovie(it) }
                else -> emptyList()
            }

            val topRatedTv = when (topRatedTvResult) {
                is Result.Success -> topRatedTvResult.data.results.map { ContentItem.fromTvShow(it) }
                else -> emptyList()
            }

            _homeContent.value = HomeContent(
                trending = trending,
                popularMovies = popularMovies,
                popularTvShows = popularTv,
                upcoming = upcoming,
                topRatedMovies = topRatedMovies,
                topRatedTv = topRatedTv
            )

            if (hasError && trending.isEmpty()) {
                _errorMessage.value = "Error al cargar el contenido. Verifica tu conexión."
            }

            _isLoading.value = false
        }
    }
}
