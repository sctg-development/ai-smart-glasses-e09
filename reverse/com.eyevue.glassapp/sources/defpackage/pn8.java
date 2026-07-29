package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pn8 {

    public static final class a implements on8 {
        public final /* synthetic */ kvb a;
        public final /* synthetic */ boolean b;

        public a(kvb kvbVar, boolean z) {
            this.a = kvbVar;
            this.b = z;
        }

        @Override // defpackage.on8
        @dza
        public e82 collectionInfo() {
            return this.b ? new e82(this.a.getPageCount(), 1) : new e82(1, this.a.getPageCount());
        }

        @Override // defpackage.on8
        public int getContentPadding() {
            return this.a.getLayoutInfo().getBeforeContentPadding() + this.a.getLayoutInfo().getAfterContentPadding();
        }

        @Override // defpackage.on8
        public float getMaxScrollOffset() {
            return lvb.calculateNewMaxScrollOffset(this.a.getLayoutInfo(), this.a.getPageCount());
        }

        @Override // defpackage.on8
        public float getScrollOffset() {
            return evb.currentAbsoluteScrollOffset(this.a);
        }

        @Override // defpackage.on8
        public int getViewport() {
            return this.a.getLayoutInfo().getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(this.a.getLayoutInfo().mo793getViewportSizeYbymL2g()) : xu7.m5248getWidthimpl(this.a.getLayoutInfo().mo793getViewportSizeYbymL2g());
        }

        @Override // defpackage.on8
        @k1b
        public Object scrollToItem(int i, @dza uy2<? super u1h> uy2Var) {
            Object objScrollToPage$default = kvb.scrollToPage$default(this.a, i, 0.0f, uy2Var, 2, null);
            return objScrollToPage$default == w08.getCOROUTINE_SUSPENDED() ? objScrollToPage$default : u1h.a;
        }
    }

    @dza
    public static final on8 LazyLayoutSemanticState(@dza kvb kvbVar, boolean z) {
        return new a(kvbVar, z);
    }
}
