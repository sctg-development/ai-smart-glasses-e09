package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,673:1\n81#2:674\n81#2:675\n107#2,2:676\n81#2:678\n107#2,2:679\n26#3:681\n1#4:682\n602#5,8:683\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n*L\n292#1:674\n398#1:675\n398#1:676,2\n400#1:678\n400#1:679,2\n430#1:681\n572#1:683,8\n*E\n"})
@edf
public final class ro8 implements h9e {
    public static final int z = 0;

    @dza
    public final ko8 a;
    public boolean b;

    @k1b
    public fo8 c;

    @dza
    public final no8 d;

    @dza
    public final sn8 e;

    @dza
    public final jqa<fo8> f;

    @dza
    public final voa g;
    public float h;

    @dza
    public final h9e i;
    public int j;
    public boolean k;

    @k1b
    public zfd l;

    @dza
    public final agd m;

    @dza
    public final il0 n;

    @dza
    public final LazyLayoutItemAnimator<go8> o;

    @dza
    public final qm8 p;

    @dza
    public final nn8 q;

    @dza
    public final jo8 r;

    @dza
    public final mn8 s;

    @dza
    public final jqa<u1h> t;

    @dza
    public final jqa u;

    @dza
    public final jqa v;

    @dza
    public final jqa<u1h> w;

    @dza
    public oy<Float, sy> x;

    @dza
    public static final c y = new c(null);

    @dza
    public static final o3e<ro8, ?> A = sw8.listSaver(a.a, b.a);

    public static final class a extends ah8 implements wm6<q3e, ro8, List<? extends Integer>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final List<Integer> invoke(@dza q3e q3eVar, @dza ro8 ro8Var) {
            return t82.listOf((Object[]) new Integer[]{Integer.valueOf(ro8Var.getFirstVisibleItemIndex()), Integer.valueOf(ro8Var.getFirstVisibleItemScrollOffset())});
        }
    }

    public static final class b extends ah8 implements gm6<List<? extends Integer>, ro8> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ ro8 invoke(List<? extends Integer> list) {
            return invoke2((List<Integer>) list);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final ro8 invoke2(@dza List<Integer> list) {
            return new ro8(list.get(0).intValue(), list.get(1).intValue());
        }
    }

    public static final class c {

        public static final class a extends ah8 implements wm6<q3e, ro8, List<? extends Integer>> {
            public static final a a = new a();

            public a() {
                super(2);
            }

            @Override // defpackage.wm6
            @dza
            public final List<Integer> invoke(@dza q3e q3eVar, @dza ro8 ro8Var) {
                return t82.listOf((Object[]) new Integer[]{Integer.valueOf(ro8Var.getFirstVisibleItemIndex()), Integer.valueOf(ro8Var.getFirstVisibleItemScrollOffset())});
            }
        }

        public static final class b extends ah8 implements gm6<List<? extends Integer>, ro8> {
            public final /* synthetic */ ko8 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ko8 ko8Var) {
                super(1);
                this.a = ko8Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ ro8 invoke(List<? extends Integer> list) {
                return invoke2((List<Integer>) list);
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final ro8 invoke2(@dza List<Integer> list) {
                return new ro8(list.get(0).intValue(), list.get(1).intValue(), this.a);
            }
        }

        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<ro8, ?> getSaver() {
            return ro8.A;
        }

        @dza
        @u55
        public final o3e<ro8, ?> saver$foundation_release(@dza ko8 ko8Var) {
            return sw8.listSaver(a.a, new b(ko8Var));
        }

        private c() {
        }
    }

    @p9f({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchScope$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,673:1\n602#2,8:674\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchScope$1\n*L\n282#1:674,8\n*E\n"})
    public static final class d implements jo8 {
        public d() {
        }

        @Override // defpackage.jo8
        @dza
        public nn8.b schedulePrefetch(int i) {
            j6f.a aVar = j6f.e;
            ro8 ro8Var = ro8.this;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                return ro8.this.getPrefetchState$foundation_release().m3434schedulePrefetch0kLqBqw(i, ((fo8) ro8Var.f.getValue()).m1847getChildConstraintsmsEJaDk());
            } finally {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            }
        }
    }

    @p9f({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchState$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,673:1\n602#2,8:674\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchState$1\n*L\n272#1:674,8\n*E\n"})
    public static final class e extends ah8 implements gm6<mta, u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(1);
            this.b = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(mta mtaVar) {
            invoke2(mtaVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza mta mtaVar) {
            ko8 ko8Var = ro8.this.a;
            int i = this.b;
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            aVar.restoreNonObservable(currentThreadSnapshot, aVar.makeCurrentNonObservable(currentThreadSnapshot), currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null);
            ko8Var.onNestedPrefetch(mtaVar, i);
        }
    }

    public static final class f implements agd {
        public f() {
        }

        @Override // defpackage.agd
        public void onRemeasurementAvailable(@dza zfd zfdVar) {
            ro8.this.l = zfdVar;
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1", f = "LazyListState.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        @si3(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1$1", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
            public int a;

            public a(uy2<? super a> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return u1h.a;
            }
        }

        public g(uy2<? super g> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return ro8.this.new g(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ro8 ro8Var = ro8.this;
                a aVar = new a(null);
                this.a = 1;
                if (h9e.scroll$default(ro8Var, null, aVar, this, 1, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.LazyListState", f = "LazyListState.kt", i = {0, 0, 0}, l = {388, 389}, m = "scroll", n = {"this", "scrollPriority", "block"}, s = {"L$0", "L$1", "L$2"})
    public static final class h extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public h(uy2<? super h> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return ro8.this.scroll(null, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, int i2, uy2<? super i> uy2Var) {
            super(2, uy2Var);
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return ro8.this.new i(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((i) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            ro8.this.snapToItemIndexInternal$foundation_release(this.c, this.d, true);
            return u1h.a;
        }
    }

    public static final class j extends ah8 implements gm6<Float, Float> {
        public j() {
            super(1);
        }

        @dza
        public final Float invoke(float f) {
            return Float.valueOf(-ro8.this.onScroll$foundation_release(-f));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$1", f = "LazyListState.kt", i = {}, l = {578}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public k(uy2<? super k> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return ro8.this.new k(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((k) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                oy oyVar = ro8.this.x;
                Float fBoxFloat = fb1.boxFloat(0.0f);
                pcf pcfVarSpring$default = ny.spring$default(0.0f, 400.0f, fb1.boxFloat(0.5f), 1, null);
                this.a = 1;
                if (vrf.animateTo$default(oyVar, fBoxFloat, pcfVarSpring$default, true, null, this, 8, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$2", f = "LazyListState.kt", i = {}, l = {587}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public l(uy2<? super l> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return ro8.this.new l(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((l) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                oy oyVar = ro8.this.x;
                Float fBoxFloat = fb1.boxFloat(0.0f);
                pcf pcfVarSpring$default = ny.spring$default(0.0f, 400.0f, fb1.boxFloat(0.5f), 1, null);
                this.a = 1;
                if (vrf.animateTo$default(oyVar, fBoxFloat, pcfVarSpring$default, true, null, this, 8, null) == coroutine_suspended) {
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

    @u55
    public ro8() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ Object animateScrollToItem$default(ro8 ro8Var, int i2, int i3, uy2 uy2Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return ro8Var.animateScrollToItem(i2, i3, uy2Var);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(ro8 ro8Var, fo8 fo8Var, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z3 = false;
        }
        ro8Var.applyMeasureResult$foundation_release(fo8Var, z2, z3);
    }

    private final void notifyPrefetchOnScroll(float f2, do8 do8Var) {
        if (this.k) {
            this.a.onScroll(this.r, f2, do8Var);
        }
    }

    public static /* synthetic */ void requestScrollToItem$default(ro8 ro8Var, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        ro8Var.requestScrollToItem(i2, i3);
    }

    public static /* synthetic */ Object scrollToItem$default(ro8 ro8Var, int i2, int i3, uy2 uy2Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return ro8Var.scrollToItem(i2, i3, uy2Var);
    }

    private void setCanScrollBackward(boolean z2) {
        this.v.setValue(Boolean.valueOf(z2));
    }

    private void setCanScrollForward(boolean z2) {
        this.u.setValue(Boolean.valueOf(z2));
    }

    private final void updateScrollDeltaForPostLookahead(float f2, cz3 cz3Var, r13 r13Var) {
        if (f2 <= cz3Var.mo648toPx0680j_4(so8.a)) {
            return;
        }
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            float fFloatValue = this.x.getValue().floatValue();
            if (this.x.isRunning()) {
                this.x = py.copy$default((oy) this.x, fFloatValue - f2, 0.0f, 0L, 0L, false, 30, (Object) null);
                of1.launch$default(r13Var, null, null, new k(null), 3, null);
            } else {
                this.x = new oy<>(ibh.getVectorConverter(ns5.a), Float.valueOf(-f2), null, 0L, 0L, false, 60, null);
                of1.launch$default(r13Var, null, null, new l(null), 3, null);
            }
        } finally {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
        }
    }

    @k1b
    public final Object animateScrollToItem(@nu7(from = 0) int i2, int i3, @dza uy2<? super u1h> uy2Var) {
        Object objAnimateScrollToItem = nk8.animateScrollToItem(this.e, i2, i3, 100, getDensity$foundation_release(), uy2Var);
        return objAnimateScrollToItem == w08.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem : u1h.a;
    }

    public final void applyMeasureResult$foundation_release(@dza fo8 fo8Var, boolean z2, boolean z3) {
        if (!z2 && this.b) {
            this.c = fo8Var;
            return;
        }
        if (z2) {
            this.b = true;
        }
        setCanScrollBackward(fo8Var.getCanScrollBackward());
        setCanScrollForward(fo8Var.getCanScrollForward());
        this.h -= fo8Var.getConsumedScroll();
        this.f.setValue(fo8Var);
        if (z3) {
            this.d.updateScrollOffset(fo8Var.getFirstVisibleItemScrollOffset());
        } else {
            this.d.updateFromMeasureResult(fo8Var);
            if (this.k) {
                this.a.onVisibleItemsUpdated(this.r, fo8Var);
            }
        }
        if (z2) {
            updateScrollDeltaForPostLookahead(fo8Var.getScrollBackAmount(), fo8Var.getDensity(), fo8Var.getCoroutineScope());
        }
        this.j++;
    }

    @Override // defpackage.h9e
    public float dispatchRawDelta(float f2) {
        return this.i.dispatchRawDelta(f2);
    }

    @dza
    public final il0 getAwaitLayoutModifier$foundation_release() {
        return this.n;
    }

    @dza
    public final qm8 getBeyondBoundsInfo$foundation_release() {
        return this.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public boolean getCanScrollBackward() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public boolean getCanScrollForward() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @dza
    public final cz3 getDensity$foundation_release() {
        return this.f.getValue().getDensity();
    }

    public final int getFirstVisibleItemIndex() {
        return this.d.getIndex();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.d.getScrollOffset();
    }

    public final boolean getHasLookaheadPassOccurred$foundation_release() {
        return this.b;
    }

    @dza
    public final ww7 getInteractionSource() {
        return this.g;
    }

    @dza
    public final voa getInternalInteractionSource$foundation_release() {
        return this.g;
    }

    @dza
    public final LazyLayoutItemAnimator<go8> getItemAnimator$foundation_release() {
        return this.o;
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledBackward() {
        return this.i.getLastScrolledBackward();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledForward() {
        return this.i.getLastScrolledForward();
    }

    @dza
    public final do8 getLayoutInfo() {
        return this.f.getValue();
    }

    @dza
    /* JADX INFO: renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m4187getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
        return this.t;
    }

    @dza
    public final lu7 getNearestRange$foundation_release() {
        return this.d.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.j;
    }

    @dza
    public final mn8 getPinnedItems$foundation_release() {
        return this.s;
    }

    @dza
    /* JADX INFO: renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m4188getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.w;
    }

    @k1b
    public final fo8 getPostLookaheadLayoutInfo$foundation_release() {
        return this.c;
    }

    @dza
    public final nn8 getPrefetchState$foundation_release() {
        return this.q;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.k;
    }

    @k1b
    public final zfd getRemeasurement$foundation_release() {
        return this.l;
    }

    @dza
    public final agd getRemeasurementModifier$foundation_release() {
        return this.m;
    }

    public final float getScrollDeltaBetweenPasses$foundation_release() {
        return this.x.getValue().floatValue();
    }

    public final float getScrollToBeConsumed$foundation_release() {
        return this.h;
    }

    @Override // defpackage.h9e
    public boolean isScrollInProgress() {
        return this.i.isScrollInProgress();
    }

    public final float onScroll$foundation_release(float f2) {
        if ((f2 < 0.0f && !getCanScrollForward()) || (f2 > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (Math.abs(this.h) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.h).toString());
        }
        float f3 = this.h + f2;
        this.h = f3;
        if (Math.abs(f3) > 0.5f) {
            fo8 value = this.f.getValue();
            float f4 = this.h;
            int iRound = Math.round(f4);
            fo8 fo8Var = this.c;
            boolean zTryToApplyScrollWithoutRemeasure = value.tryToApplyScrollWithoutRemeasure(iRound, !this.b);
            if (zTryToApplyScrollWithoutRemeasure && fo8Var != null) {
                zTryToApplyScrollWithoutRemeasure = fo8Var.tryToApplyScrollWithoutRemeasure(iRound, true);
            }
            if (zTryToApplyScrollWithoutRemeasure) {
                applyMeasureResult$foundation_release(value, this.b, true);
                hdb.m2164invalidateScopeimpl(this.w);
                notifyPrefetchOnScroll(f4 - this.h, value);
            } else {
                zfd zfdVar = this.l;
                if (zfdVar != null) {
                    zfdVar.forceRemeasure();
                }
                notifyPrefetchOnScroll(f4 - this.h, getLayoutInfo());
            }
        }
        if (Math.abs(this.h) <= 0.5f) {
            return f2;
        }
        float f5 = f2 - this.h;
        this.h = 0.0f;
        return f5;
    }

    public final void requestScrollToItem(@nu7(from = 0) int i2, int i3) {
        if (isScrollInProgress()) {
            of1.launch$default(this.f.getValue().getCoroutineScope(), null, null, new g(null), 3, null);
        }
        snapToItemIndexInternal$foundation_release(i2, i3, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.h9e
    @k1b
    public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        h hVar;
        ro8 ro8Var;
        if (uy2Var instanceof h) {
            hVar = (h) uy2Var;
            int i2 = hVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.f = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(uy2Var);
            }
        } else {
            hVar = new h(uy2Var);
        }
        Object obj = hVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = hVar.f;
        if (i3 != 0) {
            if (i3 == 1) {
                wm6Var = (wm6) hVar.c;
                tqaVar = (tqa) hVar.b;
                ro8Var = (ro8) hVar.a;
                opd.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
        opd.throwOnFailure(obj);
        il0 il0Var = this.n;
        hVar.a = this;
        hVar.b = tqaVar;
        hVar.c = wm6Var;
        hVar.f = 1;
        if (il0Var.waitForFirstLayout(hVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        ro8Var = this;
        h9e h9eVar = ro8Var.i;
        hVar.a = null;
        hVar.b = null;
        hVar.c = null;
        hVar.f = 2;
        if (h9eVar.scroll(tqaVar, wm6Var, hVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return u1h.a;
    }

    @k1b
    public final Object scrollToItem(@nu7(from = 0) int i2, int i3, @dza uy2<? super u1h> uy2Var) {
        Object objScroll$default = h9e.scroll$default(this, null, new i(i2, i3, null), uy2Var, 1, null);
        return objScroll$default == w08.getCOROUTINE_SUSPENDED() ? objScroll$default : u1h.a;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z2) {
        this.k = z2;
    }

    public final void snapToItemIndexInternal$foundation_release(int i2, int i3, boolean z2) {
        if (this.d.getIndex() != i2 || this.d.getScrollOffset() != i3) {
            this.o.reset();
        }
        this.d.requestPositionAndForgetLastKnownKey(i2, i3);
        if (!z2) {
            hdb.m2164invalidateScopeimpl(this.t);
            return;
        }
        zfd zfdVar = this.l;
        if (zfdVar != null) {
            zfdVar.forceRemeasure();
        }
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(@dza zn8 zn8Var, int i2) {
        return this.d.updateScrollPositionIfTheFirstItemWasMoved(zn8Var, i2);
    }

    @u55
    public ro8(int i2, int i3, @dza ko8 ko8Var) {
        this.a = ko8Var;
        no8 no8Var = new no8(i2, i3);
        this.d = no8Var;
        this.e = new sn8(this);
        this.f = j7f.mutableStateOf(so8.b, j7f.neverEqualPolicy());
        this.g = xw7.MutableInteractionSource();
        this.i = i9e.ScrollableState(new j());
        this.k = true;
        this.m = new f();
        this.n = new il0();
        this.o = new LazyLayoutItemAnimator<>();
        this.p = new qm8();
        this.q = new nn8(ko8Var.getPrefetchScheduler(), new e(i2));
        this.r = new d();
        this.s = new mn8();
        no8Var.getNearestRangeState();
        this.t = hdb.m2160constructorimpl$default(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.u = o7f.mutableStateOf$default(bool, null, 2, null);
        this.v = o7f.mutableStateOf$default(bool, null, 2, null);
        this.w = hdb.m2160constructorimpl$default(null, 1, null);
        wtg<Float, sy> vectorConverter = ibh.getVectorConverter(ns5.a);
        Float fValueOf = Float.valueOf(0.0f);
        this.x = py.AnimationState(vectorConverter, fValueOf, fValueOf, (56 & 8) != 0 ? Long.MIN_VALUE : 0L, (56 & 16) != 0 ? Long.MIN_VALUE : 0L, (56 & 32) != 0 ? false : false);
    }

    public /* synthetic */ ro8(int i2, int i3, ko8 ko8Var, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? lo8.LazyListPrefetchStrategy$default(0, 1, null) : ko8Var);
    }

    public /* synthetic */ ro8(int i2, int i3, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public ro8(int i2, int i3) {
        this(i2, i3, lo8.LazyListPrefetchStrategy$default(0, 1, null));
    }
}
