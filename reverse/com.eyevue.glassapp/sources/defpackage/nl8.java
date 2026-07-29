package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.a;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyGridMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n229#1:240\n229#1:241\n229#1:243\n33#2,6:234\n1#3:242\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n*L\n169#1:240\n173#1:241\n204#1:243\n79#1:234,6\n*E\n"})
public final class nl8 implements cl8, gn8 {
    public static final int C = 8;
    public int A;
    public boolean B;
    public final int d;

    @dza
    public final Object e;
    public final boolean f;
    public final int g;
    public final boolean h;

    @dza
    public final ti8 i;
    public final int j;
    public final int k;

    @dza
    public final List<t> l;
    public final long m;

    @k1b
    public final Object n;

    @dza
    public final LazyLayoutItemAnimator<nl8> o;
    public final long p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public int u;
    public int v;
    public int w;
    public final long x;
    public long y;
    public int z;

    public /* synthetic */ nl8(int i, Object obj, boolean z, int i2, int i3, boolean z2, ti8 ti8Var, int i4, int i5, List list, long j, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j2, int i6, int i7, oo3 oo3Var) {
        this(i, obj, z, i2, i3, z2, ti8Var, i4, i5, list, j, obj2, lazyLayoutItemAnimator, j2, i6, i7);
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m3432copy4Tuh3kE(long j, gm6<? super Integer, Integer> gm6Var) {
        int iM2079getXimpl = isVertical() ? gu7.m2079getXimpl(j) : gm6Var.invoke(Integer.valueOf(gu7.m2079getXimpl(j))).intValue();
        boolean zIsVertical = isVertical();
        int iM2080getYimpl = gu7.m2080getYimpl(j);
        if (zIsVertical) {
            iM2080getYimpl = gm6Var.invoke(Integer.valueOf(iM2080getYimpl)).intValue();
        }
        return hu7.IntOffset(iM2079getXimpl, iM2080getYimpl);
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m3433getMainAxisgyyYBs(long j) {
        return isVertical() ? gu7.m2080getYimpl(j) : gu7.m2079getXimpl(j);
    }

    public final void applyScrollDelta(int i) {
        if (getNonScrollableItem()) {
            return;
        }
        long jMo1043getOffsetnOccac = mo1043getOffsetnOccac();
        int iM2079getXimpl = isVertical() ? gu7.m2079getXimpl(jMo1043getOffsetnOccac) : gu7.m2079getXimpl(jMo1043getOffsetnOccac) + i;
        boolean zIsVertical = isVertical();
        int iM2080getYimpl = gu7.m2080getYimpl(jMo1043getOffsetnOccac);
        if (zIsVertical) {
            iM2080getYimpl += i;
        }
        this.y = hu7.IntOffset(iM2079getXimpl, iM2080getYimpl);
        int placeablesCount = getPlaceablesCount();
        for (int i2 = 0; i2 < placeablesCount; i2++) {
            a animation = this.o.getAnimation(getKey(), i2);
            if (animation != null) {
                long jM441getRawOffsetnOccac = animation.m441getRawOffsetnOccac();
                int iM2079getXimpl2 = isVertical() ? gu7.m2079getXimpl(jM441getRawOffsetnOccac) : Integer.valueOf(gu7.m2079getXimpl(jM441getRawOffsetnOccac) + i).intValue();
                boolean zIsVertical2 = isVertical();
                int iM2080getYimpl2 = gu7.m2080getYimpl(jM441getRawOffsetnOccac);
                if (zIsVertical2) {
                    iM2080getYimpl2 += i;
                }
                animation.m444setRawOffsetgyyYBs(hu7.IntOffset(iM2079getXimpl2, iM2080getYimpl2));
            }
        }
    }

    @Override // defpackage.cl8
    public int getColumn() {
        return this.A;
    }

    @Override // defpackage.gn8
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo1986getConstraintsmsEJaDk() {
        return this.p;
    }

    @Override // defpackage.cl8
    @k1b
    public Object getContentType() {
        return this.n;
    }

    public final int getCrossAxisSize() {
        return this.g;
    }

    @Override // defpackage.cl8, defpackage.gn8
    public int getIndex() {
        return this.d;
    }

    @Override // defpackage.cl8, defpackage.gn8
    @dza
    public Object getKey() {
        return this.e;
    }

    @Override // defpackage.gn8
    public int getLane() {
        return this.q;
    }

    public final int getMainAxisSize() {
        return this.s;
    }

    @Override // defpackage.gn8
    public int getMainAxisSizeWithSpacings() {
        return this.t;
    }

    @Override // defpackage.gn8
    public boolean getNonScrollableItem() {
        return this.B;
    }

    @Override // defpackage.gn8
    /* JADX INFO: renamed from: getOffset-Bjo55l4 */
    public long mo1987getOffsetBjo55l4(int i) {
        return mo1043getOffsetnOccac();
    }

    @Override // defpackage.cl8
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo1043getOffsetnOccac() {
        return this.y;
    }

    @Override // defpackage.gn8
    @k1b
    public Object getParentData(int i) {
        return this.l.get(i).getParentData();
    }

    @Override // defpackage.gn8
    public int getPlaceablesCount() {
        return this.l.size();
    }

    @Override // defpackage.cl8
    public int getRow() {
        return this.z;
    }

    @Override // defpackage.cl8
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo1044getSizeYbymL2g() {
        return this.x;
    }

    @Override // defpackage.gn8
    public int getSpan() {
        return this.r;
    }

    @Override // defpackage.gn8
    public boolean isVertical() {
        return this.f;
    }

    public final void place(@dza t.a aVar) {
        gx6 layer;
        if (this.u == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int placeablesCount = getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            t tVar = this.l.get(i);
            int mainAxisSize = this.v - getMainAxisSize(tVar);
            int i2 = this.w;
            long jMo1043getOffsetnOccac = mo1043getOffsetnOccac();
            a animation = this.o.getAnimation(getKey(), i);
            if (animation != null) {
                long jM2083plusqkQi6aY = gu7.m2083plusqkQi6aY(jMo1043getOffsetnOccac, animation.m440getPlacementDeltanOccac());
                if ((m3433getMainAxisgyyYBs(jMo1043getOffsetnOccac) <= mainAxisSize && m3433getMainAxisgyyYBs(jM2083plusqkQi6aY) <= mainAxisSize) || (m3433getMainAxisgyyYBs(jMo1043getOffsetnOccac) >= i2 && m3433getMainAxisgyyYBs(jM2083plusqkQi6aY) >= i2)) {
                    animation.cancelPlacementAnimation();
                }
                layer = animation.getLayer();
                jMo1043getOffsetnOccac = jM2083plusqkQi6aY;
            } else {
                layer = null;
            }
            if (this.h) {
                jMo1043getOffsetnOccac = hu7.IntOffset(isVertical() ? gu7.m2079getXimpl(jMo1043getOffsetnOccac) : (this.u - gu7.m2079getXimpl(jMo1043getOffsetnOccac)) - getMainAxisSize(tVar), isVertical() ? (this.u - gu7.m2080getYimpl(jMo1043getOffsetnOccac)) - getMainAxisSize(tVar) : gu7.m2080getYimpl(jMo1043getOffsetnOccac));
            }
            long jM2083plusqkQi6aY2 = gu7.m2083plusqkQi6aY(jMo1043getOffsetnOccac, this.m);
            if (animation != null) {
                animation.m442setFinalOffsetgyyYBs(jM2083plusqkQi6aY2);
            }
            if (isVertical()) {
                if (layer != null) {
                    t.a.m689placeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY2, layer, 0.0f, 4, (Object) null);
                } else {
                    t.a.m688placeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY2, 0.0f, (gm6) null, 6, (Object) null);
                }
            } else if (layer != null) {
                t.a.m687placeRelativeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY2, layer, 0.0f, 4, (Object) null);
            } else {
                t.a.m686placeRelativeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY2, 0.0f, (gm6) null, 6, (Object) null);
            }
        }
    }

    @Override // defpackage.gn8
    public void position(int i, int i2, int i3, int i4) {
        position(i, i2, i3, i4, -1, -1);
    }

    @Override // defpackage.gn8
    public void setNonScrollableItem(boolean z) {
        this.B = z;
    }

    public final void updateMainAxisLayoutSize(int i) {
        this.u = i;
        this.w = i + this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private nl8(int i, Object obj, boolean z, int i2, int i3, boolean z2, ti8 ti8Var, int i4, int i5, List<? extends t> list, long j, Object obj2, LazyLayoutItemAnimator<nl8> lazyLayoutItemAnimator, long j2, int i6, int i7) {
        this.d = i;
        this.e = obj;
        this.f = z;
        this.g = i2;
        this.h = z2;
        this.i = ti8Var;
        this.j = i4;
        this.k = i5;
        this.l = list;
        this.m = j;
        this.n = obj2;
        this.o = lazyLayoutItemAnimator;
        this.p = j2;
        this.q = i6;
        this.r = i7;
        this.u = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            t tVar = (t) list.get(i8);
            iMax = Math.max(iMax, isVertical() ? tVar.getHeight() : tVar.getWidth());
        }
        this.s = iMax;
        this.t = y6d.coerceAtLeast(iMax + i3, 0);
        this.x = isVertical() ? yu7.IntSize(this.g, iMax) : yu7.IntSize(iMax, this.g);
        this.y = gu7.b.m2089getZeronOccac();
        this.z = -1;
        this.A = -1;
    }

    private final int getMainAxisSize(t tVar) {
        return isVertical() ? tVar.getHeight() : tVar.getWidth();
    }

    public final void position(int i, int i2, int i3, int i4, int i5, int i6) {
        this.u = isVertical() ? i4 : i3;
        if (!isVertical()) {
            i3 = i4;
        }
        if (isVertical() && this.i == ti8.Rtl) {
            i2 = (i3 - i2) - this.g;
        }
        this.y = isVertical() ? hu7.IntOffset(i2, i) : hu7.IntOffset(i, i2);
        this.z = i5;
        this.A = i6;
        this.v = -this.j;
        this.w = this.u + this.k;
    }
}
