package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyListMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,134:1\n33#2,6:135\n*S KotlinDebug\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n*L\n120#1:135,6\n*E\n"})
public final class fo8 implements do8, jy9 {
    public static final int s = 8;

    @k1b
    public final go8 a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;

    @dza
    public final r13 g;

    @dza
    public final cz3 h;
    public final long i;

    @dza
    public final List<go8> j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;

    @dza
    public final xqb o;
    public final int p;
    public final int q;
    public final /* synthetic */ jy9 r;

    public /* synthetic */ fo8(go8 go8Var, int i, boolean z, float f, jy9 jy9Var, float f2, boolean z2, r13 r13Var, cz3 cz3Var, long j, List list, int i2, int i3, int i4, boolean z3, xqb xqbVar, int i5, int i6, oo3 oo3Var) {
        this(go8Var, i, z, f, jy9Var, f2, z2, r13Var, cz3Var, j, list, i2, i3, i4, z3, xqbVar, i5, i6);
    }

    @Override // defpackage.do8
    public int getAfterContentPadding() {
        return this.p;
    }

    @Override // defpackage.jy9
    @dza
    public Map<pm, Integer> getAlignmentLines() {
        return this.r.getAlignmentLines();
    }

    @Override // defpackage.do8
    public int getBeforeContentPadding() {
        return -getViewportStartOffset();
    }

    public final boolean getCanScrollBackward() {
        go8 go8Var = this.a;
        return ((go8Var != null ? go8Var.getIndex() : 0) == 0 && this.b == 0) ? false : true;
    }

    public final boolean getCanScrollForward() {
        return this.c;
    }

    /* JADX INFO: renamed from: getChildConstraints-msEJaDk, reason: not valid java name */
    public final long m1847getChildConstraintsmsEJaDk() {
        return this.i;
    }

    public final float getConsumedScroll() {
        return this.d;
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.g;
    }

    @dza
    public final cz3 getDensity() {
        return this.h;
    }

    @k1b
    public final go8 getFirstVisibleItem() {
        return this.a;
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.b;
    }

    @Override // defpackage.jy9
    public int getHeight() {
        return this.r.getHeight();
    }

    @Override // defpackage.do8
    public int getMainAxisItemSpacing() {
        return this.q;
    }

    @Override // defpackage.do8
    @dza
    public xqb getOrientation() {
        return this.o;
    }

    public final boolean getRemeasureNeeded() {
        return this.f;
    }

    @Override // defpackage.do8
    public boolean getReverseLayout() {
        return this.n;
    }

    @Override // defpackage.jy9
    @k1b
    public gm6<hud, u1h> getRulers() {
        return this.r.getRulers();
    }

    public final float getScrollBackAmount() {
        return this.e;
    }

    @Override // defpackage.do8
    public int getTotalItemsCount() {
        return this.m;
    }

    @Override // defpackage.do8
    public int getViewportEndOffset() {
        return this.l;
    }

    @Override // defpackage.do8
    /* JADX INFO: renamed from: getViewportSize-YbymL2g */
    public long mo1460getViewportSizeYbymL2g() {
        return yu7.IntSize(getWidth(), getHeight());
    }

    @Override // defpackage.do8
    public int getViewportStartOffset() {
        return this.k;
    }

    @Override // defpackage.do8
    @dza
    public List<go8> getVisibleItemsInfo() {
        return this.j;
    }

    @Override // defpackage.jy9
    public int getWidth() {
        return this.r.getWidth();
    }

    @Override // defpackage.jy9
    public void placeChildren() {
        this.r.placeChildren();
    }

    public final void setCanScrollForward(boolean z) {
        this.c = z;
    }

    public final void setConsumedScroll(float f) {
        this.d = f;
    }

    public final void setFirstVisibleItemScrollOffset(int i) {
        this.b = i;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int i, boolean z) {
        go8 go8Var;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        if (!this.f && !getVisibleItemsInfo().isEmpty() && (go8Var = this.a) != null) {
            int mainAxisSizeWithSpacings = go8Var.getMainAxisSizeWithSpacings();
            int i2 = this.b - i;
            if (i2 >= 0 && i2 < mainAxisSizeWithSpacings) {
                go8 go8Var2 = (go8) d92.first((List) getVisibleItemsInfo());
                go8 go8Var3 = (go8) d92.last((List) getVisibleItemsInfo());
                if (!go8Var2.getNonScrollableItem() && !go8Var3.getNonScrollableItem() && (i >= 0 ? Math.min(getViewportStartOffset() - go8Var2.getOffset(), getViewportEndOffset() - go8Var3.getOffset()) > i : Math.min((go8Var2.getOffset() + go8Var2.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (go8Var3.getOffset() + go8Var3.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-i))) {
                    this.b -= i;
                    List<go8> visibleItemsInfo = getVisibleItemsInfo();
                    int size = visibleItemsInfo.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        visibleItemsInfo.get(i3).applyScrollDelta(i, z);
                    }
                    this.d = i;
                    z2 = true;
                    z2 = true;
                    z2 = true;
                    if (!this.c && i > 0) {
                        this.c = true;
                    }
                }
            }
        }
        return z2;
    }

    private fo8(go8 go8Var, int i, boolean z, float f, jy9 jy9Var, float f2, boolean z2, r13 r13Var, cz3 cz3Var, long j, List<go8> list, int i2, int i3, int i4, boolean z3, xqb xqbVar, int i5, int i6) {
        this.a = go8Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = f2;
        this.f = z2;
        this.g = r13Var;
        this.h = cz3Var;
        this.i = j;
        this.j = list;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = z3;
        this.o = xqbVar;
        this.p = i5;
        this.q = i6;
        this.r = jy9Var;
    }
}
