package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,135:1\n33#2,6:136\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n*L\n121#1:136,6\n*E\n"})
public final class ml8 implements kl8, jy9 {
    public static final int s = 8;

    @k1b
    public final ql8 a;
    public int b;
    public boolean c;
    public float d;
    public final boolean e;

    @dza
    public final r13 f;

    @dza
    public final cz3 g;
    public final int h;

    @dza
    public final gm6<Integer, List<zvb<Integer, ku2>>> i;

    @dza
    public final List<nl8> j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;

    @dza
    public final xqb o;
    public final int p;
    public final int q;
    public final /* synthetic */ jy9 r;

    /* JADX WARN: Multi-variable type inference failed */
    public ml8(@k1b ql8 ql8Var, int i, boolean z, float f, @dza jy9 jy9Var, boolean z2, @dza r13 r13Var, @dza cz3 cz3Var, int i2, @dza gm6<? super Integer, ? extends List<zvb<Integer, ku2>>> gm6Var, @dza List<nl8> list, int i3, int i4, int i5, boolean z3, @dza xqb xqbVar, int i6, int i7) {
        this.a = ql8Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = z2;
        this.f = r13Var;
        this.g = cz3Var;
        this.h = i2;
        this.i = gm6Var;
        this.j = list;
        this.k = i3;
        this.l = i4;
        this.m = i5;
        this.n = z3;
        this.o = xqbVar;
        this.p = i6;
        this.q = i7;
        this.r = jy9Var;
    }

    @Override // defpackage.kl8
    public int getAfterContentPadding() {
        return this.p;
    }

    @Override // defpackage.jy9
    @dza
    public Map<pm, Integer> getAlignmentLines() {
        return this.r.getAlignmentLines();
    }

    @Override // defpackage.kl8
    public int getBeforeContentPadding() {
        return -getViewportStartOffset();
    }

    public final boolean getCanScrollBackward() {
        ql8 ql8Var = this.a;
        return ((ql8Var != null ? ql8Var.getIndex() : 0) == 0 && this.b == 0) ? false : true;
    }

    public final boolean getCanScrollForward() {
        return this.c;
    }

    public final float getConsumedScroll() {
        return this.d;
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.f;
    }

    @dza
    public final cz3 getDensity() {
        return this.g;
    }

    @k1b
    public final ql8 getFirstVisibleLine() {
        return this.a;
    }

    public final int getFirstVisibleLineScrollOffset() {
        return this.b;
    }

    @Override // defpackage.jy9
    public int getHeight() {
        return this.r.getHeight();
    }

    @Override // defpackage.kl8
    public int getMainAxisItemSpacing() {
        return this.q;
    }

    @Override // defpackage.kl8
    @dza
    public xqb getOrientation() {
        return this.o;
    }

    @dza
    public final gm6<Integer, List<zvb<Integer, ku2>>> getPrefetchInfoRetriever() {
        return this.i;
    }

    public final boolean getRemeasureNeeded() {
        return this.e;
    }

    @Override // defpackage.kl8
    public boolean getReverseLayout() {
        return this.n;
    }

    @Override // defpackage.jy9
    @k1b
    public gm6<hud, u1h> getRulers() {
        return this.r.getRulers();
    }

    public final int getSlotsPerLine() {
        return this.h;
    }

    @Override // defpackage.kl8
    public int getTotalItemsCount() {
        return this.m;
    }

    @Override // defpackage.kl8
    public int getViewportEndOffset() {
        return this.l;
    }

    @Override // defpackage.kl8
    /* JADX INFO: renamed from: getViewportSize-YbymL2g */
    public long mo2919getViewportSizeYbymL2g() {
        return yu7.IntSize(getWidth(), getHeight());
    }

    @Override // defpackage.kl8
    public int getViewportStartOffset() {
        return this.k;
    }

    @Override // defpackage.kl8
    @dza
    public List<nl8> getVisibleItemsInfo() {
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

    public final void setFirstVisibleLineScrollOffset(int i) {
        this.b = i;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int i) {
        ql8 ql8Var;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        if (!this.e && !getVisibleItemsInfo().isEmpty() && (ql8Var = this.a) != null) {
            int mainAxisSizeWithSpacings = ql8Var.getMainAxisSizeWithSpacings();
            int i2 = this.b - i;
            if (i2 >= 0 && i2 < mainAxisSizeWithSpacings) {
                nl8 nl8Var = (nl8) d92.first((List) getVisibleItemsInfo());
                nl8 nl8Var2 = (nl8) d92.last((List) getVisibleItemsInfo());
                if (!nl8Var.getNonScrollableItem() && !nl8Var2.getNonScrollableItem() && (i >= 0 ? Math.min(getViewportStartOffset() - bm8.offsetOnMainAxis(nl8Var, getOrientation()), getViewportEndOffset() - bm8.offsetOnMainAxis(nl8Var2, getOrientation())) > i : Math.min((bm8.offsetOnMainAxis(nl8Var, getOrientation()) + nl8Var.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (bm8.offsetOnMainAxis(nl8Var2, getOrientation()) + nl8Var2.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-i))) {
                    this.b -= i;
                    List<nl8> visibleItemsInfo = getVisibleItemsInfo();
                    int size = visibleItemsInfo.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        visibleItemsInfo.get(i3).applyScrollDelta(i);
                    }
                    this.d = i;
                    z = true;
                    z = true;
                    z = true;
                    if (!this.c && i > 0) {
                        this.c = true;
                    }
                }
            }
        }
        return z;
    }
}
