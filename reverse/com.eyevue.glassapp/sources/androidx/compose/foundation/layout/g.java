package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.gu1;
import defpackage.iy9;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.l08;
import defpackage.m08;
import defpackage.n08;
import defpackage.om;
import defpackage.p9f;
import defpackage.t08;
import defpackage.ti8;
import defpackage.ttd;
import defpackage.u1h;
import defpackage.utd;
import defpackage.vtd;
import defpackage.wtd;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class g implements iy9, utd {
    public static final int c = 0;

    @dza
    public final c.m a;

    @dza
    public final om.b b;

    @p9f({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnMeasurePolicy$placeHelper$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,397:1\n13644#2,3:398\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnMeasurePolicy$placeHelper$1$1\n*L\n153#1:398,3\n*E\n"})
    public static final class a extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public final /* synthetic */ androidx.compose.ui.layout.t[] a;
        public final /* synthetic */ g b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ androidx.compose.ui.layout.n e;
        public final /* synthetic */ int[] f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.compose.ui.layout.t[] tVarArr, g gVar, int i, int i2, androidx.compose.ui.layout.n nVar, int[] iArr) {
            super(1);
            this.a = tVarArr;
            this.b = gVar;
            this.c = i;
            this.d = i2;
            this.e = nVar;
            this.f = iArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
            androidx.compose.ui.layout.t[] tVarArr = this.a;
            g gVar = this.b;
            int i = this.c;
            int i2 = this.d;
            androidx.compose.ui.layout.n nVar = this.e;
            int[] iArr = this.f;
            int length = tVarArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                androidx.compose.ui.layout.t tVar = tVarArr[i3];
                t08.checkNotNull(tVar);
                androidx.compose.ui.layout.t.a.place$default(aVar, tVar, gVar.getCrossAxisPosition(tVar, ttd.getRowColumnParentData(tVar), i, i2, nVar.getLayoutDirection()), iArr[i4], 0.0f, 4, null);
                i3++;
                i4++;
            }
        }
    }

    public g(@dza c.m mVar, @dza om.b bVar) {
        this.a = mVar;
        this.b = bVar;
    }

    private final c.m component1() {
        return this.a;
    }

    private final om.b component2() {
        return this.b;
    }

    public static /* synthetic */ g copy$default(g gVar, c.m mVar, om.b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            mVar = gVar.a;
        }
        if ((i & 2) != 0) {
            bVar = gVar.b;
        }
        return gVar.copy(mVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCrossAxisPosition(androidx.compose.ui.layout.t tVar, wtd wtdVar, int i, int i2, ti8 ti8Var) {
        k crossAxisAlignment = wtdVar != null ? wtdVar.getCrossAxisAlignment() : null;
        return crossAxisAlignment != null ? crossAxisAlignment.align$foundation_layout_release(i - tVar.getWidth(), ti8Var, tVar, i2) : this.b.align(0, i - tVar.getWidth(), ti8Var);
    }

    @dza
    public final g copy(@dza c.m mVar, @dza om.b bVar) {
        return new g(mVar, bVar);
    }

    @Override // defpackage.utd
    /* JADX INFO: renamed from: createConstraints-xF2OJ5Q */
    public long mo349createConstraintsxF2OJ5Q(int i, int i2, int i3, int i4, boolean z) {
        return f.createColumnConstraints(z, i, i2, i3, i4);
    }

    @Override // defpackage.utd
    public int crossAxisSize(@dza androidx.compose.ui.layout.t tVar) {
        return tVar.getWidth();
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return t08.areEqual(this.a, gVar.a) && t08.areEqual(this.b, gVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @Override // defpackage.utd
    public int mainAxisSize(@dza androidx.compose.ui.layout.t tVar) {
        return tVar.getHeight();
    }

    @Override // defpackage.iy9
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return m08.a.VerticalMaxHeight(list, i, n08Var.mo642roundToPx0680j_4(this.a.mo356getSpacingD9Ej5fM()));
    }

    @Override // defpackage.iy9
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return m08.a.VerticalMaxWidth(list, i, n08Var.mo642roundToPx0680j_4(this.a.mo356getSpacingD9Ej5fM()));
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza List<? extends fy9> list, long j) {
        return vtd.measure(this, ku2.m2963getMinHeightimpl(j), ku2.m2964getMinWidthimpl(j), ku2.m2961getMaxHeightimpl(j), ku2.m2962getMaxWidthimpl(j), nVar.mo642roundToPx0680j_4(this.a.mo356getSpacingD9Ej5fM()), nVar, list, new androidx.compose.ui.layout.t[list.size()], 0, list.size(), (gu1.l & 1024) != 0 ? null : null, (gu1.l & 2048) != 0 ? 0 : 0);
    }

    @Override // defpackage.iy9
    public int minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return m08.a.VerticalMinHeight(list, i, n08Var.mo642roundToPx0680j_4(this.a.mo356getSpacingD9Ej5fM()));
    }

    @Override // defpackage.iy9
    public int minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return m08.a.VerticalMinWidth(list, i, n08Var.mo642roundToPx0680j_4(this.a.mo356getSpacingD9Ej5fM()));
    }

    @Override // defpackage.utd
    @dza
    public jy9 placeHelper(@dza androidx.compose.ui.layout.t[] tVarArr, @dza androidx.compose.ui.layout.n nVar, int i, @dza int[] iArr, int i2, int i3, @k1b int[] iArr2, int i4, int i5, int i6) {
        return androidx.compose.ui.layout.n.layout$default(nVar, i3, i2, null, new a(tVarArr, this, i3, i, nVar, iArr), 4, null);
    }

    @Override // defpackage.utd
    public void populateMainAxisPositions(int i, @dza int[] iArr, @dza int[] iArr2, @dza androidx.compose.ui.layout.n nVar) {
        this.a.arrange(nVar, i, iArr, iArr2);
    }

    @dza
    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ')';
    }
}
