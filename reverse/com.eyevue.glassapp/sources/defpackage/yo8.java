package defpackage;

import androidx.compose.foundation.lazy.layout.d;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazySemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySemantics.kt\nandroidx/compose/foundation/lazy/grid/LazySemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,66:1\n1223#2,6:67\n*S KotlinDebug\n*F\n+ 1 LazySemantics.kt\nandroidx/compose/foundation/lazy/grid/LazySemanticsKt\n*L\n34#1:67,6\n*E\n"})
public final class yo8 {

    public static final class a implements on8 {
        public final /* synthetic */ fm8 a;

        public a(fm8 fm8Var) {
            this.a = fm8Var;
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
            return this.a.getLayoutInfo().getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(this.a.getLayoutInfo().mo2919getViewportSizeYbymL2g()) : xu7.m5248getWidthimpl(this.a.getLayoutInfo().mo2919getViewportSizeYbymL2g());
        }

        @Override // defpackage.on8
        @k1b
        public Object scrollToItem(int i, @dza uy2<? super u1h> uy2Var) {
            Object objScrollToItem$default = fm8.scrollToItem$default(this.a, i, 0, uy2Var, 2, null);
            return objScrollToItem$default == w08.getCOROUTINE_SUSPENDED() ? objScrollToItem$default : u1h.a;
        }
    }

    @dza
    @rk2
    public static final on8 rememberLazyGridSemanticState(@dza fm8 fm8Var, boolean z, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1247008005, i, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridSemanticState (LazySemantics.kt:33)");
        }
        boolean z2 = ((((i & 14) ^ 6) > 4 && jm2Var.changed(fm8Var)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(z)) || (i & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(fm8Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        a aVar = (a) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return aVar;
    }
}
