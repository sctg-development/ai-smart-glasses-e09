package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,339:1\n69#2,6:340\n69#2,6:346\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy\n*L\n171#1:340,6\n191#1:346,6\n*E\n"})
public final class xa1 implements iy9 {

    @dza
    public final om a;
    public final boolean b;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ fy9 b;
        public final /* synthetic */ n c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ xa1 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar, fy9 fy9Var, n nVar, int i, int i2, xa1 xa1Var) {
            super(1);
            this.a = tVar;
            this.b = fy9Var;
            this.c = nVar;
            this.d = i;
            this.e = i2;
            this.f = xa1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            wa1.placeInBox(aVar, this.a, this.b, this.c.getLayoutDirection(), this.d, this.e, this.f.a);
        }
    }

    @p9f({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy$measure$5\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,339:1\n13644#2,3:340\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy$measure$5\n*L\n200#1:340,3\n*E\n"})
    public static final class c extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t[] a;
        public final /* synthetic */ List<fy9> b;
        public final /* synthetic */ n c;
        public final /* synthetic */ gdd.f d;
        public final /* synthetic */ gdd.f e;
        public final /* synthetic */ xa1 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(t[] tVarArr, List<? extends fy9> list, n nVar, gdd.f fVar, gdd.f fVar2, xa1 xa1Var) {
            super(1);
            this.a = tVarArr;
            this.b = list;
            this.c = nVar;
            this.d = fVar;
            this.e = fVar2;
            this.f = xa1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t[] tVarArr = this.a;
            List<fy9> list = this.b;
            n nVar = this.c;
            gdd.f fVar = this.d;
            gdd.f fVar2 = this.e;
            xa1 xa1Var = this.f;
            int length = tVarArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                t tVar = tVarArr[i];
                t08.checkNotNull(tVar, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                wa1.placeInBox(aVar, tVar, list.get(i2), nVar.getLayoutDirection(), fVar.a, fVar2.a, xa1Var.a);
                i++;
                i2++;
            }
        }
    }

    public xa1(@dza om omVar, boolean z) {
        this.a = omVar;
        this.b = z;
    }

    private final om component1() {
        return this.a;
    }

    private final boolean component2() {
        return this.b;
    }

    public static /* synthetic */ xa1 copy$default(xa1 xa1Var, om omVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            omVar = xa1Var.a;
        }
        if ((i & 2) != 0) {
            z = xa1Var.b;
        }
        return xa1Var.copy(omVar, z);
    }

    @dza
    public final xa1 copy(@dza om omVar, boolean z) {
        return new xa1(omVar, z);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa1)) {
            return false;
        }
        xa1 xa1Var = (xa1) obj;
        return t08.areEqual(this.a, xa1Var.a) && this.b == xa1Var.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Boolean.hashCode(this.b);
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        int iM2964getMinWidthimpl;
        int iM2963getMinHeightimpl;
        t tVarMo1911measureBRTryo0;
        if (list.isEmpty()) {
            return n.layout$default(nVar, ku2.m2964getMinWidthimpl(j), ku2.m2963getMinHeightimpl(j), null, a.a, 4, null);
        }
        long jM2953copyZbe2FdA$default = this.b ? j : ku2.m2953copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        if (list.size() == 1) {
            fy9 fy9Var = list.get(0);
            if (wa1.getMatchesParentSize(fy9Var)) {
                iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
                iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
                tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.b.m2972fixedJhjzzOo(ku2.m2964getMinWidthimpl(j), ku2.m2963getMinHeightimpl(j)));
            } else {
                tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(jM2953copyZbe2FdA$default);
                iM2964getMinWidthimpl = Math.max(ku2.m2964getMinWidthimpl(j), tVarMo1911measureBRTryo0.getWidth());
                iM2963getMinHeightimpl = Math.max(ku2.m2963getMinHeightimpl(j), tVarMo1911measureBRTryo0.getHeight());
            }
            int i = iM2964getMinWidthimpl;
            int i2 = iM2963getMinHeightimpl;
            return n.layout$default(nVar, i, i2, null, new b(tVarMo1911measureBRTryo0, fy9Var, nVar, i, i2, this), 4, null);
        }
        t[] tVarArr = new t[list.size()];
        gdd.f fVar = new gdd.f();
        fVar.a = ku2.m2964getMinWidthimpl(j);
        gdd.f fVar2 = new gdd.f();
        fVar2.a = ku2.m2963getMinHeightimpl(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            fy9 fy9Var2 = list.get(i3);
            if (wa1.getMatchesParentSize(fy9Var2)) {
                z = true;
            } else {
                t tVarMo1911measureBRTryo1 = fy9Var2.mo1911measureBRTryo0(jM2953copyZbe2FdA$default);
                tVarArr[i3] = tVarMo1911measureBRTryo1;
                fVar.a = Math.max(fVar.a, tVarMo1911measureBRTryo1.getWidth());
                fVar2.a = Math.max(fVar2.a, tVarMo1911measureBRTryo1.getHeight());
            }
        }
        if (z) {
            int i4 = fVar.a;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = fVar2.a;
            long jConstraints = nu2.Constraints(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                fy9 fy9Var3 = list.get(i7);
                if (wa1.getMatchesParentSize(fy9Var3)) {
                    tVarArr[i7] = fy9Var3.mo1911measureBRTryo0(jConstraints);
                }
            }
        }
        return n.layout$default(nVar, fVar.a, fVar2.a, null, new c(tVarArr, list, nVar, fVar, fVar2, this), 4, null);
    }

    @dza
    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}
