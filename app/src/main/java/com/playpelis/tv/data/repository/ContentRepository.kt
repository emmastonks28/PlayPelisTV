package com.playpelis.tv.data.repository

import com.playpelis.tv.data.api.CreditsResponse
import com.playpelis.tv.data.api.MovieListResponse
import com.playpelis.tv.data.api.MultiSearchResponse
import com.playpelis.tv.data.api.TmdbService
import com.playpelis.tv.data.api.TrendingResponse
import com.playpelis.tv.data.api.TvShowListResponse
import com.playpelis.tv.data.model.Movie
import com.playpelis.tv.data.model.SeasonDetail
import com.playpelis.tv.data.model.TvShow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String, val exception: Exception? = null) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

class ContentRepository {

    private val api = TmdbService.api

    suspend fun getTrendingAll(): Result<TrendingResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getTrendingAll()
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getPopularMovies(): Result<MovieListResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getPopularMovies()
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getPopularTvShows(): Result<TvShowListResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getPopularTvShows()
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getUpcomingMovies(): Result<MovieListResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getUpcomingMovies()
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getTopRatedMovies(): Result<MovieListResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getTopRatedMovies()
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getTopRatedTvShows(): Result<TvShowListResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getTopRatedTvShows()
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getMovieDetail(movieId: Int): Result<Movie> = withContext(Dispatchers.IO) {
        try {
            val response = api.getMovieDetail(movieId)
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getTvShowDetail(tvId: Int): Result<TvShow> = withContext(Dispatchers.IO) {
        try {
            val response = api.getTvShowDetail(tvId)
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getSeasonDetail(tvId: Int, seasonNumber: Int): Result<SeasonDetail> = withContext(Dispatchers.IO) {
        try {
            val response = api.getSeasonDetail(tvId, seasonNumber)
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getMovieCredits(movieId: Int): Result<CreditsResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getMovieCredits(movieId)
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun getTvShowCredits(tvId: Int): Result<CreditsResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getTvShowCredits(tvId)
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }

    suspend fun searchMulti(query: String, page: Int = 1): Result<MultiSearchResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.searchMulti(query = query, page = page)
            if (response.isSuccessful) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Error ${response.code()}: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.localizedMessage}", e)
        }
    }
}
