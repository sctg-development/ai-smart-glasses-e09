package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyGridMeasuredLineProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredLineProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public abstract class rl8 {
    public static final int g = 8;
    public final boolean a;

    @dza
    public final zl8 b;
    public final int c;
    public final int d;

    @dza
    public final pl8 e;

    @dza
    public final dm8 f;

    public rl8(boolean z, @dza zl8 zl8Var, int i, int i2, @dza pl8 pl8Var, @dza dm8 dm8Var) {
        this.a = z;
        this.b = zl8Var;
        this.c = i;
        this.d = i2;
        this.e = pl8Var;
        this.f = dm8Var;
    }

    /* JADX INFO: renamed from: childConstraints-JhjzzOo$foundation_release, reason: not valid java name */
    public final long m4172childConstraintsJhjzzOo$foundation_release(int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = this.b.getSizes()[i];
        } else {
            int i4 = (i2 + i) - 1;
            i3 = (this.b.getPositions()[i4] + this.b.getSizes()[i4]) - this.b.getPositions()[i];
        }
        int iCoerceAtLeast = y6d.coerceAtLeast(i3, 0);
        return this.a ? ku2.b.m2974fixedWidthOenEA2s(iCoerceAtLeast) : ku2.b.m2973fixedHeightOenEA2s(iCoerceAtLeast);
    }

    @dza
    public abstract ql8 createLine(int i, @dza nl8[] nl8VarArr, @dza List<vy6> list, int i2);

    @dza
    public final ql8 getAndMeasure(int i) {
        dm8.c lineConfiguration = this.f.getLineConfiguration(i);
        int size = lineConfiguration.getSpans().size();
        int i2 = (size == 0 || lineConfiguration.getFirstItemIndex() + size == this.c) ? 0 : this.d;
        nl8[] nl8VarArr = new nl8[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int iM4979getCurrentLineSpanimpl = vy6.m4979getCurrentLineSpanimpl(lineConfiguration.getSpans().get(i4).m4982unboximpl());
            nl8 nl8VarM3868getAndMeasurem8Kt_7k = this.e.m3868getAndMeasurem8Kt_7k(lineConfiguration.getFirstItemIndex() + i4, m4172childConstraintsJhjzzOo$foundation_release(i3, iM4979getCurrentLineSpanimpl), i3, iM4979getCurrentLineSpanimpl, i2);
            i3 += iM4979getCurrentLineSpanimpl;
            u1h u1hVar = u1h.a;
            nl8VarArr[i4] = nl8VarM3868getAndMeasurem8Kt_7k;
        }
        return createLine(i, nl8VarArr, lineConfiguration.getSpans(), i2);
    }

    @dza
    public final b getKeyIndexMap() {
        return this.e.getKeyIndexMap();
    }

    public final int spanOf(int i) {
        dm8 dm8Var = this.f;
        return dm8Var.spanOf(i, dm8Var.getSlotsPerLine());
    }
}
