package com.playpelis.tv;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0016"}, d2 = {"Lcom/playpelis/tv/App;", "Landroid/app/Application;", "()V", "contentRepository", "Lcom/playpelis/tv/data/repository/ContentRepository;", "getContentRepository", "()Lcom/playpelis/tv/data/repository/ContentRepository;", "contentRepository$delegate", "Lkotlin/Lazy;", "database", "Lcom/playpelis/tv/data/local/AppDatabase;", "getDatabase", "()Lcom/playpelis/tv/data/local/AppDatabase;", "database$delegate", "playerRepository", "Lcom/playpelis/tv/data/repository/PlayerRepository;", "getPlayerRepository", "()Lcom/playpelis/tv/data/repository/PlayerRepository;", "playerRepository$delegate", "onCreate", "", "Companion", "app_debug"})
public final class App extends android.app.Application {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy database$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy contentRepository$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy playerRepository$delegate = null;
    private static com.playpelis.tv.App instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.playpelis.tv.App.Companion Companion = null;
    
    public App() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.playpelis.tv.data.local.AppDatabase getDatabase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.playpelis.tv.data.repository.ContentRepository getContentRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.playpelis.tv.data.repository.PlayerRepository getPlayerRepository() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/playpelis/tv/App$Companion;", "", "()V", "<set-?>", "Lcom/playpelis/tv/App;", "instance", "getInstance", "()Lcom/playpelis/tv/App;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.playpelis.tv.App getInstance() {
            return null;
        }
    }
}