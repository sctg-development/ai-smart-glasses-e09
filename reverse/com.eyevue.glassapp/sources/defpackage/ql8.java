package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyGridMeasuredLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredLine.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,86:1\n13579#2,2:87\n13644#2,3:89\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredLine.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine\n*L\n46#1:87,2\n68#1:89,3\n*E\n"})
public final class ql8 {
    public static final int i = 8;
    public final int a;

    @dza
    public final nl8[] b;

    @dza
    public final zl8 c;

    @dza
    public final List<vy6> d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public ql8(int i2, @dza nl8[] nl8VarArr, @dza zl8 zl8Var, @dza List<vy6> list, boolean z, int i3) {
        this.a = i2;
        this.b = nl8VarArr;
        this.c = zl8Var;
        this.d = list;
        this.e = z;
        this.f = i3;
        int iMax = 0;
        for (nl8 nl8Var : nl8VarArr) {
            iMax = Math.max(iMax, nl8Var.getMainAxisSize());
        }
        this.g = iMax;
        this.h = y6d.coerceAtLeast(iMax + this.f, 0);
    }

    public final int getIndex() {
        return this.a;
    }

    @dza
    public final nl8[] getItems() {
        return this.b;
    }

    public final int getMainAxisSize() {
        return this.g;
    }

    public final int getMainAxisSizeWithSpacings() {
        return this.h;
    }

    public final boolean isEmpty() {
        return this.b.length == 0;
    }

    @dza
    public final nl8[] position(int i2, int i3, int i4) {
        nl8[] nl8VarArr = this.b;
        int length = nl8VarArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            nl8 nl8Var = nl8VarArr[i5];
            int i8 = i6 + 1;
            int iM4979getCurrentLineSpanimpl = vy6.m4979getCurrentLineSpanimpl(this.d.get(i6).m4982unboximpl());
            int i9 = this.c.getPositions()[i7];
            boolean z = this.e;
            nl8Var.position(i2, i9, i3, i4, z ? this.a : i7, z ? i7 : this.a);
            u1h u1hVar = u1h.a;
            i7 += iM4979getCurrentLineSpanimpl;
            i5++;
            i6 = i8;
        }
        return this.b;
    }
}
