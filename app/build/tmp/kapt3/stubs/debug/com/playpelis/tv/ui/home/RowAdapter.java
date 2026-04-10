package com.playpelis.tv.ui.home;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0014\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/playpelis/tv/ui/home/RowAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/playpelis/tv/ui/home/RowAdapter$RowViewHolder;", "onItemClick", "Lkotlin/Function1;", "Lcom/playpelis/tv/data/model/ContentItem;", "", "(Lkotlin/jvm/functions/Function1;)V", "rows", "", "Lcom/playpelis/tv/ui/home/ContentRow;", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitRows", "newRows", "", "RowViewHolder", "app_debug"})
public final class RowAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.playpelis.tv.ui.home.RowAdapter.RowViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.playpelis.tv.data.model.ContentItem, kotlin.Unit> onItemClick = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.playpelis.tv.ui.home.ContentRow> rows = null;
    
    public RowAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.playpelis.tv.data.model.ContentItem, kotlin.Unit> onItemClick) {
        super();
    }
    
    public final void submitRows(@org.jetbrains.annotations.NotNull()
    java.util.List<com.playpelis.tv.ui.home.ContentRow> newRows) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.playpelis.tv.ui.home.RowAdapter.RowViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.playpelis.tv.ui.home.RowAdapter.RowViewHolder holder, int position) {
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/playpelis/tv/ui/home/RowAdapter$RowViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "onItemClick", "Lkotlin/Function1;", "Lcom/playpelis/tv/data/model/ContentItem;", "", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "cardAdapter", "Lcom/playpelis/tv/ui/home/ContentCardAdapter;", "rvRow", "Landroidx/recyclerview/widget/RecyclerView;", "tvRowTitle", "Landroid/widget/TextView;", "bind", "row", "Lcom/playpelis/tv/ui/home/ContentRow;", "app_debug"})
    public static final class RowViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.playpelis.tv.data.model.ContentItem, kotlin.Unit> onItemClick = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvRowTitle = null;
        @org.jetbrains.annotations.NotNull()
        private final androidx.recyclerview.widget.RecyclerView rvRow = null;
        @org.jetbrains.annotations.NotNull()
        private final com.playpelis.tv.ui.home.ContentCardAdapter cardAdapter = null;
        
        public RowViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.View itemView, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.playpelis.tv.data.model.ContentItem, kotlin.Unit> onItemClick) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.playpelis.tv.ui.home.ContentRow row) {
        }
    }
}