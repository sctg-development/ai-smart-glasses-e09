package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,961:1\n81#2:962\n107#2,2:963\n81#2:983\n81#2:984\n81#2:985\n107#2,2:986\n81#2:988\n81#2:989\n107#2,2:990\n81#2:992\n107#2,2:993\n868#3,4:965\n868#3,4:969\n868#3,4:973\n868#3,4:995\n868#3,4:1000\n75#4:977\n108#4,2:978\n75#4:980\n108#4,2:981\n1#5:999\n602#6,8:1004\n602#6,8:1012\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n*L\n186#1:962\n186#1:963,2\n390#1:983\n407#1:984\n457#1:985\n457#1:986,2\n479#1:988\n645#1:989\n645#1:990,2\n647#1:992\n647#1:993,2\n221#1:965,4\n268#1:969,4\n277#1:973,4\n668#1:995,4\n683#1:1000,4\n378#1:977\n378#1:978,2\n380#1:980\n380#1:981,2\n689#1:1004,8\n816#1:1012,8\n*E\n"})
@edf
public abstract class kvb implements h9e {
    public static final int K = 0;

    @dza
    public final jqa A;

    @dza
    public final agd B;
    public long C;

    @dza
    public final mn8 D;

    @dza
    public final jqa<u1h> E;

    @dza
    public final jqa<u1h> F;

    @dza
    public final jqa G;

    @dza
    public final jqa H;

    @dza
    public final jqa<Boolean> I;

    @dza
    public final jqa<Boolean> J;

    @dza
    public final jqa a;

    @dza
    public final om8 b;

    @dza
    public final dvb c;
    public int d;
    public int e;
    public long f;
    public long g;
    public float h;
    public float i;

    @dza
    public final h9e j;
    public int k;
    public int l;
    public boolean m;
    public int n;

    @k1b
    public nn8.b o;
    public boolean p;

    @dza
    public jqa<avb> q;

    @dza
    public cz3 r;

    @dza
    public final voa s;

    @dza
    public final uoa t;

    @dza
    public final uoa u;

    @dza
    public final bff v;

    @dza
    public final bff w;

    @dza
    public final nn8 x;

    @dza
    public final qm8 y;

    @dza
    public final il0 z;

    @si3(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 0}, l = {svg.e.u, 613}, m = "animateScrollToPage", n = {"this", "animationSpec", "page", "pageOffsetFraction"}, s = {"L$0", "L$1", "I$0", "F$0"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public int c;
        public float d;
        public /* synthetic */ Object e;
        public int m;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return kvb.this.animateScrollToPage(0, 0.0f, null, this);
        }
    }

    public static final class b extends ah8 implements wm6<c9e, Integer, u1h> {
        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(c9e c9eVar, Integer num) {
            invoke(c9eVar, num.intValue());
            return u1h.a;
        }

        public final void invoke(@dza c9e c9eVar, int i) {
            kvb.this.updateTargetPage(c9eVar, i);
        }
    }

    public static final class c implements agd {
        public c() {
        }

        @Override // defpackage.agd
        public void onRemeasurementAvailable(@dza zfd zfdVar) {
            kvb.this.setRemeasurement(zfdVar);
        }
    }

    @si3(c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", f = "PagerState.kt", i = {}, l = {zka.m}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return kvb.this.new d(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                kvb kvbVar = kvb.this;
                this.a = 1;
                if (y8e.stopScroll$default(kvbVar, null, this, 1, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 1}, l = {629, 634}, m = "scroll$suspendImpl", n = {"$this", "scrollPriority", "block", "$this"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class e extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public e(uy2<? super e> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return kvb.a(kvb.this, null, null, this);
        }
    }

    @p9f({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n+ 2 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n1#1,961:1\n868#2,4:962\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n*L\n497#1:962,4\n*E\n"})
    @si3(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ float c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f, int i, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = f;
            this.d = i;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return kvb.this.new f(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                kvb kvbVar = kvb.this;
                this.a = 1;
                if (kvbVar.awaitScrollDependencies(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            float f = this.c;
            double d = f;
            boolean z = false;
            if (-0.5d <= d && d <= 0.5d) {
                z = true;
            }
            if (z) {
                kvb.this.snapToItem$foundation_release(kvb.this.coerceInPageRange(this.d), this.c, true);
                return u1h.a;
            }
            throw new IllegalArgumentException(("pageOffsetFraction " + f + " is not within the range -0.5 to 0.5").toString());
        }
    }

    public static final class g extends ah8 implements gm6<Float, Float> {
        public g() {
            super(1);
        }

        @dza
        public final Float invoke(float f) {
            return Float.valueOf(kvb.this.performScroll(f));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }
    }

    public static final class h extends ah8 implements dm6<Integer> {
        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Integer invoke() {
            return Integer.valueOf(kvb.this.isScrollInProgress() ? kvb.this.getSettledPageState() : kvb.this.getCurrentPage());
        }
    }

    public static final class i extends ah8 implements dm6<Integer> {
        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Integer invoke() {
            int currentPage;
            if (!kvb.this.isScrollInProgress()) {
                currentPage = kvb.this.getCurrentPage();
            } else if (kvb.this.getProgrammaticScrollTargetPage() != -1) {
                currentPage = kvb.this.getProgrammaticScrollTargetPage();
            } else if (Math.abs(kvb.this.getCurrentPageOffsetFraction()) >= Math.abs(kvb.this.getPositionThresholdFraction$foundation_release())) {
                currentPage = kvb.this.getLastScrolledForward() ? kvb.this.getFirstVisiblePage$foundation_release() + 1 : kvb.this.getFirstVisiblePage$foundation_release();
            } else {
                currentPage = kvb.this.getCurrentPage();
            }
            return Integer.valueOf(kvb.this.coerceInPageRange(currentPage));
        }
    }

    public kvb() {
        this(0, 0.0f, null, 7, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object a(kvb kvbVar, tqa tqaVar, wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super u1h> uy2Var) {
        e eVar;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i2 = eVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.f = i2 - Integer.MIN_VALUE;
            } else {
                eVar = kvbVar.new e(uy2Var);
            }
        } else {
            eVar = kvbVar.new e(uy2Var);
        }
        Object obj = eVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = eVar.f;
        if (i3 != 0) {
            if (i3 == 1) {
                wm6Var = (wm6) eVar.c;
                tqaVar = (tqa) eVar.b;
                kvbVar = (kvb) eVar.a;
                opd.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kvbVar = (kvb) eVar.a;
                opd.throwOnFailure(obj);
            }
            kvbVar.setProgrammaticScrollTargetPage(-1);
            return u1h.a;
        }
        opd.throwOnFailure(obj);
        eVar.a = kvbVar;
        eVar.b = tqaVar;
        eVar.c = wm6Var;
        eVar.f = 1;
        if (kvbVar.awaitScrollDependencies(eVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!kvbVar.isScrollInProgress()) {
            kvbVar.setSettledPageState(kvbVar.getCurrentPage());
        }
        h9e h9eVar = kvbVar.j;
        eVar.a = kvbVar;
        eVar.b = null;
        eVar.c = null;
        eVar.f = 2;
        if (h9eVar.scroll(tqaVar, wm6Var, eVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        kvbVar.setProgrammaticScrollTargetPage(-1);
        return u1h.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateScrollToPage$default(kvb kvbVar, int i2, float f2, my myVar, uy2 uy2Var, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i3 & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i3 & 4) != 0) {
            myVar = ny.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return kvbVar.animateScrollToPage(i2, f2, myVar, uy2Var);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(kvb kvbVar, avb avbVar, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        kvbVar.applyMeasureResult$foundation_release(avbVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitScrollDependencies(uy2<? super u1h> uy2Var) throws Throwable {
        Object objWaitForFirstLayout = this.z.waitForFirstLayout(uy2Var);
        return objWaitForFirstLayout == w08.getCOROUTINE_SUSPENDED() ? objWaitForFirstLayout : u1h.a;
    }

    private final void cancelPrefetchIfVisibleItemsChanged(tub tubVar) {
        if (this.n == -1 || tubVar.getVisiblePagesInfo().isEmpty()) {
            return;
        }
        if (this.n != (this.p ? ((iub) d92.last((List) tubVar.getVisiblePagesInfo())).getIndex() + tubVar.getBeyondViewportPageCount() + 1 : (((iub) d92.first((List) tubVar.getVisiblePagesInfo())).getIndex() - tubVar.getBeyondViewportPageCount()) - 1)) {
            this.n = -1;
            nn8.b bVar = this.o;
            if (bVar != null) {
                bVar.cancel();
            }
            this.o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int coerceInPageRange(int i2) {
        if (getPageCount() > 0) {
            return y6d.coerceIn(i2, 0, getPageCount() - 1);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getProgrammaticScrollTargetPage() {
        return this.t.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSettledPageState() {
        return this.u.getIntValue();
    }

    private final boolean isGestureActionMatchesScroll(float f2) {
        if (getLayoutInfo().getOrientation() != xqb.Vertical ? Math.signum(f2) != Math.signum(-kib.m2899getXimpl(m3002getUpDownDifferenceF1C5BW0$foundation_release())) : Math.signum(f2) != Math.signum(-kib.m2900getYimpl(m3002getUpDownDifferenceF1C5BW0$foundation_release()))) {
            if (!isNotGestureAction()) {
                return false;
            }
        }
        return true;
    }

    private final boolean isNotGestureAction() {
        return ((int) kib.m2899getXimpl(m3002getUpDownDifferenceF1C5BW0$foundation_release())) == 0 && ((int) kib.m2900getYimpl(m3002getUpDownDifferenceF1C5BW0$foundation_release())) == 0;
    }

    public static /* synthetic */ int matchScrollPositionWithKey$foundation_release$default(kvb kvbVar, xub xubVar, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: matchScrollPositionWithKey");
        }
        if ((i3 & 2) != 0) {
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                int currentPage = kvbVar.c.getCurrentPage();
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                i2 = currentPage;
            } catch (Throwable th) {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                throw th;
            }
        }
        return kvbVar.matchScrollPositionWithKey$foundation_release(xubVar, i2);
    }

    private final void notifyPrefetch(float f2, tub tubVar) {
        nn8.b bVar;
        nn8.b bVar2;
        nn8.b bVar3;
        if (this.m && !tubVar.getVisiblePagesInfo().isEmpty()) {
            boolean z = f2 > 0.0f;
            int index = z ? ((iub) d92.last((List) tubVar.getVisiblePagesInfo())).getIndex() + tubVar.getBeyondViewportPageCount() + 1 : (((iub) d92.first((List) tubVar.getVisiblePagesInfo())).getIndex() - tubVar.getBeyondViewportPageCount()) - 1;
            if (index < 0 || index >= getPageCount()) {
                return;
            }
            if (index != this.n) {
                if (this.p != z && (bVar3 = this.o) != null) {
                    bVar3.cancel();
                }
                this.p = z;
                this.n = index;
                this.o = this.x.m3434schedulePrefetch0kLqBqw(index, this.C);
            }
            if (z) {
                if ((((iub) d92.last((List) tubVar.getVisiblePagesInfo())).getOffset() + (tubVar.getPageSize() + tubVar.getPageSpacing())) - tubVar.getViewportEndOffset() >= f2 || (bVar2 = this.o) == null) {
                    return;
                }
                bVar2.markAsUrgent();
                return;
            }
            if (tubVar.getViewportStartOffset() - ((iub) d92.first((List) tubVar.getVisiblePagesInfo())).getOffset() >= (-f2) || (bVar = this.o) == null) {
                return;
            }
            bVar.markAsUrgent();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float performScroll(float f2) {
        long jCurrentAbsoluteScrollOffset = evb.currentAbsoluteScrollOffset(this);
        float f3 = this.h + f2;
        long jRoundToLong = fq9.roundToLong(f3);
        this.h = f3 - jRoundToLong;
        if (Math.abs(f2) < 1.0E-4f) {
            return f2;
        }
        long j = jRoundToLong + jCurrentAbsoluteScrollOffset;
        long jCoerceIn = y6d.coerceIn(j, this.g, this.f);
        boolean z = j != jCoerceIn;
        long j2 = jCoerceIn - jCurrentAbsoluteScrollOffset;
        float f4 = j2;
        this.i = f4;
        if (Math.abs(j2) != 0) {
            this.I.setValue(Boolean.valueOf(f4 > 0.0f));
            this.J.setValue(Boolean.valueOf(f4 < 0.0f));
        }
        avb value = this.q.getValue();
        int i2 = (int) j2;
        if (value.tryToApplyScrollWithoutRemeasure(-i2)) {
            applyMeasureResult$foundation_release(value, true);
            hdb.m2164invalidateScopeimpl(this.E);
            this.l++;
        } else {
            this.c.applyScrollDelta(i2);
            zfd remeasurement$foundation_release = getRemeasurement$foundation_release();
            if (remeasurement$foundation_release != null) {
                remeasurement$foundation_release.forceRemeasure();
            }
            this.k++;
        }
        return (z ? Long.valueOf(j2) : Float.valueOf(f2)).floatValue();
    }

    public static /* synthetic */ void requestScrollToPage$default(kvb kvbVar, int i2, float f2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if ((i3 & 2) != 0) {
            f2 = 0.0f;
        }
        kvbVar.requestScrollToPage(i2, f2);
    }

    public static /* synthetic */ Object scrollToPage$default(kvb kvbVar, int i2, float f2, uy2 uy2Var, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i3 & 2) != 0) {
            f2 = 0.0f;
        }
        return kvbVar.scrollToPage(i2, f2, uy2Var);
    }

    private final void setCanScrollBackward(boolean z) {
        this.H.setValue(Boolean.valueOf(z));
    }

    private final void setCanScrollForward(boolean z) {
        this.G.setValue(Boolean.valueOf(z));
    }

    private final void setProgrammaticScrollTargetPage(int i2) {
        this.t.setIntValue(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRemeasurement(zfd zfdVar) {
        this.A.setValue(zfdVar);
    }

    private final void setSettledPageState(int i2) {
        this.u.setIntValue(i2);
    }

    private final void tryRunPrefetch(avb avbVar) {
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (Math.abs(this.i) > 0.5f && this.m && isGestureActionMatchesScroll(this.i)) {
                notifyPrefetch(this.i, avbVar);
            }
            u1h u1hVar = u1h.a;
        } finally {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
        }
    }

    public static /* synthetic */ void updateCurrentPage$default(kvb kvbVar, c9e c9eVar, int i2, float f2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCurrentPage");
        }
        if ((i3 & 2) != 0) {
            f2 = 0.0f;
        }
        kvbVar.updateCurrentPage(c9eVar, i2, f2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @k1b
    public final Object animateScrollToPage(int i2, @it5(from = -0.5d, to = 0.5d) float f2, @dza my<Float> myVar, @dza uy2<? super u1h> uy2Var) {
        a aVar;
        kvb kvbVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i3 = aVar.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.m = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        a aVar2 = aVar;
        Object obj = aVar2.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = aVar2.m;
        if (i4 != 0) {
            if (i4 == 1) {
                f2 = aVar2.d;
                i2 = aVar2.c;
                myVar = (my) aVar2.b;
                kvbVar = (kvb) aVar2.a;
                opd.throwOnFailure(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
        opd.throwOnFailure(obj);
        if ((i2 == getCurrentPage() && getCurrentPageOffsetFraction() == f2) || getPageCount() == 0) {
            return u1h.a;
        }
        aVar2.a = this;
        aVar2.b = myVar;
        aVar2.c = i2;
        aVar2.d = f2;
        aVar2.m = 1;
        if (awaitScrollDependencies(aVar2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        kvbVar = this;
        my<Float> myVar2 = myVar;
        double d2 = f2;
        if (-0.5d > d2 || d2 > 0.5d) {
            throw new IllegalArgumentException(("pageOffsetFraction " + f2 + " is not within the range -0.5 to 0.5").toString());
        }
        int iCoerceInPageRange = kvbVar.coerceInPageRange(i2);
        float pageSizeWithSpacing$foundation_release = f2 * kvbVar.getPageSizeWithSpacing$foundation_release();
        om8 om8Var = kvbVar.b;
        b bVar = kvbVar.new b();
        aVar2.a = null;
        aVar2.b = null;
        aVar2.m = 2;
        if (lvb.animateScrollToPage(om8Var, iCoerceInPageRange, pageSizeWithSpacing$foundation_release, myVar2, bVar, aVar2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return u1h.a;
    }

    public final void applyMeasureResult$foundation_release(@dza avb avbVar, boolean z) {
        if (z) {
            this.c.updateCurrentPageOffsetFraction(avbVar.getCurrentPageOffsetFraction());
        } else {
            this.c.updateFromMeasureResult(avbVar);
            cancelPrefetchIfVisibleItemsChanged(avbVar);
        }
        this.q.setValue(avbVar);
        setCanScrollForward(avbVar.getCanScrollForward());
        setCanScrollBackward(avbVar.getCanScrollBackward());
        py9 firstVisiblePage = avbVar.getFirstVisiblePage();
        if (firstVisiblePage != null) {
            this.d = firstVisiblePage.getIndex();
        }
        this.e = avbVar.getFirstVisiblePageScrollOffset();
        tryRunPrefetch(avbVar);
        this.f = lvb.calculateNewMaxScrollOffset(avbVar, getPageCount());
        this.g = lvb.calculateNewMinScrollOffset(avbVar, getPageCount());
    }

    @Override // defpackage.h9e
    public float dispatchRawDelta(float f2) {
        return this.j.dispatchRawDelta(f2);
    }

    @dza
    public final il0 getAwaitLayoutModifier$foundation_release() {
        return this.z;
    }

    @dza
    public final qm8 getBeyondBoundsInfo$foundation_release() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public final boolean getCanScrollForward() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    public final int getCurrentPage() {
        return this.c.getCurrentPage();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.c.getCurrentPageOffsetFraction();
    }

    @dza
    public final cz3 getDensity$foundation_release() {
        return this.r;
    }

    public final int getFirstVisiblePage$foundation_release() {
        return this.d;
    }

    public final int getFirstVisiblePageOffset$foundation_release() {
        return this.e;
    }

    @dza
    public final ww7 getInteractionSource() {
        return this.s;
    }

    @dza
    public final voa getInternalInteractionSource$foundation_release() {
        return this.s;
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledBackward() {
        return this.J.getValue().booleanValue();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledForward() {
        return this.I.getValue().booleanValue();
    }

    @dza
    public final tub getLayoutInfo() {
        return this.q.getValue();
    }

    public final int getLayoutWithMeasurement$foundation_release() {
        return this.k;
    }

    @dza
    /* JADX INFO: renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m2999getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
        return this.F;
    }

    @dza
    public final lu7 getNearestRange$foundation_release() {
        return this.c.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.k + this.l;
    }

    public final float getOffsetDistanceInPages(int i2) {
        if (i2 >= 0 && i2 <= getPageCount()) {
            return (i2 - getCurrentPage()) - getCurrentPageOffsetFraction();
        }
        throw new IllegalArgumentException(("page " + i2 + " is not within the range 0 to " + getPageCount()).toString());
    }

    public abstract int getPageCount();

    public final int getPageSize$foundation_release() {
        return this.q.getValue().getPageSize();
    }

    public final int getPageSizeWithSpacing$foundation_release() {
        return getPageSize$foundation_release() + getPageSpacing$foundation_release();
    }

    public final int getPageSpacing$foundation_release() {
        return this.q.getValue().getPageSpacing();
    }

    @dza
    public final mn8 getPinnedPages$foundation_release() {
        return this.D;
    }

    @dza
    /* JADX INFO: renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m3000getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.E;
    }

    public final float getPositionThresholdFraction$foundation_release() {
        return Math.min(this.r.mo648toPx0680j_4(lvb.getDefaultPositionThreshold()), getPageSize$foundation_release() / 2.0f) / getPageSize$foundation_release();
    }

    @dza
    public final nn8 getPrefetchState$foundation_release() {
        return this.x;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.m;
    }

    /* JADX INFO: renamed from: getPremeasureConstraints-msEJaDk$foundation_release, reason: not valid java name */
    public final long m3001getPremeasureConstraintsmsEJaDk$foundation_release() {
        return this.C;
    }

    @k1b
    public final zfd getRemeasurement$foundation_release() {
        return (zfd) this.A.getValue();
    }

    @dza
    public final agd getRemeasurementModifier$foundation_release() {
        return this.B;
    }

    public final int getSettledPage() {
        return ((Number) this.v.getValue()).intValue();
    }

    public final int getTargetPage() {
        return ((Number) this.w.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getUpDownDifference-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m3002getUpDownDifferenceF1C5BW0$foundation_release() {
        return ((kib) this.a.getValue()).m2909unboximpl();
    }

    @Override // defpackage.h9e
    public boolean isScrollInProgress() {
        return this.j.isScrollInProgress();
    }

    public final int matchScrollPositionWithKey$foundation_release(@dza xub xubVar, int i2) {
        return this.c.matchPageWithKey(xubVar, i2);
    }

    public final void requestScrollToPage(@nu7(from = 0) int i2, @it5(from = -0.5d, to = 0.5d) float f2) {
        if (isScrollInProgress()) {
            of1.launch$default(this.q.getValue().getCoroutineScope(), null, null, new d(null), 3, null);
        }
        snapToItem$foundation_release(i2, f2, false);
    }

    @Override // defpackage.h9e
    @k1b
    public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        return a(this, tqaVar, wm6Var, uy2Var);
    }

    @k1b
    public final Object scrollToPage(int i2, @it5(from = -0.5d, to = 0.5d) float f2, @dza uy2<? super u1h> uy2Var) {
        Object objScroll$default = h9e.scroll$default(this, null, new f(f2, i2, null), uy2Var, 1, null);
        return objScroll$default == w08.getCOROUTINE_SUSPENDED() ? objScroll$default : u1h.a;
    }

    public final void setDensity$foundation_release(@dza cz3 cz3Var) {
        this.r = cz3Var;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.m = z;
    }

    /* JADX INFO: renamed from: setPremeasureConstraints-BRTryo0$foundation_release, reason: not valid java name */
    public final void m3003setPremeasureConstraintsBRTryo0$foundation_release(long j) {
        this.C = j;
    }

    /* JADX INFO: renamed from: setUpDownDifference-k-4lQ0M$foundation_release, reason: not valid java name */
    public final void m3004setUpDownDifferencek4lQ0M$foundation_release(long j) {
        this.a.setValue(kib.m2888boximpl(j));
    }

    public final void snapToItem$foundation_release(int i2, float f2, boolean z) {
        this.c.requestPositionAndForgetLastKnownKey(i2, f2);
        if (!z) {
            hdb.m2164invalidateScopeimpl(this.F);
            return;
        }
        zfd remeasurement$foundation_release = getRemeasurement$foundation_release();
        if (remeasurement$foundation_release != null) {
            remeasurement$foundation_release.forceRemeasure();
        }
    }

    @u55
    public final void updateCurrentPage(@dza c9e c9eVar, int i2, @it5(from = -0.5d, to = 0.5d) float f2) {
        snapToItem$foundation_release(i2, f2, true);
    }

    @u55
    public final void updateTargetPage(@dza c9e c9eVar, int i2) {
        setProgrammaticScrollTargetPage(coerceInPageRange(i2));
    }

    public kvb(int i2, @it5(from = -0.5d, to = 0.5d) float f2, @k1b yrc yrcVar) {
        double d2 = f2;
        if (-0.5d > d2 || d2 > 0.5d) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f2 + " is not within the range -0.5 to 0.5").toString());
        }
        this.a = o7f.mutableStateOf$default(kib.m2888boximpl(kib.b.m2915getZeroF1C5BW0()), null, 2, null);
        this.b = wub.PagerLazyAnimateScrollScope(this);
        dvb dvbVar = new dvb(i2, f2, this);
        this.c = dvbVar;
        this.d = i2;
        this.f = Long.MAX_VALUE;
        this.j = i9e.ScrollableState(new g());
        this.m = true;
        this.n = -1;
        this.q = j7f.mutableStateOf(lvb.getEmptyLayoutInfo(), j7f.neverEqualPolicy());
        this.r = lvb.e;
        this.s = xw7.MutableInteractionSource();
        this.t = v6f.mutableIntStateOf(-1);
        this.u = v6f.mutableIntStateOf(i2);
        this.v = j7f.derivedStateOf(j7f.structuralEqualityPolicy(), new h());
        this.w = j7f.derivedStateOf(j7f.structuralEqualityPolicy(), new i());
        this.x = new nn8(yrcVar, null, 2, null);
        this.y = new qm8();
        this.z = new il0();
        this.A = o7f.mutableStateOf$default(null, null, 2, null);
        this.B = new c();
        this.C = nu2.Constraints$default(0, 0, 0, 0, 15, null);
        this.D = new mn8();
        dvbVar.getNearestRangeState();
        this.E = hdb.m2160constructorimpl$default(null, 1, null);
        this.F = hdb.m2160constructorimpl$default(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.G = o7f.mutableStateOf$default(bool, null, 2, null);
        this.H = o7f.mutableStateOf$default(bool, null, 2, null);
        this.I = o7f.mutableStateOf$default(bool, null, 2, null);
        this.J = o7f.mutableStateOf$default(bool, null, 2, null);
    }

    public /* synthetic */ kvb(int i2, float f2, yrc yrcVar, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? 0.0f : f2, (i3 & 4) != 0 ? null : yrcVar);
    }

    public /* synthetic */ kvb(int i2, float f2, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? 0.0f : f2);
    }

    public kvb(int i2, @it5(from = -0.5d, to = 0.5d) float f2) {
        this(i2, f2, null);
    }
}
