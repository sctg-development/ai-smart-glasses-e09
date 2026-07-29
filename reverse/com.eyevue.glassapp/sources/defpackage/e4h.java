package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class e4h extends e.d implements jj8 {
    public float X;
    public float Y;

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

    public /* synthetic */ e4h(float f, float f2, oo3 oo3Var) {
        this(f, f2);
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1531getMinHeightD9Ej5fM() {
        return this.Y;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m1532getMinWidthD9Ej5fM() {
        return this.X;
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return y6d.coerceAtLeast(l08Var.maxIntrinsicHeight(i), !yf4.m5431equalsimpl0(this.Y, yf4.b.m5446getUnspecifiedD9Ej5fM()) ? n08Var.mo642roundToPx0680j_4(this.Y) : 0);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return y6d.coerceAtLeast(l08Var.maxIntrinsicWidth(i), !yf4.m5431equalsimpl0(this.X, yf4.b.m5446getUnspecifiedD9Ej5fM()) ? n08Var.mo642roundToPx0680j_4(this.X) : 0);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        float f = this.X;
        yf4.a aVar = yf4.b;
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.Constraints((yf4.m5431equalsimpl0(f, aVar.m5446getUnspecifiedD9Ej5fM()) || ku2.m2964getMinWidthimpl(j) != 0) ? ku2.m2964getMinWidthimpl(j) : y6d.coerceAtLeast(y6d.coerceAtMost(nVar.mo642roundToPx0680j_4(this.X), ku2.m2962getMaxWidthimpl(j)), 0), ku2.m2962getMaxWidthimpl(j), (yf4.m5431equalsimpl0(this.Y, aVar.m5446getUnspecifiedD9Ej5fM()) || ku2.m2963getMinHeightimpl(j) != 0) ? ku2.m2963getMinHeightimpl(j) : y6d.coerceAtLeast(y6d.coerceAtMost(nVar.mo642roundToPx0680j_4(this.Y), ku2.m2961getMaxHeightimpl(j)), 0), ku2.m2961getMaxHeightimpl(j)));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return y6d.coerceAtLeast(l08Var.minIntrinsicHeight(i), !yf4.m5431equalsimpl0(this.Y, yf4.b.m5446getUnspecifiedD9Ej5fM()) ? n08Var.mo642roundToPx0680j_4(this.Y) : 0);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return y6d.coerceAtLeast(l08Var.minIntrinsicWidth(i), !yf4.m5431equalsimpl0(this.X, yf4.b.m5446getUnspecifiedD9Ej5fM()) ? n08Var.mo642roundToPx0680j_4(this.X) : 0);
    }

    /* JADX INFO: renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m1533setMinHeight0680j_4(float f) {
        this.Y = f;
    }

    /* JADX INFO: renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m1534setMinWidth0680j_4(float f) {
        this.X = f;
    }

    public /* synthetic */ e4h(float f, float f2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f, (i & 2) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, null);
    }

    private e4h(float f, float f2) {
        this.X = f;
        this.Y = f2;
    }
}
