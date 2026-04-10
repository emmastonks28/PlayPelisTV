package com.playpelis.tv.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u000e\u001a\u00020\n2\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ2\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u000e\u001a\u00020\n2\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0012\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0013J(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J2\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J(\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0015J(\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ2\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0012\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0013J2\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\'\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010(J2\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010*\u001a\u00020\u00062\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010+J<\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010*\u001a\u00020\u00062\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010.\u001a\u00020/H\u00a7@\u00a2\u0006\u0002\u00100J2\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010*\u001a\u00020\u00062\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010+\u00a8\u00062"}, d2 = {"Lcom/playpelis/tv/data/api/TmdbApi;", "", "discoverMovies", "Lretrofit2/Response;", "Lcom/playpelis/tv/data/api/MovieListResponse;", "language", "", "sortBy", "genres", "page", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMovieCredits", "Lcom/playpelis/tv/data/api/CreditsResponse;", "movieId", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMovieDetail", "Lcom/playpelis/tv/data/model/Movie;", "appendToResponse", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPopularMovies", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPopularTvShows", "Lcom/playpelis/tv/data/api/TvShowListResponse;", "getSeasonDetail", "Lcom/playpelis/tv/data/model/SeasonDetail;", "tvId", "seasonNumber", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTopRatedMovies", "getTopRatedTvShows", "getTrendingAll", "Lcom/playpelis/tv/data/api/TrendingResponse;", "getTrendingMovies", "getTrendingTv", "getTvShowCredits", "getTvShowDetail", "Lcom/playpelis/tv/data/model/TvShow;", "getUpcomingMovies", "region", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchMovies", "query", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchMulti", "Lcom/playpelis/tv/data/api/MultiSearchResponse;", "includeAdult", "", "(Ljava/lang/String;Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchTvShows", "app_debug"})
public abstract interface TmdbApi {
    
    @retrofit2.http.GET(value = "trending/all/week")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTrendingAll(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.TrendingResponse>> $completion);
    
    @retrofit2.http.GET(value = "trending/movie/week")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTrendingMovies(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.TrendingResponse>> $completion);
    
    @retrofit2.http.GET(value = "trending/tv/week")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTrendingTv(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.TrendingResponse>> $completion);
    
    @retrofit2.http.GET(value = "movie/popular")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPopularMovies(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.MovieListResponse>> $completion);
    
    @retrofit2.http.GET(value = "tv/popular")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPopularTvShows(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.TvShowListResponse>> $completion);
    
    @retrofit2.http.GET(value = "movie/upcoming")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUpcomingMovies(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @retrofit2.http.Query(value = "region")
    @org.jetbrains.annotations.NotNull()
    java.lang.String region, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.MovieListResponse>> $completion);
    
    @retrofit2.http.GET(value = "movie/top_rated")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTopRatedMovies(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.MovieListResponse>> $completion);
    
    @retrofit2.http.GET(value = "tv/top_rated")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTopRatedTvShows(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.TvShowListResponse>> $completion);
    
    @retrofit2.http.GET(value = "movie/{movie_id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMovieDetail(@retrofit2.http.Path(value = "movie_id")
    int movieId, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "append_to_response")
    @org.jetbrains.annotations.NotNull()
    java.lang.String appendToResponse, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.model.Movie>> $completion);
    
    @retrofit2.http.GET(value = "tv/{tv_id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTvShowDetail(@retrofit2.http.Path(value = "tv_id")
    int tvId, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "append_to_response")
    @org.jetbrains.annotations.NotNull()
    java.lang.String appendToResponse, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.model.TvShow>> $completion);
    
    @retrofit2.http.GET(value = "tv/{tv_id}/season/{season_number}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSeasonDetail(@retrofit2.http.Path(value = "tv_id")
    int tvId, @retrofit2.http.Path(value = "season_number")
    int seasonNumber, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.model.SeasonDetail>> $completion);
    
    @retrofit2.http.GET(value = "movie/{movie_id}/credits")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMovieCredits(@retrofit2.http.Path(value = "movie_id")
    int movieId, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.CreditsResponse>> $completion);
    
    @retrofit2.http.GET(value = "tv/{tv_id}/credits")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTvShowCredits(@retrofit2.http.Path(value = "tv_id")
    int tvId, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.CreditsResponse>> $completion);
    
    @retrofit2.http.GET(value = "search/multi")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchMulti(@retrofit2.http.Query(value = "query")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @retrofit2.http.Query(value = "include_adult")
    boolean includeAdult, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.MultiSearchResponse>> $completion);
    
    @retrofit2.http.GET(value = "search/movie")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchMovies(@retrofit2.http.Query(value = "query")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.MovieListResponse>> $completion);
    
    @retrofit2.http.GET(value = "search/tv")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchTvShows(@retrofit2.http.Query(value = "query")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.TvShowListResponse>> $completion);
    
    @retrofit2.http.GET(value = "discover/movie")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object discoverMovies(@retrofit2.http.Query(value = "language")
    @org.jetbrains.annotations.NotNull()
    java.lang.String language, @retrofit2.http.Query(value = "sort_by")
    @org.jetbrains.annotations.NotNull()
    java.lang.String sortBy, @retrofit2.http.Query(value = "with_genres")
    @org.jetbrains.annotations.Nullable()
    java.lang.String genres, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.playpelis.tv.data.api.MovieListResponse>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}