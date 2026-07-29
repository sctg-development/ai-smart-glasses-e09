package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,265:1\n33#2,6:266\n33#2,6:272\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n*L\n190#1:266,6\n223#1:272,6\n*E\n"})
public final class up8 implements pp8, jy9 {
    public static final int u = 8;

    @dza
    public final int[] a;

    @dza
    public int[] b;
    public float c;

    @dza
    public final jy9 d;
    public boolean e;
    public final boolean f;
    public final boolean g;

    @dza
    public final dq8 h;

    @dza
    public final eq8 i;

    @dza
    public final cz3 j;
    public final int k;

    @dza
    public final List<wp8> l;
    public final long m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;

    @dza
    public final r13 s;

    @dza
    public final xqb t;

    public /* synthetic */ up8(int[] iArr, int[] iArr2, float f, jy9 jy9Var, boolean z, boolean z2, boolean z3, dq8 dq8Var, eq8 eq8Var, cz3 cz3Var, int i, List list, long j, int i2, int i3, int i4, int i5, int i6, r13 r13Var, oo3 oo3Var) {
        this(iArr, iArr2, f, jy9Var, z, z2, z3, dq8Var, eq8Var, cz3Var, i, list, j, i2, i3, i4, i5, i6, r13Var);
    }

    @Override // defpackage.pp8
    public int getAfterContentPadding() {
        return this.q;
    }

    @Override // defpackage.jy9
    @dza
    public Map<pm, Integer> getAlignmentLines() {
        return this.d.getAlignmentLines();
    }

    @Override // defpackage.pp8
    public int getBeforeContentPadding() {
        return this.p;
    }

    public final boolean getCanScrollBackward() {
        return this.a[0] != 0 || this.b[0] > 0;
    }

    public final boolean getCanScrollForward() {
        return this.e;
    }

    public final float getConsumedScroll() {
        return this.c;
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.s;
    }

    @dza
    public final cz3 getDensity() {
        return this.j;
    }

    @dza
    public final int[] getFirstVisibleItemIndices() {
        return this.a;
    }

    @dza
    public final int[] getFirstVisibleItemScrollOffsets() {
        return this.b;
    }

    @Override // defpackage.jy9
    public int getHeight() {
        return this.d.getHeight();
    }

    @Override // defpackage.pp8
    public int getMainAxisItemSpacing() {
        return this.r;
    }

    @dza
    public final jy9 getMeasureResult() {
        return this.d;
    }

    @Override // defpackage.pp8
    @dza
    public xqb getOrientation() {
        return this.t;
    }

    public final boolean getRemeasureNeeded() {
        return this.g;
    }

    @Override // defpackage.jy9
    @k1b
    public gm6<hud, u1h> getRulers() {
        return this.d.getRulers();
    }

    @dza
    public final dq8 getSlots() {
        return this.h;
    }

    @dza
    public final eq8 getSpanProvider() {
        return this.i;
    }

    @Override // defpackage.pp8
    public int getTotalItemsCount() {
        return this.k;
    }

    @Override // defpackage.pp8
    public int getViewportEndOffset() {
        return this.o;
    }

    @Override // defpackage.pp8
    /* JADX INFO: renamed from: getViewportSize-YbymL2g */
    public long mo3870getViewportSizeYbymL2g() {
        return this.m;
    }

    @Override // defpackage.pp8
    public int getViewportStartOffset() {
        return this.n;
    }

    @Override // defpackage.pp8
    @dza
    public List<wp8> getVisibleItemsInfo() {
        return this.l;
    }

    @Override // defpackage.jy9
    public int getWidth() {
        return this.d.getWidth();
    }

    public final boolean isVertical() {
        return this.f;
    }

    @Override // defpackage.jy9
    public void placeChildren() {
        this.d.placeChildren();
    }

    public final void setCanScrollForward(boolean z) {
        this.e = z;
    }

    public final void setConsumedScroll(float f) {
        this.c = f;
    }

    public final void setFirstVisibleItemScrollOffsets(@dza int[] iArr) {
        this.b = iArr;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int i) {
        if (this.g || getVisibleItemsInfo().isEmpty() || this.a.length == 0 || this.b.length == 0) {
            return false;
        }
        List<wp8> visibleItemsInfo = getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                wp8 wp8Var = visibleItemsInfo.get(i2);
                if (!wp8Var.getNonScrollableItem()) {
                    if ((wp8Var.getMainAxisOffset() <= 0) == (wp8Var.getMainAxisOffset() + i <= 0)) {
                        if (wp8Var.getMainAxisOffset() <= getViewportStartOffset()) {
                            if (i < 0) {
                                if ((wp8Var.getMainAxisOffset() + wp8Var.getMainAxisSizeWithSpacings()) - getViewportStartOffset() <= (-i)) {
                                    return false;
                                }
                            } else if (getViewportStartOffset() - wp8Var.getMainAxisOffset() <= i) {
                                return false;
                            }
                        }
                        if (wp8Var.getMainAxisOffset() + wp8Var.getMainAxisSizeWithSpacings() >= getViewportEndOffset()) {
                            if (i < 0) {
                                if ((wp8Var.getMainAxisOffset() + wp8Var.getMainAxisSizeWithSpacings()) - getViewportEndOffset() <= (-i)) {
                                    return false;
                                }
                            } else if (getViewportEndOffset() - wp8Var.getMainAxisOffset() <= i) {
                                return false;
                            }
                        }
                        i2++;
                    }
                }
                return false;
            }
            int length = this.b.length;
            int[] iArr = new int[length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.b[i3] - i;
            }
            this.b = iArr;
            List<wp8> visibleItemsInfo2 = getVisibleItemsInfo();
            int size2 = visibleItemsInfo2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                visibleItemsInfo2.get(i4).applyScrollDelta(i);
            }
            this.c = i;
            if (!this.e && i > 0) {
                this.e = true;
            }
            return true;
        }
    }

    private up8(int[] iArr, int[] iArr2, float f, jy9 jy9Var, boolean z, boolean z2, boolean z3, dq8 dq8Var, eq8 eq8Var, cz3 cz3Var, int i, List<wp8> list, long j, int i2, int i3, int i4, int i5, int i6, r13 r13Var) {
        this.a = iArr;
        this.b = iArr2;
        this.c = f;
        this.d = jy9Var;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = dq8Var;
        this.i = eq8Var;
        this.j = cz3Var;
        this.k = i;
        this.l = list;
        this.m = j;
        this.n = i2;
        this.o = i3;
        this.p = i4;
        this.q = i5;
        this.r = i6;
        this.s = r13Var;
        this.t = z2 ? xqb.Vertical : xqb.Horizontal;
    }
}
