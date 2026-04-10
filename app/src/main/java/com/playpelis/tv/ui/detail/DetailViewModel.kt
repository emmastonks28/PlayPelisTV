package com.playpelis.tv.ui.detail

import androidx.lifecycle.*
import com.playpelis.tv.App
import com.playpelis.tv.data.local.FavoriteEntity
import com.playpelis.tv.data.model.*
import com.playpelis.tv.data.repository.ContentRepository
import com.playpelis.tv.data.repository.Result
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {

    private val repository = ContentRepository()
    private val favoriteDao = App.instance.database.favoriteDao()

    private val _movie = MutableLiveData<Movie?>()
    val movie: LiveData<Movie?> = _movie

    private val _tvShow = MutableLiveData<TvShow?>()
    val tvShow: LiveData<TvShow?> = _tvShow

    private val _episodes = MutableLiveData<List<Episode>>()
    val episodes: LiveData<List<Episode>> = _episodes

    private val _cast = MutableLiveData<List<Cast>>()
    val cast: LiveData<List<Cast>> = _cast

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _isFavorite = MutableLiveData<Boolean>(false)
    val isFavorite: LiveData<Boolean> = _isFavorite

    private val _selectedSeasonNumber = MutableLiveData<Int>(1)
    val selectedSeasonNumber: LiveData<Int> = _selectedSeasonNumber

    private var contentId: Int = -1
    private var contentType: String = "movie"

    fun loadContent(id: Int, type: String) {
        contentId = id
        contentType = type
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            // Check if it's a favorite
            _isFavorite.value = favoriteDao.isFavorite(id)

            when (type) {
                "movie" -> loadMovie(id)
                "tv" -> loadTvShow(id)
            }
        }
    }

    private suspend fun loadMovie(id: Int) {
        when (val result = repository.getMovieDetail(id)) {
            is Result.Success -> {
                _movie.value = result.data
                _cast.value = result.data.credits?.cast?.take(15) ?: emptyList()
                _isLoading.value = false
            }
            is Result.Error -> {
                _errorMessage.value = result.message
                _isLoading.value = false
            }
            else -> {}
        }
    }

    private suspend fun loadTvShow(id: Int) {
        when (val result = repository.getTvShowDetail(id)) {
            is Result.Success -> {
                _tvShow.value = result.data
                _cast.value = result.data.credits?.cast?.take(15) ?: emptyList()
                _isLoading.value = false

                // Load first season by default
                val firstSeason = result.data.seasons?.firstOrNull { it.seasonNumber > 0 }
                firstSeason?.let {
                    loadSeason(id, it.seasonNumber)
                }
            }
            is Result.Error -> {
                _errorMessage.value = result.message
                _isLoading.value = false
            }
            else -> {}
        }
    }

    fun loadSeason(tvId: Int, seasonNumber: Int) {
        _selectedSeasonNumber.value = seasonNumber
        viewModelScope.launch {
            when (val result = repository.getSeasonDetail(tvId, seasonNumber)) {
                is Result.Success -> {
                    _episodes.value = result.data.episodes
                }
                is Result.Error -> {
                    _episodes.value = emptyList()
                }
                else -> {}
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val currentIsFavorite = favoriteDao.isFavorite(contentId)

            if (currentIsFavorite) {
                favoriteDao.deleteFavoriteById(contentId)
                _isFavorite.value = false
            } else {
                val entity = when (contentType) {
                    "movie" -> _movie.value?.let { movie ->
                        FavoriteEntity(
                            id = movie.id,
                            title = movie.title,
                            posterPath = movie.posterPath,
                            backdropPath = movie.backdropPath,
                            type = "movie",
                            year = movie.getReleaseYear(),
                            overview = movie.overview,
                            rating = movie.voteAverage
                        )
                    }
                    "tv" -> _tvShow.value?.let { show ->
                        FavoriteEntity(
                            id = show.id,
                            title = show.name,
                            posterPath = show.posterPath,
                            backdropPath = show.backdropPath,
                            type = "tv",
                            year = show.getFirstAirYear(),
                            overview = show.overview,
                            rating = show.voteAverage
                        )
                    }
                    else -> null
                }
                entity?.let {
                    favoriteDao.insertFavorite(it)
                    _isFavorite.value = true
                }
            }
        }
    }
}
