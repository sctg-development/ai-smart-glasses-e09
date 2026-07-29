package defpackage;

import androidx.mediarouter.media.j;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,961:1\n868#1,4:968\n1223#2,6:962\n148#3:972\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n895#1:968,4\n88#1:962,6\n828#1:972\n*E\n"})
public final class lvb {
    public static final int b = 3;
    public static final int c = 1;
    public static final float a = yf4.m5426constructorimpl(56);

    @dza
    public static final avb d = new avb(t82.emptyList(), 0, 0, 0, xqb.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, d6f.c.a, new a(), false, null, null, s13.CoroutineScope(tr4.a), 393216, null);

    @dza
    public static final b e = new b();

    public static final class a implements jy9 {
        public final int a;
        public final int b;

        @dza
        public final Map<pm, Integer> c = pg9.emptyMap();

        public static /* synthetic */ void getAlignmentLines$annotations() {
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.c;
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.b;
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
        }
    }

    public static final class b implements cz3 {
        public final float a = 1.0f;
        public final float b = 1.0f;

        @Override // defpackage.cz3
        public float getDensity() {
            return this.a;
        }

        @Override // defpackage.ld6
        public float getFontScale() {
            return this.b;
        }
    }

    @p9f({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt$animateScrollToPage$2\n+ 2 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n1#1,961:1\n868#2,4:962\n868#2,4:966\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt$animateScrollToPage$2\n*L\n938#1:962,4\n951#1:966,4\n*E\n"})
    @si3(c = "androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2", f = "PagerState.kt", i = {}, l = {953}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<c9e, Integer, u1h> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ om8 e;
        public final /* synthetic */ float f;
        public final /* synthetic */ my<Float> m;

        @p9f({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt$animateScrollToPage$2$3\n+ 2 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n1#1,961:1\n868#2,4:962\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt$animateScrollToPage$2$3\n*L\n956#1:962,4\n*E\n"})
        public static final class a extends ah8 implements wm6<Float, Float, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ c9e b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.e eVar, c9e c9eVar) {
                super(2);
                this.a = eVar;
                this.b = c9eVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return u1h.a;
            }

            public final void invoke(float f, float f2) {
                this.a.a += this.b.scrollBy(f - this.a.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(wm6<? super c9e, ? super Integer, u1h> wm6Var, int i, om8 om8Var, float f, my<Float> myVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = i;
            this.e = om8Var;
            this.f = f;
            this.m = myVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, this.e, this.f, this.m, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                c9e c9eVar = (c9e) this.b;
                this.c.invoke(c9eVar, fb1.boxInt(this.d));
                boolean z = this.d > this.e.getFirstVisibleItemIndex();
                int lastVisibleItemIndex = (this.e.getLastVisibleItemIndex() - this.e.getFirstVisibleItemIndex()) + 1;
                if (((z && this.d > this.e.getLastVisibleItemIndex()) || (!z && this.d < this.e.getFirstVisibleItemIndex())) && Math.abs(this.d - this.e.getFirstVisibleItemIndex()) >= 3) {
                    this.e.snapToItem(c9eVar, z ? y6d.coerceAtLeast(this.d - lastVisibleItemIndex, this.e.getFirstVisibleItemIndex()) : y6d.coerceAtMost(this.d + lastVisibleItemIndex, this.e.getFirstVisibleItemIndex()), 0);
                }
                float fCalculateDistanceTo = this.e.calculateDistanceTo(this.d) + this.f;
                gdd.e eVar = new gdd.e();
                my<Float> myVar = this.m;
                a aVar = new a(eVar, c9eVar);
                this.a = 1;
                if (vrf.animate$default(0.0f, fCalculateDistanceTo, 0.0f, myVar, aVar, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class d extends ah8 implements dm6<tr3> {
        public final /* synthetic */ int a;
        public final /* synthetic */ float b;
        public final /* synthetic */ dm6<Integer> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, float f, dm6<Integer> dm6Var) {
            super(0);
            this.a = i;
            this.b = f;
            this.c = dm6Var;
        }

        @Override // defpackage.dm6
        @dza
        public final tr3 invoke() {
            return new tr3(this.a, this.b, this.c);
        }
    }

    @dza
    public static final kvb PagerState(int i, @it5(from = -0.5d, to = 0.5d) float f, @dza dm6<Integer> dm6Var) {
        return new tr3(i, f, dm6Var);
    }

    public static /* synthetic */ kvb PagerState$default(int i, float f, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        return PagerState(i, f, dm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object animateScrollToPage(om8 om8Var, int i, float f, my<Float> myVar, wm6<? super c9e, ? super Integer, u1h> wm6Var, uy2<? super u1h> uy2Var) {
        Object objScroll = om8Var.scroll(new c(wm6Var, i, om8Var, f, myVar, null), uy2Var);
        return objScroll == w08.getCOROUTINE_SUSPENDED() ? objScroll : u1h.a;
    }

    @k1b
    public static final Object animateToNextPage(@dza kvb kvbVar, @dza uy2<? super u1h> uy2Var) {
        Object objAnimateScrollToPage$default;
        return (kvbVar.getCurrentPage() + 1 >= kvbVar.getPageCount() || (objAnimateScrollToPage$default = kvb.animateScrollToPage$default(kvbVar, kvbVar.getCurrentPage() + 1, 0.0f, null, uy2Var, 6, null)) != w08.getCOROUTINE_SUSPENDED()) ? u1h.a : objAnimateScrollToPage$default;
    }

    @k1b
    public static final Object animateToPreviousPage(@dza kvb kvbVar, @dza uy2<? super u1h> uy2Var) {
        Object objAnimateScrollToPage$default;
        return (kvbVar.getCurrentPage() + (-1) < 0 || (objAnimateScrollToPage$default = kvb.animateScrollToPage$default(kvbVar, kvbVar.getCurrentPage() + (-1), 0.0f, null, uy2Var, 6, null)) != w08.getCOROUTINE_SUSPENDED()) ? u1h.a : objAnimateScrollToPage$default;
    }

    public static final long calculateNewMaxScrollOffset(@dza tub tubVar, int i) {
        long pageSpacing = (((long) i) * ((long) (tubVar.getPageSpacing() + tubVar.getPageSize()))) + ((long) tubVar.getBeforeContentPadding()) + ((long) tubVar.getAfterContentPadding());
        int iM5248getWidthimpl = tubVar.getOrientation() == xqb.Horizontal ? xu7.m5248getWidthimpl(tubVar.mo793getViewportSizeYbymL2g()) : xu7.m5247getHeightimpl(tubVar.mo793getViewportSizeYbymL2g());
        return y6d.coerceAtLeast(pageSpacing - ((long) (iM5248getWidthimpl - y6d.coerceIn(tubVar.getSnapPosition().position(iM5248getWidthimpl, tubVar.getPageSize(), tubVar.getBeforeContentPadding(), tubVar.getAfterContentPadding(), i - 1, i), 0, iM5248getWidthimpl))), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long calculateNewMinScrollOffset(avb avbVar, int i) {
        int iM5248getWidthimpl = avbVar.getOrientation() == xqb.Horizontal ? xu7.m5248getWidthimpl(avbVar.mo793getViewportSizeYbymL2g()) : xu7.m5247getHeightimpl(avbVar.mo793getViewportSizeYbymL2g());
        return y6d.coerceIn(avbVar.getSnapPosition().position(iM5248getWidthimpl, avbVar.getPageSize(), avbVar.getBeforeContentPadding(), avbVar.getAfterContentPadding(), 0, i), 0, iM5248getWidthimpl);
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    public static final float getDefaultPositionThreshold() {
        return a;
    }

    @dza
    public static final avb getEmptyLayoutInfo() {
        return d;
    }

    @dza
    @rk2
    public static final kvb rememberPagerState(int i, @it5(from = -0.5d, to = 0.5d) float f, @dza dm6<Integer> dm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            f = 0.0f;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1210768637, i2, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:86)");
        }
        Object[] objArr = new Object[0];
        o3e<tr3, ?> saver = tr3.M.getSaver();
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(i)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(f)) || (i2 & 48) == 32) | ((((i2 & j.b) ^ 384) > 256 && jm2Var.changed(dm6Var)) || (i2 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new d(i, f, dm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        tr3 tr3Var = (tr3) egd.rememberSaveable(objArr, (o3e) saver, (String) null, (dm6) objRememberedValue, jm2Var, 0, 4);
        tr3Var.getPageCountState().setValue(dm6Var);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return tr3Var;
    }
}
