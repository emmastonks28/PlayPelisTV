package com.playpelis.tv.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00062\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010$R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/playpelis/tv/data/repository/ContentRepository;", "", "()V", "api", "Lcom/playpelis/tv/data/api/TmdbApi;", "getMovieCredits", "Lcom/playpelis/tv/data/repository/Result;", "Lcom/playpelis/tv/data/api/CreditsResponse;", "movieId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMovieDetail", "Lcom/playpelis/tv/data/model/Movie;", "getPopularMovies", "Lcom/playpelis/tv/data/api/MovieListResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPopularTvShows", "Lcom/playpelis/tv/data/api/TvShowListResponse;", "getSeasonDetail", "Lcom/playpelis/tv/data/model/SeasonDetail;", "tvId", "seasonNumber", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTopRatedMovies", "getTopRatedTvShows", "getTrendingAll", "Lcom/playpelis/tv/data/api/TrendingResponse;", "getTvShowCredits", "getTvShowDetail", "Lcom/playpelis/tv/data/model/TvShow;", "getUpcomingMovies", "searchMulti", "Lcom/playpelis/tv/data/api/MultiSearchResponse;", "query", "", "page", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ContentRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.playpelis.tv.data.api.TmdbApi api = null;
    
    public ContentRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTrendingAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.TrendingResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPopularMovies(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.MovieListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPopularTvShows(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.TvShowListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUpcomingMovies(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.MovieListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTopRatedMovies(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.MovieListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTopRatedTvShows(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.TvShowListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMovieDetail(int movieId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.model.Movie>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTvShowDetail(int tvId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.model.TvShow>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSeasonDetail(int tvId, int seasonNumber, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.model.SeasonDetail>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMovieCredits(int movieId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.CreditsResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTvShowCredits(int tvId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.CreditsResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchMulti(@org.jetbrains.annotations.NotNull()
    java.lang.String query, int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.playpelis.tv.data.repository.Result<com.playpelis.tv.data.api.MultiSearchResponse>> $completion) {
        return null;
    }
}