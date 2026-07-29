package defpackage;

import androidx.compose.foundation.lazy.layout.d;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGridSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridSemantics.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,65:1\n1223#2,6:66\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridSemantics.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt\n*L\n34#1:66,6\n*E\n"})
public final class bq8 {

    public static final class a implements on8 {
        public final /* synthetic */ fq8 a;

        public a(fq8 fq8Var) {
            this.a = fq8Var;
        }

        @Override // defpackage.on8
        @dza
        public e82 collectionInfo() {
            return new e82(-1, -1);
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
            return this.a.getLayoutInfo().getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(this.a.getLayoutInfo().mo3870getViewportSizeYbymL2g()) : xu7.m5248getWidthimpl(this.a.getLayoutInfo().mo3870getViewportSizeYbymL2g());
        }

        @Override // defpackage.on8
        @k1b
        public Object scrollToItem(int i, @dza uy2<? super u1h> uy2Var) {
            Object objScrollToItem$default = fq8.scrollToItem$default(this.a, i, 0, uy2Var, 2, null);
            return objScrollToItem$default == w08.getCOROUTINE_SUSPENDED() ? objScrollToItem$default : u1h.a;
        }
    }

    @dza
    @rk2
    public static final on8 rememberLazyStaggeredGridSemanticState(@dza fq8 fq8Var, boolean z, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1629354903, i, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridSemanticState (LazyStaggeredGridSemantics.kt:33)");
        }
        boolean zChanged = ((((i & 112) ^ 48) > 32 && jm2Var.changed(z)) || (i & 48) == 32) | jm2Var.changed(fq8Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(fq8Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        a aVar = (a) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return aVar;
    }
}
