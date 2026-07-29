package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.a;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyListMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n258#1:275\n258#1:277\n33#2,6:263\n69#2,6:269\n1#3:276\n*S KotlinDebug\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n*L\n187#1:275\n231#1:277\n101#1:263,6\n137#1:269,6\n*E\n"})
public final class go8 implements yn8, gn8 {
    public static final int D = 8;
    public int A;
    public int B;

    @dza
    public final int[] C;
    public final int d;

    @dza
    public final List<t> e;
    public final boolean f;

    @k1b
    public final om.b g;

    @k1b
    public final om.c h;

    @dza
    public final ti8 i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final long n;

    @dza
    public final Object o;

    @k1b
    public final Object p;

    @dza
    public final LazyLayoutItemAnimator<go8> q;
    public final long r;
    public int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public boolean y;
    public int z;

    @u55
    public /* synthetic */ go8(int i, List list, boolean z, om.b bVar, om.c cVar, ti8 ti8Var, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j2, oo3 oo3Var) {
        this(i, list, z, bVar, cVar, ti8Var, z2, i2, i3, i4, j, obj, obj2, lazyLayoutItemAnimator, j2);
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m1988copy4Tuh3kE(long j, gm6<? super Integer, Integer> gm6Var) {
        int iM2079getXimpl = isVertical() ? gu7.m2079getXimpl(j) : gm6Var.invoke(Integer.valueOf(gu7.m2079getXimpl(j))).intValue();
        boolean zIsVertical = isVertical();
        int iM2080getYimpl = gu7.m2080getYimpl(j);
        if (zIsVertical) {
            iM2080getYimpl = gm6Var.invoke(Integer.valueOf(iM2080getYimpl)).intValue();
        }
        return hu7.IntOffset(iM2079getXimpl, iM2080getYimpl);
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m1989getMainAxisgyyYBs(long j) {
        return isVertical() ? gu7.m2080getYimpl(j) : gu7.m2079getXimpl(j);
    }

    private final int getMainAxisSize(t tVar) {
        return isVertical() ? tVar.getHeight() : tVar.getWidth();
    }

    public final void applyScrollDelta(int i, boolean z) {
        if (getNonScrollableItem()) {
            return;
        }
        this.s = getOffset() + i;
        int length = this.C.length;
        for (int i2 = 0; i2 < length; i2++) {
            if ((isVertical() && i2 % 2 == 1) || (!isVertical() && i2 % 2 == 0)) {
                int[] iArr = this.C;
                iArr[i2] = iArr[i2] + i;
            }
        }
        if (z) {
            int placeablesCount = getPlaceablesCount();
            for (int i3 = 0; i3 < placeablesCount; i3++) {
                a animation = this.q.getAnimation(getKey(), i3);
                if (animation != null) {
                    long jM441getRawOffsetnOccac = animation.m441getRawOffsetnOccac();
                    int iM2079getXimpl = isVertical() ? gu7.m2079getXimpl(jM441getRawOffsetnOccac) : Integer.valueOf(gu7.m2079getXimpl(jM441getRawOffsetnOccac) + i).intValue();
                    boolean zIsVertical = isVertical();
                    int iM2080getYimpl = gu7.m2080getYimpl(jM441getRawOffsetnOccac);
                    if (zIsVertical) {
                        iM2080getYimpl += i;
                    }
                    animation.m444setRawOffsetgyyYBs(hu7.IntOffset(iM2079getXimpl, iM2080getYimpl));
                }
            }
        }
    }

    @Override // defpackage.gn8
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo1986getConstraintsmsEJaDk() {
        return this.r;
    }

    @Override // defpackage.yn8
    @k1b
    public Object getContentType() {
        return this.p;
    }

    public final int getCrossAxisSize() {
        return this.x;
    }

    @Override // defpackage.yn8, defpackage.gn8
    public int getIndex() {
        return this.d;
    }

    @Override // defpackage.yn8, defpackage.gn8
    @dza
    public Object getKey() {
        return this.o;
    }

    @Override // defpackage.gn8
    public int getLane() {
        return this.u;
    }

    @Override // defpackage.gn8
    public int getMainAxisSizeWithSpacings() {
        return this.w;
    }

    @Override // defpackage.gn8
    public boolean getNonScrollableItem() {
        return this.y;
    }

    @Override // defpackage.yn8
    public int getOffset() {
        return this.s;
    }

    @Override // defpackage.gn8
    /* JADX INFO: renamed from: getOffset-Bjo55l4 */
    public long mo1987getOffsetBjo55l4(int i) {
        int[] iArr = this.C;
        int i2 = i * 2;
        return hu7.IntOffset(iArr[i2], iArr[i2 + 1]);
    }

    @Override // defpackage.gn8
    @k1b
    public Object getParentData(int i) {
        return this.e.get(i).getParentData();
    }

    @Override // defpackage.gn8
    public int getPlaceablesCount() {
        return this.e.size();
    }

    @Override // defpackage.yn8
    public int getSize() {
        return this.t;
    }

    @Override // defpackage.gn8
    public int getSpan() {
        return this.v;
    }

    @Override // defpackage.gn8
    public boolean isVertical() {
        return this.f;
    }

    public final void place(@dza t.a aVar, boolean z) {
        gx6 layer;
        if (this.z == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int placeablesCount = getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            t tVar = this.e.get(i);
            int mainAxisSize = this.A - getMainAxisSize(tVar);
            int i2 = this.B;
            long jMo1987getOffsetBjo55l4 = mo1987getOffsetBjo55l4(i);
            a animation = this.q.getAnimation(getKey(), i);
            if (animation != null) {
                if (z) {
                    animation.m443setLookaheadOffsetgyyYBs(jMo1987getOffsetBjo55l4);
                } else {
                    if (!gu7.m2078equalsimpl0(animation.m439getLookaheadOffsetnOccac(), a.s.m445getNotInitializednOccac())) {
                        jMo1987getOffsetBjo55l4 = animation.m439getLookaheadOffsetnOccac();
                    }
                    long jM2083plusqkQi6aY = gu7.m2083plusqkQi6aY(jMo1987getOffsetBjo55l4, animation.m440getPlacementDeltanOccac());
                    if ((m1989getMainAxisgyyYBs(jMo1987getOffsetBjo55l4) <= mainAxisSize && m1989getMainAxisgyyYBs(jM2083plusqkQi6aY) <= mainAxisSize) || (m1989getMainAxisgyyYBs(jMo1987getOffsetBjo55l4) >= i2 && m1989getMainAxisgyyYBs(jM2083plusqkQi6aY) >= i2)) {
                        animation.cancelPlacementAnimation();
                    }
                    jMo1987getOffsetBjo55l4 = jM2083plusqkQi6aY;
                }
                layer = animation.getLayer();
            } else {
                layer = null;
            }
            if (this.j) {
                jMo1987getOffsetBjo55l4 = hu7.IntOffset(isVertical() ? gu7.m2079getXimpl(jMo1987getOffsetBjo55l4) : (this.z - gu7.m2079getXimpl(jMo1987getOffsetBjo55l4)) - getMainAxisSize(tVar), isVertical() ? (this.z - gu7.m2080getYimpl(jMo1987getOffsetBjo55l4)) - getMainAxisSize(tVar) : gu7.m2080getYimpl(jMo1987getOffsetBjo55l4));
            }
            long jM2083plusqkQi6aY2 = gu7.m2083plusqkQi6aY(jMo1987getOffsetBjo55l4, this.n);
            if (!z && animation != null) {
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
        position(i, i3, i4);
    }

    @Override // defpackage.gn8
    public void setNonScrollableItem(boolean z) {
        this.y = z;
    }

    public final void updateMainAxisLayoutSize(int i) {
        this.z = i;
        this.B = i + this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private go8(int i, List<? extends t> list, boolean z, om.b bVar, om.c cVar, ti8 ti8Var, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyLayoutItemAnimator<go8> lazyLayoutItemAnimator, long j2) {
        this.d = i;
        this.e = list;
        this.f = z;
        this.g = bVar;
        this.h = cVar;
        this.i = ti8Var;
        this.j = z2;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = j;
        this.o = obj;
        this.p = obj2;
        this.q = lazyLayoutItemAnimator;
        this.r = j2;
        this.v = 1;
        this.z = Integer.MIN_VALUE;
        int size = list.size();
        int height = 0;
        int iMax = 0;
        for (int i5 = 0; i5 < size; i5++) {
            t tVar = (t) list.get(i5);
            height += isVertical() ? tVar.getHeight() : tVar.getWidth();
            iMax = Math.max(iMax, !isVertical() ? tVar.getHeight() : tVar.getWidth());
        }
        this.t = height;
        this.w = y6d.coerceAtLeast(getSize() + this.m, 0);
        this.x = iMax;
        this.C = new int[this.e.size() * 2];
    }

    public final void position(int i, int i2, int i3) {
        int width;
        this.s = i;
        this.z = isVertical() ? i3 : i2;
        List<t> list = this.e;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            t tVar = list.get(i4);
            int i5 = i4 * 2;
            if (isVertical()) {
                int[] iArr = this.C;
                om.b bVar = this.g;
                if (bVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i5] = bVar.align(tVar.getWidth(), i2, this.i);
                this.C[i5 + 1] = i;
                width = tVar.getHeight();
            } else {
                int[] iArr2 = this.C;
                iArr2[i5] = i;
                int i6 = i5 + 1;
                om.c cVar = this.h;
                if (cVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr2[i6] = cVar.align(tVar.getHeight(), i3);
                width = tVar.getWidth();
            }
            i += width;
        }
        this.A = -this.k;
        this.B = this.z + this.l;
    }
}
