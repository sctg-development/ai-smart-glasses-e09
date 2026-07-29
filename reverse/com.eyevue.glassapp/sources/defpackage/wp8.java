package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.a;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1334:1\n1321#1:1356\n1323#1:1357\n1321#1:1358\n1323#1:1360\n1323#1:1361\n317#2,8:1335\n317#2,8:1343\n69#2,4:1352\n74#2:1359\n1#3:1351\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n*L\n1263#1:1356\n1283#1:1357\n1284#1:1358\n1311#1:1360\n1315#1:1361\n1200#1:1335,8\n1206#1:1343,8\n1262#1:1352,4\n1262#1:1359\n*E\n"})
public final class wp8 implements hp8, gn8 {
    public static final int y = 8;
    public final int d;

    @dza
    public final Object e;

    @dza
    public final List<t> f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    @k1b
    public final Object l;

    @dza
    public final LazyLayoutItemAnimator<wp8> m;
    public final long n;
    public boolean o;
    public final int p;
    public final int q;
    public final int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public final long w;
    public long x;

    public /* synthetic */ wp8(int i, Object obj, List list, boolean z, int i2, int i3, int i4, int i5, int i6, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j, oo3 oo3Var) {
        this(i, obj, list, z, i2, i3, i4, i5, i6, obj2, lazyLayoutItemAnimator, j);
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m5123copy4Tuh3kE(long j, gm6<? super Integer, Integer> gm6Var) {
        int iM2079getXimpl = isVertical() ? gu7.m2079getXimpl(j) : gm6Var.invoke(Integer.valueOf(gu7.m2079getXimpl(j))).intValue();
        boolean zIsVertical = isVertical();
        int iM2080getYimpl = gu7.m2080getYimpl(j);
        if (zIsVertical) {
            iM2080getYimpl = gm6Var.invoke(Integer.valueOf(iM2080getYimpl)).intValue();
        }
        return hu7.IntOffset(iM2079getXimpl, iM2080getYimpl);
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m5124getMainAxisgyyYBs(long j) {
        return isVertical() ? gu7.m2080getYimpl(j) : gu7.m2079getXimpl(j);
    }

    public final void applyScrollDelta(int i) {
        if (getNonScrollableItem()) {
            return;
        }
        long jMo2218getOffsetnOccac = mo2218getOffsetnOccac();
        int iM2079getXimpl = isVertical() ? gu7.m2079getXimpl(jMo2218getOffsetnOccac) : gu7.m2079getXimpl(jMo2218getOffsetnOccac) + i;
        boolean zIsVertical = isVertical();
        int iM2080getYimpl = gu7.m2080getYimpl(jMo2218getOffsetnOccac);
        if (zIsVertical) {
            iM2080getYimpl += i;
        }
        this.x = hu7.IntOffset(iM2079getXimpl, iM2080getYimpl);
        int placeablesCount = getPlaceablesCount();
        for (int i2 = 0; i2 < placeablesCount; i2++) {
            a animation = this.m.getAnimation(getKey(), i2);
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

    @Override // defpackage.gn8
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo1986getConstraintsmsEJaDk() {
        return this.n;
    }

    @Override // defpackage.hp8
    @k1b
    public Object getContentType() {
        return this.l;
    }

    public final int getCrossAxisSize() {
        return this.r;
    }

    @Override // defpackage.hp8, defpackage.gn8
    public int getIndex() {
        return this.d;
    }

    @Override // defpackage.hp8, defpackage.gn8
    @dza
    public Object getKey() {
        return this.e;
    }

    @Override // defpackage.hp8, defpackage.gn8
    public int getLane() {
        return this.h;
    }

    public final int getMainAxisOffset() {
        return !isVertical() ? gu7.m2079getXimpl(mo2218getOffsetnOccac()) : gu7.m2080getYimpl(mo2218getOffsetnOccac());
    }

    public final int getMainAxisSize() {
        return this.p;
    }

    @Override // defpackage.gn8
    public int getMainAxisSizeWithSpacings() {
        return this.q;
    }

    @Override // defpackage.gn8
    public boolean getNonScrollableItem() {
        return this.v;
    }

    @Override // defpackage.gn8
    /* JADX INFO: renamed from: getOffset-Bjo55l4 */
    public long mo1987getOffsetBjo55l4(int i) {
        return mo2218getOffsetnOccac();
    }

    @Override // defpackage.hp8
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo2218getOffsetnOccac() {
        return this.x;
    }

    @Override // defpackage.gn8
    @k1b
    public Object getParentData(int i) {
        return this.f.get(i).getParentData();
    }

    @Override // defpackage.gn8
    public int getPlaceablesCount() {
        return this.f.size();
    }

    @Override // defpackage.hp8
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo2219getSizeYbymL2g() {
        return this.w;
    }

    @Override // defpackage.gn8
    public int getSpan() {
        return this.i;
    }

    @Override // defpackage.gn8
    public boolean isVertical() {
        return this.g;
    }

    public final boolean isVisible() {
        return this.o;
    }

    public final void place(@dza t.a aVar, @dza qp8 qp8Var) {
        gx6 layer;
        if (this.s == -1) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List<t> list = this.f;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            t tVar = list.get(i);
            int height = this.t - (isVertical() ? tVar.getHeight() : tVar.getWidth());
            int i2 = this.u;
            long jMo2218getOffsetnOccac = mo2218getOffsetnOccac();
            a animation = this.m.getAnimation(getKey(), i);
            if (animation != null) {
                long jM2083plusqkQi6aY = gu7.m2083plusqkQi6aY(jMo2218getOffsetnOccac, animation.m440getPlacementDeltanOccac());
                if ((m5124getMainAxisgyyYBs(jMo2218getOffsetnOccac) <= height && m5124getMainAxisgyyYBs(jM2083plusqkQi6aY) <= height) || (m5124getMainAxisgyyYBs(jMo2218getOffsetnOccac) >= i2 && m5124getMainAxisgyyYBs(jM2083plusqkQi6aY) >= i2)) {
                    animation.cancelPlacementAnimation();
                }
                layer = animation.getLayer();
                jMo2218getOffsetnOccac = jM2083plusqkQi6aY;
            } else {
                layer = null;
            }
            if (qp8Var.getReverseLayout()) {
                jMo2218getOffsetnOccac = hu7.IntOffset(isVertical() ? gu7.m2079getXimpl(jMo2218getOffsetnOccac) : (this.s - gu7.m2079getXimpl(jMo2218getOffsetnOccac)) - (isVertical() ? tVar.getHeight() : tVar.getWidth()), isVertical() ? (this.s - gu7.m2080getYimpl(jMo2218getOffsetnOccac)) - (isVertical() ? tVar.getHeight() : tVar.getWidth()) : gu7.m2080getYimpl(jMo2218getOffsetnOccac));
            }
            long jM2083plusqkQi6aY2 = gu7.m2083plusqkQi6aY(jMo2218getOffsetnOccac, qp8Var.m3997getContentOffsetnOccac());
            if (animation != null) {
                animation.m442setFinalOffsetgyyYBs(jM2083plusqkQi6aY2);
            }
            if (layer != null) {
                t.a.m687placeRelativeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY2, layer, 0.0f, 4, (Object) null);
            } else {
                t.a.m686placeRelativeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY2, 0.0f, (gm6) null, 6, (Object) null);
            }
        }
    }

    public final void position(int i, int i2, int i3) {
        this.s = i3;
        this.t = -this.j;
        this.u = i3 + this.k;
        this.x = isVertical() ? hu7.IntOffset(i2, i) : hu7.IntOffset(i, i2);
    }

    @Override // defpackage.gn8
    public void setNonScrollableItem(boolean z) {
        this.v = z;
    }

    public final void setVisible(boolean z) {
        this.o = z;
    }

    @dza
    public String toString() {
        return super.toString();
    }

    public final void updateMainAxisLayoutSize(int i) {
        this.s = i;
        this.u = i + this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private wp8(int i, Object obj, List<? extends t> list, boolean z, int i2, int i3, int i4, int i5, int i6, Object obj2, LazyLayoutItemAnimator<wp8> lazyLayoutItemAnimator, long j) {
        Integer numValueOf;
        this.d = i;
        this.e = obj;
        this.f = list;
        this.g = z;
        this.h = i3;
        this.i = i4;
        this.j = i5;
        this.k = i6;
        this.l = obj2;
        this.m = lazyLayoutItemAnimator;
        this.n = j;
        int i7 = 1;
        this.o = true;
        Integer num = null;
        if (!list.isEmpty()) {
            t tVar = (t) list.get(0);
            numValueOf = Integer.valueOf(isVertical() ? tVar.getHeight() : tVar.getWidth());
            int lastIndex = t82.getLastIndex(list);
            if (1 <= lastIndex) {
                int i8 = 1;
                while (true) {
                    t tVar2 = (t) list.get(i8);
                    Integer numValueOf2 = Integer.valueOf(isVertical() ? tVar2.getHeight() : tVar2.getWidth());
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i8 == lastIndex) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        this.p = iIntValue;
        this.q = y6d.coerceAtLeast(iIntValue + i2, 0);
        List<t> list2 = this.f;
        if (!list2.isEmpty()) {
            t tVar3 = list2.get(0);
            Integer numValueOf3 = Integer.valueOf(isVertical() ? tVar3.getWidth() : tVar3.getHeight());
            int lastIndex2 = t82.getLastIndex(list2);
            if (1 <= lastIndex2) {
                while (true) {
                    t tVar4 = list2.get(i7);
                    Integer numValueOf4 = Integer.valueOf(isVertical() ? tVar4.getWidth() : tVar4.getHeight());
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i7 == lastIndex2) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            num = numValueOf3;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        this.r = iIntValue2;
        this.s = -1;
        this.w = isVertical() ? yu7.IntSize(iIntValue2, this.p) : yu7.IntSize(this.p, iIntValue2);
        this.x = gu7.b.m2089getZeronOccac();
    }

    private final int getMainAxisSize(t tVar) {
        return isVertical() ? tVar.getHeight() : tVar.getWidth();
    }

    @Override // defpackage.gn8
    public void position(int i, int i2, int i3, int i4) {
        if (isVertical()) {
            i3 = i4;
        }
        position(i, i2, i3);
    }
}
