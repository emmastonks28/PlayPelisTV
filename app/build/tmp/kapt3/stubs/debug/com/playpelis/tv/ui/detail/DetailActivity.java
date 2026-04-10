package com.playpelis.tv.ui.detail;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005\u00a2\u0006\u0002\u0010\u0002J%\u0010\u0017\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0002\u00a2\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\nH\u0002J\b\u0010$\u001a\u00020\u001cH\u0002J \u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\n2\u0006\u0010\'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006*"}, d2 = {"Lcom/playpelis/tv/ui/detail/DetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/playpelis/tv/databinding/ActivityDetailBinding;", "castAdapter", "Lcom/playpelis/tv/ui/detail/CastAdapter;", "contentId", "", "contentOriginalTitle", "", "contentTitle", "contentType", "episodesAdapter", "Lcom/playpelis/tv/ui/detail/EpisodesAdapter;", "seasonAdapter", "Lcom/playpelis/tv/ui/detail/SeasonChipAdapter;", "viewModel", "Lcom/playpelis/tv/ui/detail/DetailViewModel;", "getViewModel", "()Lcom/playpelis/tv/ui/detail/DetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "buildStreamUrl", "season", "episode", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "observeViewModel", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onEpisodeClick", "Lcom/playpelis/tv/data/model/Episode;", "openYouTube", "url", "setupUI", "startPlayer", "title", "subtitle", "streamUrl", "Companion", "app_debug"})
public final class DetailActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.playpelis.tv.databinding.ActivityDetailBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private com.playpelis.tv.ui.detail.CastAdapter castAdapter;
    private com.playpelis.tv.ui.detail.EpisodesAdapter episodesAdapter;
    private com.playpelis.tv.ui.detail.SeasonChipAdapter seasonAdapter;
    private int contentId = -1;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String contentType = "movie";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String contentTitle = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String contentOriginalTitle = "";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CONTENT_TYPE = "content_type";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CONTENT_ID = "content_id";
    @org.jetbrains.annotations.NotNull()
    public static final com.playpelis.tv.ui.detail.DetailActivity.Companion Companion = null;
    
    public DetailActivity() {
        super();
    }
    
    private final com.playpelis.tv.ui.detail.DetailViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupUI() {
    }
    
    private final void observeViewModel() {
    }
    
    private final void onEpisodeClick(com.playpelis.tv.data.model.Episode episode) {
    }
    
    private final void startPlayer(java.lang.String title, java.lang.String subtitle, java.lang.String streamUrl) {
    }
    
    private final java.lang.String buildStreamUrl(java.lang.Integer season, java.lang.Integer episode) {
        return null;
    }
    
    private final void openYouTube(java.lang.String url) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/playpelis/tv/ui/detail/DetailActivity$Companion;", "", "()V", "EXTRA_CONTENT_ID", "", "EXTRA_CONTENT_TYPE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}