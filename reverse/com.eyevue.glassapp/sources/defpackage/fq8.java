package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,595:1\n81#2:596\n107#2,2:597\n81#2:599\n107#2,2:600\n81#2:602\n1855#3,2:603\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n*L\n145#1:596\n145#1:597,2\n147#1:599\n147#1:600,2\n219#1:602\n507#1:603,2\n*E\n"})
public final class fq8 implements h9e {

    @dza
    public static final c w = new c(null);
    public static final int x = 8;

    @dza
    public static final o3e<fq8, Object> y = sw8.listSaver(a.a, b.a);

    @dza
    public final zp8 a;

    @dza
    public final jqa<up8> b;

    @dza
    public final op8 c;

    @dza
    public final jqa d;

    @dza
    public final jqa e;

    @dza
    public final ap8 f;

    @k1b
    public zfd g;

    @dza
    public final agd h;

    @dza
    public final il0 i;

    @dza
    public final qm8 j;
    public boolean k;

    @dza
    public final nn8 l;

    @dza
    public final h9e m;
    public float n;
    public int o;
    public int p;

    @dza
    public final Map<Integer, nn8.b> q;

    @dza
    public final voa r;

    @dza
    public final mn8 s;

    @dza
    public final LazyLayoutItemAnimator<wp8> t;

    @dza
    public final jqa<u1h> u;

    @dza
    public final jqa<u1h> v;

    public static final class a extends ah8 implements wm6<q3e, fq8, List<? extends int[]>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final List<int[]> invoke(@dza q3e q3eVar, @dza fq8 fq8Var) {
            return t82.listOf((Object[]) new int[][]{fq8Var.getScrollPosition$foundation_release().getIndices(), fq8Var.getScrollPosition$foundation_release().getScrollOffsets()});
        }
    }

    public static final class b extends ah8 implements gm6<List<? extends int[]>, fq8> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ fq8 invoke(List<? extends int[]> list) {
            return invoke2((List<int[]>) list);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final fq8 invoke2(@dza List<int[]> list) {
            return new fq8(list.get(0), list.get(1), null);
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<fq8, Object> getSaver() {
            return fq8.y;
        }

        private c() {
        }
    }

    public static final class d implements agd {
        public d() {
        }

        @Override // defpackage.agd
        public void onRemeasurementAvailable(@dza zfd zfdVar) {
            fq8.this.g = zfdVar;
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$requestScrollToItem$1", f = "LazyStaggeredGridState.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public e(uy2<? super e> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return fq8.this.new e(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                fq8 fq8Var = fq8.this;
                this.a = 1;
                if (y8e.stopScroll$default(fq8Var, null, this, 1, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState", f = "LazyStaggeredGridState.kt", i = {0, 0, 0}, l = {235, 236}, m = "scroll", n = {"this", "scrollPriority", "block"}, s = {"L$0", "L$1", "L$2"})
    public static final class f extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public f(uy2<? super f> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return fq8.this.scroll(null, null, this);
        }
    }

    public /* synthetic */ class g extends eo6 implements wm6<Integer, Integer, int[]> {
        public g(Object obj) {
            super(2, obj, fq8.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ int[] invoke(Integer num, Integer num2) {
            return invoke(num.intValue(), num2.intValue());
        }

        @dza
        public final int[] invoke(int i, int i2) {
            return ((fq8) this.receiver).fillNearestIndices(i, i2);
        }
    }

    @si3(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", f = "LazyStaggeredGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return fq8.this.new h(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            fq8.this.snapToItemInternal$foundation_release(this.c, this.d, true);
            return u1h.a;
        }
    }

    public static final class i extends ah8 implements gm6<Float, Float> {
        public i() {
            super(1);
        }

        @dza
        public final Float invoke(float f) {
            return Float.valueOf(-fq8.this.onScroll(-f));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }
    }

    public fq8(@dza int[] iArr, @dza int[] iArr2, @k1b yrc yrcVar) {
        zp8 zp8Var = new zp8(iArr, iArr2, new g(this));
        this.a = zp8Var;
        this.b = j7f.mutableStateOf(vp8.getEmptyLazyStaggeredGridLayoutInfo(), j7f.neverEqualPolicy());
        this.c = new op8();
        Boolean bool = Boolean.FALSE;
        this.d = o7f.mutableStateOf$default(bool, null, 2, null);
        this.e = o7f.mutableStateOf$default(bool, null, 2, null);
        this.f = new ap8(this);
        this.h = new d();
        this.i = new il0();
        this.j = new qm8();
        this.k = true;
        this.l = new nn8(yrcVar, null, 2, null);
        this.m = i9e.ScrollableState(new i());
        this.p = -1;
        this.q = new LinkedHashMap();
        this.r = xw7.MutableInteractionSource();
        this.s = new mn8();
        this.t = new LazyLayoutItemAnimator<>();
        zp8Var.getNearestRangeState();
        this.u = hdb.m2160constructorimpl$default(null, 1, null);
        this.v = hdb.m2160constructorimpl$default(null, 1, null);
    }

    public static /* synthetic */ void a(fq8 fq8Var, float f2, up8 up8Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            up8Var = fq8Var.b.getValue();
        }
        fq8Var.notifyPrefetch(f2, up8Var);
    }

    public static /* synthetic */ Object animateScrollToItem$default(fq8 fq8Var, int i2, int i3, uy2 uy2Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return fq8Var.animateScrollToItem(i2, i3, uy2Var);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(fq8 fq8Var, up8 up8Var, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        fq8Var.applyMeasureResult$foundation_release(up8Var, z);
    }

    private final void cancelPrefetchIfVisibleItemsChanged(pp8 pp8Var) {
        List<hp8> visibleItemsInfo = pp8Var.getVisibleItemsInfo();
        if (this.p == -1 || visibleItemsInfo.isEmpty()) {
            return;
        }
        int index = ((hp8) d92.first((List) visibleItemsInfo)).getIndex();
        int index2 = ((hp8) d92.last((List) visibleItemsInfo)).getIndex();
        int i2 = this.p;
        if (index > i2 || i2 > index2) {
            this.p = -1;
            Iterator<T> it = this.q.values().iterator();
            while (it.hasNext()) {
                ((nn8.b) it.next()).cancel();
            }
            this.q.clear();
        }
    }

    private final void clearLeftoverPrefetchHandles(Set<Integer> set) {
        Iterator<Map.Entry<Integer, nn8.b>> it = this.q.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, nn8.b> next = it.next();
            if (!set.contains(next.getKey())) {
                next.getValue().cancel();
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] fillNearestIndices(int i2, int i3) {
        int iMin;
        int[] iArr = new int[i3];
        if (this.b.getValue().getSpanProvider().isFullSpan(i2)) {
            q70.fill$default(iArr, i2, 0, 0, 6, (Object) null);
            return iArr;
        }
        this.c.ensureValidIndex(i2 + i3);
        int lane = this.c.getLane(i2);
        if (lane == -2 || lane == -1) {
            iMin = 0;
        } else {
            if (lane < 0) {
                throw new IllegalArgumentException(("Expected positive lane number, got " + lane + " instead.").toString());
            }
            iMin = Math.min(lane, i3);
        }
        int i4 = iMin;
        int iFindPreviousItemIndex = i2;
        for (int i5 = i4 - 1; -1 < i5; i5--) {
            iFindPreviousItemIndex = this.c.findPreviousItemIndex(iFindPreviousItemIndex, i5);
            iArr[i5] = iFindPreviousItemIndex;
            if (iFindPreviousItemIndex == -1) {
                q70.fill$default(iArr, -1, 0, i5, 2, (Object) null);
                break;
            }
        }
        iArr[i4] = i2;
        while (true) {
            i4++;
            if (i4 >= i3) {
                return iArr;
            }
            i2 = this.c.findNextItemIndex(i2, i4);
            iArr[i4] = i2;
        }
    }

    private final void notifyPrefetch(float f2, up8 up8Var) {
        int i2;
        if (!this.k || up8Var.getVisibleItemsInfo().isEmpty()) {
            return;
        }
        boolean z = f2 < 0.0f;
        int index = z ? ((wp8) d92.last((List) up8Var.getVisibleItemsInfo())).getIndex() : ((wp8) d92.first((List) up8Var.getVisibleItemsInfo())).getIndex();
        if (index == this.p) {
            return;
        }
        this.p = index;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        dq8 slots = up8Var.getSlots();
        int length = slots.getSizes().length;
        for (int i3 = 0; i3 < length; i3++) {
            index = z ? this.c.findNextItemIndex(index, i3) : this.c.findPreviousItemIndex(index, i3);
            if (index < 0 || index >= up8Var.getTotalItemsCount() || linkedHashSet.contains(Integer.valueOf(index))) {
                break;
            }
            linkedHashSet.add(Integer.valueOf(index));
            if (!this.q.containsKey(Integer.valueOf(index))) {
                boolean zIsFullSpan = up8Var.getSpanProvider().isFullSpan(index);
                int i4 = zIsFullSpan ? 0 : i3;
                int i5 = zIsFullSpan ? length : 1;
                if (i5 == 1) {
                    i2 = slots.getSizes()[i4];
                } else {
                    int i6 = slots.getPositions()[i4];
                    int i7 = (i4 + i5) - 1;
                    i2 = (slots.getPositions()[i7] + slots.getSizes()[i7]) - i6;
                }
                this.q.put(Integer.valueOf(index), this.l.m3434schedulePrefetch0kLqBqw(index, up8Var.getOrientation() == xqb.Vertical ? ku2.b.m2974fixedWidthOenEA2s(i2) : ku2.b.m2973fixedHeightOenEA2s(i2)));
            }
        }
        clearLeftoverPrefetchHandles(linkedHashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float onScroll(float f2) {
        if ((f2 < 0.0f && !getCanScrollForward()) || (f2 > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (Math.abs(this.n) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.n).toString());
        }
        float f3 = this.n + f2;
        this.n = f3;
        if (Math.abs(f3) > 0.5f) {
            up8 value = this.b.getValue();
            float f4 = this.n;
            if (value.tryToApplyScrollWithoutRemeasure(fq9.roundToInt(f4))) {
                applyMeasureResult$foundation_release(value, true);
                hdb.m2164invalidateScopeimpl(this.u);
                notifyPrefetch(f4 - this.n, value);
            } else {
                zfd zfdVar = this.g;
                if (zfdVar != null) {
                    zfdVar.forceRemeasure();
                }
                a(this, f4 - this.n, null, 2, null);
            }
        }
        if (Math.abs(this.n) <= 0.5f) {
            return f2;
        }
        float f5 = f2 - this.n;
        this.n = 0.0f;
        return f5;
    }

    public static /* synthetic */ void requestScrollToItem$default(fq8 fq8Var, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        fq8Var.requestScrollToItem(i2, i3);
    }

    public static /* synthetic */ Object scrollToItem$default(fq8 fq8Var, int i2, int i3, uy2 uy2Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return fq8Var.scrollToItem(i2, i3, uy2Var);
    }

    private void setCanScrollBackward(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    private void setCanScrollForward(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    @k1b
    public final Object animateScrollToItem(int i2, int i3, @dza uy2<? super u1h> uy2Var) {
        up8 value = this.b.getValue();
        Object objAnimateScrollToItem = nk8.animateScrollToItem(this.f, i2, i3, value.getSlots().getSizes().length * 100, value.getDensity(), uy2Var);
        return objAnimateScrollToItem == w08.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem : u1h.a;
    }

    public final void applyMeasureResult$foundation_release(@dza up8 up8Var, boolean z) {
        this.n -= up8Var.getConsumedScroll();
        this.b.setValue(up8Var);
        if (z) {
            this.a.updateScrollOffset(up8Var.getFirstVisibleItemScrollOffsets());
        } else {
            this.a.updateFromMeasureResult(up8Var);
            cancelPrefetchIfVisibleItemsChanged(up8Var);
        }
        setCanScrollBackward(up8Var.getCanScrollBackward());
        setCanScrollForward(up8Var.getCanScrollForward());
        this.o++;
    }

    @Override // defpackage.h9e
    public float dispatchRawDelta(float f2) {
        return this.m.dispatchRawDelta(f2);
    }

    @dza
    public final il0 getAwaitLayoutModifier$foundation_release() {
        return this.i;
    }

    @dza
    public final qm8 getBeyondBoundsInfo$foundation_release() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public boolean getCanScrollBackward() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h9e
    public boolean getCanScrollForward() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final int getFirstVisibleItemIndex() {
        return this.a.getIndex();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.a.getScrollOffset();
    }

    @dza
    public final ww7 getInteractionSource() {
        return this.r;
    }

    @dza
    public final LazyLayoutItemAnimator<wp8> getItemAnimator$foundation_release() {
        return this.t;
    }

    public final int getLaneCount$foundation_release() {
        return this.b.getValue().getSlots().getSizes().length;
    }

    @dza
    public final op8 getLaneInfo$foundation_release() {
        return this.c;
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledBackward() {
        return this.m.getLastScrolledBackward();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledForward() {
        return this.m.getLastScrolledForward();
    }

    @dza
    public final pp8 getLayoutInfo() {
        return this.b.getValue();
    }

    public final int getMeasurePassCount$foundation_release() {
        return this.o;
    }

    @dza
    /* JADX INFO: renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m1848getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
        return this.v;
    }

    @dza
    public final voa getMutableInteractionSource$foundation_release() {
        return this.r;
    }

    @dza
    public final lu7 getNearestRange$foundation_release() {
        return this.a.getNearestRangeState().getValue();
    }

    @dza
    public final mn8 getPinnedItems$foundation_release() {
        return this.s;
    }

    @dza
    /* JADX INFO: renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final jqa<u1h> m1849getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.u;
    }

    @dza
    public final nn8 getPrefetchState$foundation_release() {
        return this.l;
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
        return this.k;
    }

    @k1b
    public final zfd getRemeasurement$foundation_release() {
        return this.g;
    }

    @dza
    public final agd getRemeasurementModifier$foundation_release() {
        return this.h;
    }

    @dza
    public final zp8 getScrollPosition$foundation_release() {
        return this.a;
    }

    public final float getScrollToBeConsumed$foundation_release() {
        return this.n;
    }

    @Override // defpackage.h9e
    public boolean isScrollInProgress() {
        return this.m.isScrollInProgress();
    }

    public final void requestScrollToItem(@nu7(from = 0) int i2, int i3) {
        if (isScrollInProgress()) {
            of1.launch$default(this.b.getValue().getCoroutineScope(), null, null, new e(null), 3, null);
        }
        snapToItemInternal$foundation_release(i2, i3, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.h9e
    @k1b
    public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        f fVar;
        fq8 fq8Var;
        if (uy2Var instanceof f) {
            fVar = (f) uy2Var;
            int i2 = fVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.f = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(uy2Var);
            }
        } else {
            fVar = new f(uy2Var);
        }
        Object obj = fVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = fVar.f;
        if (i3 != 0) {
            if (i3 == 1) {
                wm6Var = (wm6) fVar.c;
                tqaVar = (tqa) fVar.b;
                fq8Var = (fq8) fVar.a;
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
        il0 il0Var = this.i;
        fVar.a = this;
        fVar.b = tqaVar;
        fVar.c = wm6Var;
        fVar.f = 1;
        if (il0Var.waitForFirstLayout(fVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        fq8Var = this;
        h9e h9eVar = fq8Var.m;
        fVar.a = null;
        fVar.b = null;
        fVar.c = null;
        fVar.f = 2;
        if (h9eVar.scroll(tqaVar, wm6Var, fVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return u1h.a;
    }

    @k1b
    public final Object scrollToItem(int i2, int i3, @dza uy2<? super u1h> uy2Var) {
        Object objScroll$default = h9e.scroll$default(this, null, new h(i2, i3, null), uy2Var, 1, null);
        return objScroll$default == w08.getCOROUTINE_SUSPENDED() ? objScroll$default : u1h.a;
    }

    public final void setMeasurePassCount$foundation_release(int i2) {
        this.o = i2;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z) {
        this.k = z;
    }

    public final void snapToItemInternal$foundation_release(int i2, int i3, boolean z) {
        boolean z2 = (this.a.getIndex() == i2 && this.a.getScrollOffset() == i3) ? false : true;
        if (z2) {
            this.t.reset();
        }
        up8 value = this.b.getValue();
        hp8 hp8VarFindVisibleItem = vp8.findVisibleItem(value, i2);
        if (hp8VarFindVisibleItem == null || !z2) {
            this.a.requestPositionAndForgetLastKnownKey(i2, i3);
        } else {
            int iM2080getYimpl = (value.getOrientation() == xqb.Vertical ? gu7.m2080getYimpl(hp8VarFindVisibleItem.mo2218getOffsetnOccac()) : gu7.m2079getXimpl(hp8VarFindVisibleItem.mo2218getOffsetnOccac())) + i3;
            int length = value.getFirstVisibleItemScrollOffsets().length;
            int[] iArr = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = value.getFirstVisibleItemScrollOffsets()[i4] + iM2080getYimpl;
            }
            this.a.updateScrollOffset(iArr);
        }
        if (!z) {
            hdb.m2164invalidateScopeimpl(this.v);
            return;
        }
        zfd zfdVar = this.g;
        if (zfdVar != null) {
            zfdVar.forceRemeasure();
        }
    }

    @dza
    public final int[] updateScrollPositionIfTheFirstItemWasMoved$foundation_release(@dza an8 an8Var, @dza int[] iArr) {
        return this.a.updateScrollPositionIfTheFirstItemWasMoved(an8Var, iArr);
    }

    public /* synthetic */ fq8(int i2, int i3, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public fq8(int i2, int i3) {
        this(new int[]{i2}, new int[]{i3}, null);
    }
}
