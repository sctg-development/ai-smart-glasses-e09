package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider\n+ 2 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1334:1\n1007#2:1335\n1009#2:1337\n1008#2:1338\n1007#2:1340\n107#3:1336\n114#3:1339\n107#3:1341\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider\n*L\n1130#1:1335\n1131#1:1337\n1131#1:1338\n1131#1:1340\n1130#1:1336\n1131#1:1339\n1131#1:1341\n*E\n"})
public abstract class tp8 implements hn8<wp8> {
    public static final int e = 8;
    public final boolean a;

    @dza
    public final ip8 b;

    @dza
    public final en8 c;

    @dza
    public final dq8 d;

    public tp8(boolean z, @dza ip8 ip8Var, @dza en8 en8Var, @dza dq8 dq8Var) {
        this.a = z;
        this.b = ip8Var;
        this.c = en8Var;
        this.d = dq8Var;
    }

    /* JADX INFO: renamed from: childConstraints-JhjzzOo, reason: not valid java name */
    private final long m4508childConstraintsJhjzzOo(int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = this.d.getSizes()[i];
        } else {
            int i4 = this.d.getPositions()[i];
            int i5 = (i + i2) - 1;
            i3 = (this.d.getPositions()[i5] + this.d.getSizes()[i5]) - i4;
        }
        return this.a ? ku2.b.m2974fixedWidthOenEA2s(i3) : ku2.b.m2973fixedHeightOenEA2s(i3);
    }

    @dza
    /* JADX INFO: renamed from: createItem-pitSLOA */
    public abstract wp8 mo4001createItempitSLOA(int i, int i2, int i3, @dza Object obj, @k1b Object obj2, @dza List<? extends t> list, long j);

    @dza
    /* JADX INFO: renamed from: getAndMeasure-jy6DScQ, reason: not valid java name */
    public final wp8 m4509getAndMeasurejy6DScQ(int i, long j) {
        Object key = this.b.getKey(i);
        Object contentType = this.b.getContentType(i);
        int length = this.d.getSizes().length;
        int i2 = (int) (j >> 32);
        int iCoerceAtMost = y6d.coerceAtMost(i2, length - 1);
        int iCoerceAtMost2 = y6d.coerceAtMost(((int) (j & 4294967295L)) - i2, length - iCoerceAtMost);
        long jM4508childConstraintsJhjzzOo = m4508childConstraintsJhjzzOo(iCoerceAtMost, iCoerceAtMost2);
        return mo4001createItempitSLOA(i, iCoerceAtMost, iCoerceAtMost2, key, contentType, this.c.mo1715measure0kLqBqw(i, jM4508childConstraintsJhjzzOo), jM4508childConstraintsJhjzzOo);
    }

    @dza
    public final b getKeyIndexMap() {
        return this.b.getKeyIndexMap();
    }

    @Override // defpackage.hn8
    @dza
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc */
    public wp8 mo2217getAndMeasurehBUhpc(int i, int i2, int i3, long j) {
        return mo4001createItempitSLOA(i, i2, i3, this.b.getKey(i), this.b.getContentType(i), this.c.mo1715measure0kLqBqw(i, j), j);
    }
}
