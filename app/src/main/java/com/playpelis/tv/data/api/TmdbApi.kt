package com.playpelis.tv.data.api

import com.playpelis.tv.data.model.Movie
import com.playpelis.tv.data.model.SeasonDetail
import com.playpelis.tv.data.model.TvShow
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {

    // Trending
    @GET("trending/all/week")
    suspend fun getTrendingAll(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<TrendingResponse>

    @GET("trending/movie/week")
    suspend fun getTrendingMovies(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<TrendingResponse>

    @GET("trending/tv/week")
    suspend fun getTrendingTv(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<TrendingResponse>

    // Popular
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<MovieListResponse>

    @GET("tv/popular")
    suspend fun getPopularTvShows(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<TvShowListResponse>

    // Upcoming & Top Rated
    @GET("movie/upcoming")
    suspend fun getUpcomingMovies(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1,
        @Query("region") region: String = "ES"
    ): Response<MovieListResponse>

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<MovieListResponse>

    @GET("tv/top_rated")
    suspend fun getTopRatedTvShows(
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<TvShowListResponse>

    // Movie detail
    @GET("movie/{movie_id}")
    suspend fun getMovieDetail(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "es-ES",
        @Query("append_to_response") appendToResponse: String = "videos,credits"
    ): Response<Movie>

    // TV Show detail
    @GET("tv/{tv_id}")
    suspend fun getTvShowDetail(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "es-ES",
        @Query("append_to_response") appendToResponse: String = "videos,credits"
    ): Response<TvShow>

    // Season detail (with episodes)
    @GET("tv/{tv_id}/season/{season_number}")
    suspend fun getSeasonDetail(
        @Path("tv_id") tvId: Int,
        @Path("season_number") seasonNumber: Int,
        @Query("language") language: String = "es-ES"
    ): Response<SeasonDetail>

    // Credits
    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCredits(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "es-ES"
    ): Response<CreditsResponse>

    @GET("tv/{tv_id}/credits")
    suspend fun getTvShowCredits(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "es-ES"
    ): Response<CreditsResponse>

    // Search
    @GET("search/multi")
    suspend fun searchMulti(
        @Query("query") query: String,
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1,
        @Query("include_adult") includeAdult: Boolean = false
    ): Response<MultiSearchResponse>

    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<MovieListResponse>

    @GET("search/tv")
    suspend fun searchTvShows(
        @Query("query") query: String,
        @Query("language") language: String = "es-ES",
        @Query("page") page: Int = 1
    ): Response<TvShowListResponse>

    // Discover
    @GET("discover/movie")
    suspend fun discoverMovies(
        @Query("language") language: String = "es-ES",
        @Query("sort_by") sortBy: String = "popularity.desc",
        @Query("with_genres") genres: String? = null,
        @Query("page") page: Int = 1
    ): Response<MovieListResponse>
}
