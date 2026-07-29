package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPagerMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,131:1\n33#2,6:132\n33#2,6:138\n33#2,6:144\n*S KotlinDebug\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n*L\n112#1:132,6\n115#1:138,6\n118#1:144,6\n*E\n"})
public final class avb implements tub, jy9 {
    public static final int u = 8;

    @dza
    public final List<py9> a;
    public final int b;
    public final int c;
    public final int d;

    @dza
    public final xqb e;
    public final int f;
    public final int g;
    public final boolean h;
    public final int i;

    @k1b
    public final py9 j;

    @k1b
    public final py9 k;
    public float l;
    public int m;
    public boolean n;

    @dza
    public final d6f o;
    public final boolean p;

    @dza
    public final List<py9> q;

    @dza
    public final List<py9> r;

    @dza
    public final r13 s;
    public final /* synthetic */ jy9 t;

    public avb(@dza List<py9> list, int i, int i2, int i3, @dza xqb xqbVar, int i4, int i5, boolean z, int i6, @k1b py9 py9Var, @k1b py9 py9Var2, float f, int i7, boolean z2, @dza d6f d6fVar, @dza jy9 jy9Var, boolean z3, @dza List<py9> list2, @dza List<py9> list3, @dza r13 r13Var) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = xqbVar;
        this.f = i4;
        this.g = i5;
        this.h = z;
        this.i = i6;
        this.j = py9Var;
        this.k = py9Var2;
        this.l = f;
        this.m = i7;
        this.n = z2;
        this.o = d6fVar;
        this.p = z3;
        this.q = list2;
        this.r = list3;
        this.s = r13Var;
        this.t = jy9Var;
    }

    @Override // defpackage.tub
    public int getAfterContentPadding() {
        return this.d;
    }

    @Override // defpackage.jy9
    @dza
    public Map<pm, Integer> getAlignmentLines() {
        return this.t.getAlignmentLines();
    }

    @Override // defpackage.tub
    public int getBeforeContentPadding() {
        return -getViewportStartOffset();
    }

    @Override // defpackage.tub
    public int getBeyondViewportPageCount() {
        return this.i;
    }

    public final boolean getCanScrollBackward() {
        py9 py9Var = this.j;
        return ((py9Var != null ? py9Var.getIndex() : 0) == 0 && this.m == 0) ? false : true;
    }

    public final boolean getCanScrollForward() {
        return this.n;
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.s;
    }

    @k1b
    public final py9 getCurrentPage() {
        return this.k;
    }

    public final float getCurrentPageOffsetFraction() {
        return this.l;
    }

    @dza
    public final List<py9> getExtraPagesAfter() {
        return this.r;
    }

    @dza
    public final List<py9> getExtraPagesBefore() {
        return this.q;
    }

    @k1b
    public final py9 getFirstVisiblePage() {
        return this.j;
    }

    public final int getFirstVisiblePageScrollOffset() {
        return this.m;
    }

    @Override // defpackage.jy9
    public int getHeight() {
        return this.t.getHeight();
    }

    @Override // defpackage.tub
    @dza
    public xqb getOrientation() {
        return this.e;
    }

    @Override // defpackage.tub
    public int getPageSize() {
        return this.b;
    }

    @Override // defpackage.tub
    public int getPageSpacing() {
        return this.c;
    }

    public final boolean getRemeasureNeeded() {
        return this.p;
    }

    @Override // defpackage.tub
    public boolean getReverseLayout() {
        return this.h;
    }

    @Override // defpackage.jy9
    @k1b
    public gm6<hud, u1h> getRulers() {
        return this.t.getRulers();
    }

    @Override // defpackage.tub
    @dza
    public d6f getSnapPosition() {
        return this.o;
    }

    @Override // defpackage.tub
    public int getViewportEndOffset() {
        return this.g;
    }

    @Override // defpackage.tub
    /* JADX INFO: renamed from: getViewportSize-YbymL2g, reason: not valid java name */
    public long mo793getViewportSizeYbymL2g() {
        return yu7.IntSize(getWidth(), getHeight());
    }

    @Override // defpackage.tub
    public int getViewportStartOffset() {
        return this.f;
    }

    @Override // defpackage.tub
    @dza
    public List<py9> getVisiblePagesInfo() {
        return this.a;
    }

    @Override // defpackage.jy9
    public int getWidth() {
        return this.t.getWidth();
    }

    @Override // defpackage.jy9
    public void placeChildren() {
        this.t.placeChildren();
    }

    public final void setCanScrollForward(boolean z) {
        this.n = z;
    }

    public final void setCurrentPageOffsetFraction(float f) {
        this.l = f;
    }

    public final void setFirstVisiblePageScrollOffset(int i) {
        this.m = i;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int i) {
        int i2;
        int pageSize = getPageSize() + getPageSpacing();
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        if (!this.p && !getVisiblePagesInfo().isEmpty() && this.j != null && (i2 = this.m - i) >= 0 && i2 < pageSize) {
            float f = pageSize != 0 ? i / pageSize : 0.0f;
            float f2 = this.l - f;
            if (this.k != null && f2 < 0.5f && f2 > -0.5f) {
                py9 py9Var = (py9) d92.first((List) getVisiblePagesInfo());
                py9 py9Var2 = (py9) d92.last((List) getVisiblePagesInfo());
                if (i >= 0 ? Math.min(getViewportStartOffset() - py9Var.getOffset(), getViewportEndOffset() - py9Var2.getOffset()) > i : Math.min((py9Var.getOffset() + pageSize) - getViewportStartOffset(), (py9Var2.getOffset() + pageSize) - getViewportEndOffset()) > (-i)) {
                    this.l -= f;
                    this.m -= i;
                    List<py9> visiblePagesInfo = getVisiblePagesInfo();
                    int size = visiblePagesInfo.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        visiblePagesInfo.get(i3).applyScrollDelta(i);
                    }
                    List<py9> list = this.q;
                    int size2 = list.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        list.get(i4).applyScrollDelta(i);
                    }
                    List<py9> list2 = this.r;
                    int size3 = list2.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        list2.get(i5).applyScrollDelta(i);
                    }
                    z = true;
                    z = true;
                    z = true;
                    if (!this.n && i > 0) {
                        this.n = true;
                    }
                }
            }
        }
        return z;
    }

    public /* synthetic */ avb(List list, int i, int i2, int i3, xqb xqbVar, int i4, int i5, boolean z, int i6, py9 py9Var, py9 py9Var2, float f, int i7, boolean z2, d6f d6fVar, jy9 jy9Var, boolean z3, List list2, List list3, r13 r13Var, int i8, oo3 oo3Var) {
        this(list, i, i2, i3, xqbVar, i4, i5, z, i6, py9Var, py9Var2, f, i7, z2, d6fVar, jy9Var, z3, (i8 & 131072) != 0 ? t82.emptyList() : list2, (i8 & 262144) != 0 ? t82.emptyList() : list3, r13Var);
    }
}
