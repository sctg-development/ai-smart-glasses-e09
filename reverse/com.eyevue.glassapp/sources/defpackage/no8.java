package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyListScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollPosition.kt\nandroidx/compose/foundation/lazy/LazyListScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n75#2:129\n108#2,2:130\n75#2:132\n108#2,2:133\n1#3:135\n*S KotlinDebug\n*F\n+ 1 LazyListScrollPosition.kt\nandroidx/compose/foundation/lazy/LazyListScrollPosition\n*L\n34#1:129\n34#1:130,2\n36#1:132\n36#1:133,2\n*E\n"})
public final class no8 {
    public static final int f = 8;

    @dza
    public final uoa a;

    @dza
    public final uoa b;
    public boolean c;

    @k1b
    public Object d;

    @dza
    public final in8 e;

    /* JADX WARN: Illegal instructions before constructor call */
    public no8() {
        int i = 0;
        this(i, i, 3, null);
    }

    private final void setScrollOffset(int i) {
        this.b.setIntValue(i);
    }

    private final void update(int i, int i2) {
        if (i >= 0.0f) {
            setIndex(i);
            this.e.update(i);
            setScrollOffset(i2);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
        }
    }

    public final int getIndex() {
        return this.a.getIntValue();
    }

    @dza
    public final in8 getNearestRangeState() {
        return this.e;
    }

    public final int getScrollOffset() {
        return this.b.getIntValue();
    }

    public final void requestPositionAndForgetLastKnownKey(int i, int i2) {
        update(i, i2);
        this.d = null;
    }

    public final void setIndex(int i) {
        this.a.setIntValue(i);
    }

    public final void updateFromMeasureResult(@dza fo8 fo8Var) {
        go8 firstVisibleItem = fo8Var.getFirstVisibleItem();
        this.d = firstVisibleItem != null ? firstVisibleItem.getKey() : null;
        if (this.c || fo8Var.getTotalItemsCount() > 0) {
            this.c = true;
            int firstVisibleItemScrollOffset = fo8Var.getFirstVisibleItemScrollOffset();
            if (firstVisibleItemScrollOffset >= 0.0f) {
                go8 firstVisibleItem2 = fo8Var.getFirstVisibleItem();
                update(firstVisibleItem2 != null ? firstVisibleItem2.getIndex() : 0, firstVisibleItemScrollOffset);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + firstVisibleItemScrollOffset + ')').toString());
            }
        }
    }

    public final void updateScrollOffset(int i) {
        if (i >= 0.0f) {
            setScrollOffset(i);
            return;
        }
        throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
    }

    @u55
    public final int updateScrollPositionIfTheFirstItemWasMoved(@dza zn8 zn8Var, int i) {
        int iFindIndexByKey = bn8.findIndexByKey(zn8Var, this.d, i);
        if (i != iFindIndexByKey) {
            setIndex(iFindIndexByKey);
            this.e.update(i);
        }
        return iFindIndexByKey;
    }

    public no8(int i, int i2) {
        this.a = v6f.mutableIntStateOf(i);
        this.b = v6f.mutableIntStateOf(i2);
        this.e = new in8(i, 30, 100);
    }

    public /* synthetic */ no8(int i, int i2, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
