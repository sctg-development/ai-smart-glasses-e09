package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyGridScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollPosition.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n75#2:130\n108#2,2:131\n75#2:133\n108#2,2:134\n1#3:136\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollPosition.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollPosition\n*L\n35#1:130\n35#1:131,2\n38#1:133\n38#1:134,2\n*E\n"})
public final class xl8 {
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
    public xl8() {
        int i = 0;
        this(i, i, 3, null);
    }

    private final void setIndex(int i) {
        this.a.setIntValue(i);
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

    public final void updateFromMeasureResult(@dza ml8 ml8Var) {
        nl8[] items;
        nl8 nl8Var;
        nl8[] items2;
        nl8 nl8Var2;
        ql8 firstVisibleLine = ml8Var.getFirstVisibleLine();
        this.d = (firstVisibleLine == null || (items2 = firstVisibleLine.getItems()) == null || (nl8Var2 = (nl8) a80.firstOrNull(items2)) == null) ? null : nl8Var2.getKey();
        if (this.c || ml8Var.getTotalItemsCount() > 0) {
            this.c = true;
            int firstVisibleLineScrollOffset = ml8Var.getFirstVisibleLineScrollOffset();
            if (firstVisibleLineScrollOffset >= 0.0f) {
                ql8 firstVisibleLine2 = ml8Var.getFirstVisibleLine();
                update((firstVisibleLine2 == null || (items = firstVisibleLine2.getItems()) == null || (nl8Var = (nl8) a80.firstOrNull(items)) == null) ? 0 : nl8Var.getIndex(), firstVisibleLineScrollOffset);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + firstVisibleLineScrollOffset + ')').toString());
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

    public final int updateScrollPositionIfTheFirstItemWasMoved(@dza dl8 dl8Var, int i) {
        int iFindIndexByKey = bn8.findIndexByKey(dl8Var, this.d, i);
        if (i != iFindIndexByKey) {
            setIndex(iFindIndexByKey);
            this.e.update(i);
        }
        return iFindIndexByKey;
    }

    public xl8(int i, int i2) {
        this.a = v6f.mutableIntStateOf(i);
        this.b = v6f.mutableIntStateOf(i2);
        this.e = new in8(i, 90, 200);
    }

    public /* synthetic */ xl8(int i, int i2, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
