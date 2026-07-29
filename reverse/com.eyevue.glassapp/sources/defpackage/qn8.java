package defpackage;

import androidx.compose.foundation.lazy.layout.d;

/* JADX INFO: loaded from: classes.dex */
public final class qn8 {

    public static final class a implements on8 {
        public final /* synthetic */ ro8 a;
        public final /* synthetic */ boolean b;

        public a(ro8 ro8Var, boolean z) {
            this.a = ro8Var;
            this.b = z;
        }

        @Override // defpackage.on8
        @dza
        public e82 collectionInfo() {
            return this.b ? new e82(-1, 1) : new e82(1, -1);
        }

        @Override // defpackage.on8
        public int getContentPadding() {
            return this.a.getLayoutInfo().getBeforeContentPadding() + this.a.getLayoutInfo().getAfterContentPadding();
        }

        @Override // defpackage.on8
        public float getMaxScrollOffset() {
            return d.estimatedLazyMaxScrollOffset(this.a.getFirstVisibleItemIndex(), this.a.getFirstVisibleItemScrollOffset(), this.a.getCanScrollForward());
        }

        @Override // defpackage.on8
        public float getScrollOffset() {
            return d.estimatedLazyScrollOffset(this.a.getFirstVisibleItemIndex(), this.a.getFirstVisibleItemScrollOffset());
        }

        @Override // defpackage.on8
        public int getViewport() {
            return this.a.getLayoutInfo().getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(this.a.getLayoutInfo().mo1460getViewportSizeYbymL2g()) : xu7.m5248getWidthimpl(this.a.getLayoutInfo().mo1460getViewportSizeYbymL2g());
        }

        @Override // defpackage.on8
        @k1b
        public Object scrollToItem(int i, @dza uy2<? super u1h> uy2Var) {
            Object objScrollToItem$default = ro8.scrollToItem$default(this.a, i, 0, uy2Var, 2, null);
            return objScrollToItem$default == w08.getCOROUTINE_SUSPENDED() ? objScrollToItem$default : u1h.a;
        }
    }

    @dza
    public static final on8 LazyLayoutSemanticState(@dza ro8 ro8Var, boolean z) {
        return new a(ro8Var, z);
    }
}
