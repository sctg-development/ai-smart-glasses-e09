package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridScrollPosition.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,173:1\n75#2:174\n108#2,2:175\n75#2:177\n108#2,2:178\n13600#3,2:180\n116#4,2:182\n33#4,6:184\n118#4:190\n602#5,8:191\n602#5,8:199\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridScrollPosition.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition\n*L\n37#1:174\n37#1:175,2\n41#1:177\n41#1:178,2\n48#1:180,2\n86#1:182,2\n86#1:184,6\n86#1:190\n94#1:191,8\n146#1:199,8\n*E\n"})
@u55
public final class zp8 {
    public static final int i = 8;

    @dza
    public final wm6<Integer, Integer, int[]> a;

    @dza
    public int[] b;

    @dza
    public final uoa c;

    @dza
    public int[] d;

    @dza
    public final uoa e;
    public boolean f;

    @k1b
    public Object g;

    @dza
    public final in8 h;

    /* JADX WARN: Multi-variable type inference failed */
    public zp8(@dza int[] iArr, @dza int[] iArr2, @dza wm6<? super Integer, ? super Integer, int[]> wm6Var) {
        this.a = wm6Var;
        this.b = iArr;
        this.c = v6f.mutableIntStateOf(calculateFirstVisibleIndex(iArr));
        this.d = iArr2;
        this.e = v6f.mutableIntStateOf(calculateFirstVisibleScrollOffset(iArr, iArr2));
        Integer numMinOrNull = a80.minOrNull(iArr);
        this.h = new in8(numMinOrNull != null ? numMinOrNull.intValue() : 0, 90, 200);
    }

    private final int calculateFirstVisibleIndex(int[] iArr) {
        int i2 = Integer.MAX_VALUE;
        for (int i3 : iArr) {
            if (i3 <= 0) {
                return 0;
            }
            if (i2 > i3) {
                i2 = i3;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            return 0;
        }
        return i2;
    }

    private final int calculateFirstVisibleScrollOffset(int[] iArr, int[] iArr2) {
        int iCalculateFirstVisibleIndex = calculateFirstVisibleIndex(iArr);
        int length = iArr2.length;
        int iMin = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < length; i2++) {
            if (iArr[i2] == iCalculateFirstVisibleIndex) {
                iMin = Math.min(iMin, iArr2[i2]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    private final void setIndex(int i2) {
        this.c.setIntValue(i2);
    }

    private final void setScrollOffset(int i2) {
        this.e.setIntValue(i2);
    }

    private final void update(int[] iArr, int[] iArr2) {
        this.b = iArr;
        setIndex(calculateFirstVisibleIndex(iArr));
        this.d = iArr2;
        setScrollOffset(calculateFirstVisibleScrollOffset(iArr, iArr2));
    }

    public final int getIndex() {
        return this.c.getIntValue();
    }

    @dza
    public final int[] getIndices() {
        return this.b;
    }

    @dza
    public final in8 getNearestRangeState() {
        return this.h;
    }

    public final int getScrollOffset() {
        return this.e.getIntValue();
    }

    @dza
    public final int[] getScrollOffsets() {
        return this.d;
    }

    public final void requestPositionAndForgetLastKnownKey(int i2, int i3) {
        int[] iArrInvoke = this.a.invoke(Integer.valueOf(i2), Integer.valueOf(this.b.length));
        int length = iArrInvoke.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = i3;
        }
        update(iArrInvoke, iArr);
        this.h.update(i2);
        this.g = null;
    }

    public final void updateFromMeasureResult(@dza up8 up8Var) {
        wp8 wp8Var;
        int iCalculateFirstVisibleIndex = calculateFirstVisibleIndex(up8Var.getFirstVisibleItemIndices());
        List<wp8> visibleItemsInfo = up8Var.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                wp8Var = null;
                break;
            }
            wp8Var = visibleItemsInfo.get(i2);
            if (wp8Var.getIndex() == iCalculateFirstVisibleIndex) {
                break;
            } else {
                i2++;
            }
        }
        wp8 wp8Var2 = wp8Var;
        this.g = wp8Var2 != null ? wp8Var2.getKey() : null;
        this.h.update(iCalculateFirstVisibleIndex);
        if (this.f || up8Var.getTotalItemsCount() > 0) {
            this.f = true;
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                update(up8Var.getFirstVisibleItemIndices(), up8Var.getFirstVisibleItemScrollOffsets());
                u1h u1hVar = u1h.a;
            } finally {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            }
        }
    }

    public final void updateScrollOffset(@dza int[] iArr) {
        this.d = iArr;
        setScrollOffset(calculateFirstVisibleScrollOffset(this.b, iArr));
    }

    @dza
    @u55
    public final int[] updateScrollPositionIfTheFirstItemWasMoved(@dza an8 an8Var, @dza int[] iArr) {
        Object obj = this.g;
        Integer orNull = a80.getOrNull(iArr, 0);
        int iFindIndexByKey = bn8.findIndexByKey(an8Var, obj, orNull != null ? orNull.intValue() : 0);
        if (!a80.contains(iArr, iFindIndexByKey)) {
            this.h.update(iFindIndexByKey);
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                iArr = this.a.invoke(Integer.valueOf(iFindIndexByKey), Integer.valueOf(iArr.length));
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                this.b = iArr;
                setIndex(calculateFirstVisibleIndex(iArr));
            } catch (Throwable th) {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                throw th;
            }
        }
        return iArr;
    }
}
