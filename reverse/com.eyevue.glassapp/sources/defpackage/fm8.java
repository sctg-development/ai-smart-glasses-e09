package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,566:1\n81#2:567\n81#2:568\n107#2,2:569\n81#2:571\n107#2,2:572\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n*L\n282#1:567\n380#1:568\n380#1:569,2\n382#1:571\n382#1:572,2\n*E\n"})
@edf
public final class fm8 implements h9e {
    public static final int w = 0;

    @dza
    public final tl8 a;

    @dza
    public final xl8 b;

    @dza
    public final jqa<ml8> c;

    @dza
    public final voa d;
    public float e;

    @dza
    public final h9e f;
    public int g;
    public boolean h;

    @k1b
    public zfd i;

    @dza
    public final agd j;

    @dza
    public final il0 k;

    @dza
    public final LazyLayoutItemAnimator<nl8> l;

    @dza
    public final qm8 m;

    @dza
    public final nn8 n;

    @dza
    public final sl8 o;

    @dza
    public final wk8 p;

    @dza
    public final mn8 q;

    @dza
    public final jqa<u1h> r;

    @dza
    public final jqa<u1h> s;

    @dza
    public final jqa t;

    @dza
    public final jqa u;

    @dza
    public static final c v = new c(null);

    @dza
    public static final o3e<fm8, ?> x = sw8.listSaver(a.a, b.a);

    public static final class a extends ah8 implements wm6<q3e, fm8, List<? extends Integer>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final List<Integer> invoke(@dza q3e q3eVar, @dza fm8 fm8Var) {
            return t82.listOf((Object[]) new Integer[]{Integer.valueOf(fm8Var.getFirstVisibleItemIndex()), Integer.valueOf(fm8Var.getFirstVisibleItemScrollOffset())});
        }
    }

    public static final class b extends ah8 implements gm6<List<? extends Integer>, fm8> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ fm8 invoke(List<? extends Integer> list) {
            return invoke2((List<Integer>) list);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final fm8 invoke2(@dza List<Integer> list) {
            return new fm8(list.get(0).intValue(), list.get(1).intValue());
        }
    }

    public static final class c {

        public static final class a extends ah8 implements wm6<q3e, fm8, List<? extends Integer>> {
            public static final a a = new a();

            public a() {
                super(2);
            }

            @Override // defpackage.wm6
            @dza
            public final List<Integer> invoke(@dza q3e q3eVar, @dza fm8 fm8Var) {
                return t82.listOf((Object[]) new Integer[]{Integer.valueOf(fm8Var.getFirstVisibleItemIndex()), Integer.valueOf(fm8Var.getFirstVisibleItemScrollOffset())});
            }
        }

        public static final class b extends ah8 implements gm6<List<? extends Integer>, fm8> {
            public final /* synthetic */ tl8 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(tl8 tl8Var) {
                super(1);
                this.a = tl8Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ fm8 invoke(List<? extends Integer> list) {
                return invoke2((List<Integer>) list);
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final fm8 invoke2(@dza List<Integer> list) {
                return new fm8(list.get(0).intValue(), list.get(1).intValue(), this.a);
            }
        }

        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<fm8, ?> getSaver() {
            return fm8.x;
        }

        @dza
        @u55
        public final o3e<fm8, ?> saver$foundation_release(@dza tl8 tl8Var) {
            return sw8.listSaver(a.a, new b(tl8Var));
        }

        private c() {
        }
    }

    @p9f({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,566:1\n602#2,6:567\n609#2:579\n33#3,6:573\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1\n*L\n266#1:567,6\n266#1:579\n267#1:573,6\n*E\n"})
    public static final class d implements sl8 {
        public d() {
        }

        @Override // defpackage.sl8
        @dza
        public List<nn8.b> scheduleLinePrefetch(int i) {
            ArrayList arrayList = new ArrayList();
            j6f.a aVar = j6f.e;
            fm8 fm8Var = fm8.this;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                List<zvb<Integer, ku2>> listInvoke = ((ml8) fm8Var.c.getValue()).getPrefetchInfoRetriever().invoke(Integer.valueOf(i));
                int size = listInvoke.size();
                for (int i2 = 0; i2 < size; i2++) {
                    zvb<Integer, ku2> zvbVar = listInvoke.get(i2);
                    arrayList.add(fm8Var.getPrefetchState$foundation_release().m3434schedulePrefetch0kLqBqw(zvbVar.getFirst().intValue(), zvbVar.getSecond().m2968unboximpl()));
                }
                u1h u1hVar = u1h.a;
                return arrayList;
            } finally {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            }
        }
    }

    @p9f({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchState$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,566:1\n602#2,8:567\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchState$1\n*L\n254#1:567,8\n*E\n"})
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
            tl8 tl8Var = fm8.this.a;
            int i = this.b;
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            aVar.restoreNonObservable(currentThreadSnapshot, aVar.makeCurrentNonObservable(currentThreadSnapshot), currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null);
            tl8Var.onNestedPrefetch(mtaVar, i);
        }
    }

    public static final class f implements agd {
        public f() {
        }

        @Override // defpackage.agd
        public void onRemeasurementAvailable(@dza zfd zfdVar) {
            fm8.this.i = zfdVar;
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.grid.LazyGridState$requestScrollToItem$1", f = "LazyGridState.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public g(uy2<? super g> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return fm8.this.new g(uy2Var);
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
                fm8 fm8Var = fm8.this;
                this.a = 1;
                if (y8e.stopScroll$default(fm8Var, null, this, 1, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.grid.LazyGridState", f = "LazyGridState.kt", i = {0, 0, 0}, l = {370, 371}, m = "scroll", n = {"this", "scrollPriority", "block"}, s = {"L$0", "L$1", "L$2"})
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
            return fm8.this.scroll(null, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            return fm8.this.new i(this.c, this.d, uy2Var);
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
            fm8.this.snapToItemIndexInternal$foundation_release(this.c, this.d, true);
            return u1h.a;
        }
    }

    public static final class j extends ah8 implements gm6<Float, Float> {
        public j() {
            super(1);
        }

        @dza
        public final Float invoke(float f) {
            return Float.valueOf(-fm8.this.onScroll$foundation_release(-f));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }
    }

    @u55
    public fm8() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ Object animateScrollToItem$default(fm8 fm8Var, int i2, int i3, uy2 uy2Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return fm8Var.animateScrollToItem(i2, i3, uy2Var);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(fm8 fm8Var, ml8 ml8Var, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        fm8Var.applyMeasureResult$foundation_release(ml8Var, z);
    }

    private final int getNumOfItemsToTeleport() {
        return getSlotsPerLine$foundation_release() * 100;
    }

    private final void notifyPrefetchOnScroll(float f2, kl8 kl8Var) {
        if (this.h) {
            this.a.onScroll(this.o, f2, kl8Var);
        }
    }

    public static /* synthetic */ void requestScrollToItem$default(fm8 fm8Var, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        fm8Var.requestScrollToItem(i2, i3);
    }

    public static /* synthetic */ Object scrollToItem$default(fm8 fm8Var, int i2, int i3, uy2 uy2Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return fm8Var.scrollToItem(i2, i3, uy2Var);
    }

    private void setCanScrollBackward(boolean z) {
        this.u.setValue(Boolean.valueOf(z));
    }

    private void setCanScrollForward(boolean z) {
        this.t.setValue(Boolean.valueOf(z));
    }

    @k1b
    public final Object animateScrollToItem(@nu7(from = 0) int i2, int i3, @dza uy2<? super u1h> uy2Var) {
        Object objAnimateScrollToItem = nk8.animateScrollToItem(this.p, i2, i3, getNumOfItemsToTeleport(), getDensity$foundation_release(), uy2Var);
        return objAnimateScrollToItem == w08.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem : u1h.a;
    }

    public final void applyMeasureResult$foundation_release(@dza ml8 ml8Var, boolean z) {
        this.e -= ml8Var.getConsumedScroll();
        this.c.setValue(ml8Var);
        setCanScrollBackward(ml8Var.getCanScrollBackward());
        setCanScrollForward(ml8Var.getCanScrollForward());
        if (z) {
            this.b.updateScrollOffset(ml8Var.getFirstVisibleLineScrollOffset());
        } else {
            this.b.updateFromMeasureResult(ml8Var);
            if (this.h) {
                this.a.onVisibleItemsUpdated(this.o, ml8Var);
            }
        }
        this.g++;
    }

    @Override // defpackage.h9e
    public float dispatchRawDelta(float f2) {
        return this.f.dispatchRawDelta(f2);
    }

    @dza
    public final il0 getAwaitLayoutModifier$foundation_release() {
        return this.k;
    }

    @dza
    public final qm8 getBeyondBoundsInfo$foundation_release() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public boolean getCanScrollBackward() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public boolean getCanScrollForward() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @dza
    public final cz3 getDensity$foundation_release() {
        return this.c.getValue().getDensity();
    }

    public final int getFirstVisibleItemIndex() {
        return this.b.getIndex();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.b.getScrollOffset();
    }

    @dza
    public final ww7 getInteractionSource() {
        return this.d;
    }

    @dza
    public final voa getInternalInteractionSource$foundation_release() {
        return this.d;
    }

    @dza
    public final LazyLayoutItemAnimator<nl8> getItemAnimator$foundation_release() {
        return this.l;
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledBackward() {
        return this.f.getLastScrolledBackward();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledForward() {
        return this.f.getLastScrolledForward();
    }

    @dza
    public final kl8 getLayoutInfo() {
        return this.c.getValue();
    }

    @dza
    /* JADX INFO: renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m1844getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
        return this.s;
    }

    @dza
    public final lu7 getNearestRange$foundation_release() {
        return this.b.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.g;
    }

    @dza
    public final mn8 getPinnedItems$foundation_release() {
        return this.q;
    }

    @dza
    /* JADX INFO: renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m1845getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.r;
    }

    @dza
    public final nn8 getPrefetchState$foundation_release() {
        return this.n;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.h;
    }

    @k1b
    public final zfd getRemeasurement$foundation_release() {
        return this.i;
    }

    @dza
    public final agd getRemeasurementModifier$foundation_release() {
        return this.j;
    }

    public final float getScrollToBeConsumed$foundation_release() {
        return this.e;
    }

    public final int getSlotsPerLine$foundation_release() {
        return this.c.getValue().getSlotsPerLine();
    }

    @Override // defpackage.h9e
    public boolean isScrollInProgress() {
        return this.f.isScrollInProgress();
    }

    public final float onScroll$foundation_release(float f2) {
        if ((f2 < 0.0f && !getCanScrollForward()) || (f2 > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (Math.abs(this.e) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.e).toString());
        }
        float f3 = this.e + f2;
        this.e = f3;
        if (Math.abs(f3) > 0.5f) {
            ml8 value = this.c.getValue();
            float f4 = this.e;
            if (value.tryToApplyScrollWithoutRemeasure(fq9.roundToInt(f4))) {
                applyMeasureResult$foundation_release(value, true);
                hdb.m2164invalidateScopeimpl(this.r);
                notifyPrefetchOnScroll(f4 - this.e, value);
            } else {
                zfd zfdVar = this.i;
                if (zfdVar != null) {
                    zfdVar.forceRemeasure();
                }
                notifyPrefetchOnScroll(f4 - this.e, getLayoutInfo());
            }
        }
        if (Math.abs(this.e) <= 0.5f) {
            return f2;
        }
        float f5 = f2 - this.e;
        this.e = 0.0f;
        return f5;
    }

    public final void requestScrollToItem(@nu7(from = 0) int i2, int i3) {
        if (isScrollInProgress()) {
            of1.launch$default(this.c.getValue().getCoroutineScope(), null, null, new g(null), 3, null);
        }
        snapToItemIndexInternal$foundation_release(i2, i3, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.h9e
    @k1b
    public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        h hVar;
        fm8 fm8Var;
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
                fm8Var = (fm8) hVar.a;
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
        il0 il0Var = this.k;
        hVar.a = this;
        hVar.b = tqaVar;
        hVar.c = wm6Var;
        hVar.f = 1;
        if (il0Var.waitForFirstLayout(hVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        fm8Var = this;
        h9e h9eVar = fm8Var.f;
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

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.h = z;
    }

    public final void snapToItemIndexInternal$foundation_release(int i2, int i3, boolean z) {
        if (this.b.getIndex() != i2 || this.b.getScrollOffset() != i3) {
            this.l.reset();
        }
        this.b.requestPositionAndForgetLastKnownKey(i2, i3);
        if (!z) {
            hdb.m2164invalidateScopeimpl(this.s);
            return;
        }
        zfd zfdVar = this.i;
        if (zfdVar != null) {
            zfdVar.forceRemeasure();
        }
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(@dza dl8 dl8Var, int i2) {
        return this.b.updateScrollPositionIfTheFirstItemWasMoved(dl8Var, i2);
    }

    @u55
    public fm8(int i2, int i3, @dza tl8 tl8Var) {
        this.a = tl8Var;
        xl8 xl8Var = new xl8(i2, i3);
        this.b = xl8Var;
        this.c = j7f.mutableStateOf(gm8.a, j7f.neverEqualPolicy());
        this.d = xw7.MutableInteractionSource();
        this.f = i9e.ScrollableState(new j());
        this.h = true;
        this.j = new f();
        this.k = new il0();
        this.l = new LazyLayoutItemAnimator<>();
        this.m = new qm8();
        this.n = new nn8(tl8Var.getPrefetchScheduler(), new e(i2));
        this.o = new d();
        this.p = new wk8(this);
        this.q = new mn8();
        xl8Var.getNearestRangeState();
        this.r = hdb.m2160constructorimpl$default(null, 1, null);
        this.s = hdb.m2160constructorimpl$default(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.t = o7f.mutableStateOf$default(bool, null, 2, null);
        this.u = o7f.mutableStateOf$default(bool, null, 2, null);
    }

    public /* synthetic */ fm8(int i2, int i3, tl8 tl8Var, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? ul8.LazyGridPrefetchStrategy$default(0, 1, null) : tl8Var);
    }

    public /* synthetic */ fm8(int i2, int i3, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public fm8(int i2, int i3) {
        this(i2, i3, ul8.LazyGridPrefetchStrategy$default(0, 1, null));
    }
}
