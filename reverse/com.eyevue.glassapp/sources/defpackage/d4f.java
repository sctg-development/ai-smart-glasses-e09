package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class d4f extends e.d implements jj8 {
    public float X;
    public float Y;
    public float Z;
    public float g1;
    public boolean h1;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar) {
            super(1);
            this.a = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.placeRelative$default(aVar, this.a, 0, 0, 0.0f, 4, null);
        }
    }

    public /* synthetic */ d4f(float f, float f2, float f3, float f4, boolean z, oo3 oo3Var) {
        this(f, f2, f3, f4, z);
    }

    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    private final long m1223getTargetConstraintsOenEA2s(cz3 cz3Var) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        float f = this.Z;
        yf4.a aVar = yf4.b;
        int i = 0;
        int iCoerceAtLeast3 = !yf4.m5431equalsimpl0(f, aVar.m5446getUnspecifiedD9Ej5fM()) ? y6d.coerceAtLeast(cz3Var.mo642roundToPx0680j_4(this.Z), 0) : Integer.MAX_VALUE;
        int iCoerceAtLeast4 = !yf4.m5431equalsimpl0(this.g1, aVar.m5446getUnspecifiedD9Ej5fM()) ? y6d.coerceAtLeast(cz3Var.mo642roundToPx0680j_4(this.g1), 0) : Integer.MAX_VALUE;
        if (yf4.m5431equalsimpl0(this.X, aVar.m5446getUnspecifiedD9Ej5fM()) || (iCoerceAtLeast = y6d.coerceAtLeast(y6d.coerceAtMost(cz3Var.mo642roundToPx0680j_4(this.X), iCoerceAtLeast3), 0)) == Integer.MAX_VALUE) {
            iCoerceAtLeast = 0;
        }
        if (!yf4.m5431equalsimpl0(this.Y, aVar.m5446getUnspecifiedD9Ej5fM()) && (iCoerceAtLeast2 = y6d.coerceAtLeast(y6d.coerceAtMost(cz3Var.mo642roundToPx0680j_4(this.Y), iCoerceAtLeast4), 0)) != Integer.MAX_VALUE) {
            i = iCoerceAtLeast2;
        }
        return nu2.Constraints(iCoerceAtLeast, iCoerceAtLeast3, i, iCoerceAtLeast4);
    }

    public final boolean getEnforceIncoming() {
        return this.h1;
    }

    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    public final float m1224getMaxHeightD9Ej5fM() {
        return this.g1;
    }

    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m1225getMaxWidthD9Ej5fM() {
        return this.Z;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1226getMinHeightD9Ej5fM() {
        return this.Y;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m1227getMinWidthD9Ej5fM() {
        return this.X;
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        long jM1223getTargetConstraintsOenEA2s = m1223getTargetConstraintsOenEA2s(n08Var);
        return ku2.m2959getHasFixedHeightimpl(jM1223getTargetConstraintsOenEA2s) ? ku2.m2961getMaxHeightimpl(jM1223getTargetConstraintsOenEA2s) : nu2.m3482constrainHeightK40F9xA(jM1223getTargetConstraintsOenEA2s, l08Var.maxIntrinsicHeight(i));
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        long jM1223getTargetConstraintsOenEA2s = m1223getTargetConstraintsOenEA2s(n08Var);
        return ku2.m2960getHasFixedWidthimpl(jM1223getTargetConstraintsOenEA2s) ? ku2.m2962getMaxWidthimpl(jM1223getTargetConstraintsOenEA2s) : nu2.m3483constrainWidthK40F9xA(jM1223getTargetConstraintsOenEA2s, l08Var.maxIntrinsicWidth(i));
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        long jConstraints;
        long jM1223getTargetConstraintsOenEA2s = m1223getTargetConstraintsOenEA2s(nVar);
        if (this.h1) {
            jConstraints = nu2.m3481constrainN9IONVI(j, jM1223getTargetConstraintsOenEA2s);
        } else {
            float f = this.X;
            yf4.a aVar = yf4.b;
            jConstraints = nu2.Constraints(!yf4.m5431equalsimpl0(f, aVar.m5446getUnspecifiedD9Ej5fM()) ? ku2.m2964getMinWidthimpl(jM1223getTargetConstraintsOenEA2s) : y6d.coerceAtMost(ku2.m2964getMinWidthimpl(j), ku2.m2962getMaxWidthimpl(jM1223getTargetConstraintsOenEA2s)), !yf4.m5431equalsimpl0(this.Z, aVar.m5446getUnspecifiedD9Ej5fM()) ? ku2.m2962getMaxWidthimpl(jM1223getTargetConstraintsOenEA2s) : y6d.coerceAtLeast(ku2.m2962getMaxWidthimpl(j), ku2.m2964getMinWidthimpl(jM1223getTargetConstraintsOenEA2s)), !yf4.m5431equalsimpl0(this.Y, aVar.m5446getUnspecifiedD9Ej5fM()) ? ku2.m2963getMinHeightimpl(jM1223getTargetConstraintsOenEA2s) : y6d.coerceAtMost(ku2.m2963getMinHeightimpl(j), ku2.m2961getMaxHeightimpl(jM1223getTargetConstraintsOenEA2s)), !yf4.m5431equalsimpl0(this.g1, aVar.m5446getUnspecifiedD9Ej5fM()) ? ku2.m2961getMaxHeightimpl(jM1223getTargetConstraintsOenEA2s) : y6d.coerceAtLeast(ku2.m2961getMaxHeightimpl(j), ku2.m2963getMinHeightimpl(jM1223getTargetConstraintsOenEA2s)));
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(jConstraints);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        long jM1223getTargetConstraintsOenEA2s = m1223getTargetConstraintsOenEA2s(n08Var);
        return ku2.m2959getHasFixedHeightimpl(jM1223getTargetConstraintsOenEA2s) ? ku2.m2961getMaxHeightimpl(jM1223getTargetConstraintsOenEA2s) : nu2.m3482constrainHeightK40F9xA(jM1223getTargetConstraintsOenEA2s, l08Var.minIntrinsicHeight(i));
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        long jM1223getTargetConstraintsOenEA2s = m1223getTargetConstraintsOenEA2s(n08Var);
        return ku2.m2960getHasFixedWidthimpl(jM1223getTargetConstraintsOenEA2s) ? ku2.m2962getMaxWidthimpl(jM1223getTargetConstraintsOenEA2s) : nu2.m3483constrainWidthK40F9xA(jM1223getTargetConstraintsOenEA2s, l08Var.minIntrinsicWidth(i));
    }

    public final void setEnforceIncoming(boolean z) {
        this.h1 = z;
    }

    /* JADX INFO: renamed from: setMaxHeight-0680j_4, reason: not valid java name */
    public final void m1228setMaxHeight0680j_4(float f) {
        this.g1 = f;
    }

    /* JADX INFO: renamed from: setMaxWidth-0680j_4, reason: not valid java name */
    public final void m1229setMaxWidth0680j_4(float f) {
        this.Z = f;
    }

    /* JADX INFO: renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m1230setMinHeight0680j_4(float f) {
        this.Y = f;
    }

    /* JADX INFO: renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m1231setMinWidth0680j_4(float f) {
        this.X = f;
    }

    public /* synthetic */ d4f(float f, float f2, float f3, float f4, boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f, (i & 2) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, (i & 4) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f3, (i & 8) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f4, z, null);
    }

    private d4f(float f, float f2, float f3, float f4, boolean z) {
        this.X = f;
        this.Y = f2;
        this.Z = f3;
        this.g1 = f4;
        this.h1 = z;
    }
}
