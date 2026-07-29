package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPagerScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPositionKt\n*L\n1#1,146:1\n75#2:147\n108#2,2:148\n76#3:150\n109#3,2:151\n136#4,4:153\n*S KotlinDebug\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n*L\n38#1:147\n38#1:148,2\n41#1:150\n41#1:151,2\n114#1:153,4\n*E\n"})
public final class dvb {
    public static final int g = 8;

    @dza
    public final kvb a;

    @dza
    public final uoa b;

    @dza
    public final loa c;
    public boolean d;

    @k1b
    public Object e;

    @dza
    public final in8 f;

    public dvb(int i, float f, @dza kvb kvbVar) {
        this.a = kvbVar;
        this.b = v6f.mutableIntStateOf(i);
        this.c = vtc.mutableFloatStateOf(f);
        this.f = new in8(i, 30, 100);
    }

    private final void setCurrentPage(int i) {
        this.b.setIntValue(i);
    }

    private final void setCurrentPageOffsetFraction(float f) {
        this.c.setFloatValue(f);
    }

    private final void update(int i, float f) {
        setCurrentPage(i);
        this.f.update(i);
        setCurrentPageOffsetFraction(f);
    }

    public final void applyScrollDelta(int i) {
        setCurrentPageOffsetFraction(getCurrentPageOffsetFraction() + (this.a.getPageSizeWithSpacing$foundation_release() == 0 ? 0.0f : i / this.a.getPageSizeWithSpacing$foundation_release()));
    }

    public final int getCurrentPage() {
        return this.b.getIntValue();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.c.getFloatValue();
    }

    @dza
    public final in8 getNearestRangeState() {
        return this.f;
    }

    @dza
    public final kvb getState() {
        return this.a;
    }

    public final int matchPageWithKey(@dza xub xubVar, int i) {
        int iFindIndexByKey = bn8.findIndexByKey(xubVar, this.e, i);
        if (i != iFindIndexByKey) {
            setCurrentPage(iFindIndexByKey);
            this.f.update(i);
        }
        return iFindIndexByKey;
    }

    public final void requestPositionAndForgetLastKnownKey(int i, float f) {
        update(i, f);
        this.e = null;
    }

    public final void updateCurrentPageOffsetFraction(float f) {
        setCurrentPageOffsetFraction(f);
    }

    public final void updateFromMeasureResult(@dza avb avbVar) {
        py9 currentPage = avbVar.getCurrentPage();
        this.e = currentPage != null ? currentPage.getKey() : null;
        if (this.d || !avbVar.getVisiblePagesInfo().isEmpty()) {
            this.d = true;
            py9 currentPage2 = avbVar.getCurrentPage();
            update(currentPage2 != null ? currentPage2.getIndex() : 0, avbVar.getCurrentPageOffsetFraction());
        }
    }

    public /* synthetic */ dvb(int i, float f, kvb kvbVar, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0.0f : f, kvbVar);
    }
}
