package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class cyh extends e.d implements jj8 {

    @dza
    public t64 X;
    public boolean Y;

    @dza
    public wm6<? super xu7, ? super ti8, gu7> Z;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ int b;
        public final /* synthetic */ t c;
        public final /* synthetic */ int d;
        public final /* synthetic */ n e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, t tVar, int i2, n nVar) {
            super(1);
            this.b = i;
            this.c = tVar;
            this.d = i2;
            this.e = nVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.m684place70tqf50$default(aVar, this.c, cyh.this.getAlignmentCallback().invoke(xu7.m5240boximpl(yu7.IntSize(this.b - this.c.getWidth(), this.d - this.c.getHeight())), this.e.getLayoutDirection()).m2088unboximpl(), 0.0f, 2, null);
        }
    }

    public cyh(@dza t64 t64Var, boolean z, @dza wm6<? super xu7, ? super ti8, gu7> wm6Var) {
        this.X = t64Var;
        this.Y = z;
        this.Z = wm6Var;
    }

    @dza
    public final wm6<xu7, ti8, gu7> getAlignmentCallback() {
        return this.Z;
    }

    @dza
    public final t64 getDirection() {
        return this.X;
    }

    public final boolean getUnbounded() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t64 t64Var = this.X;
        t64 t64Var2 = t64.Vertical;
        int iM2964getMinWidthimpl = t64Var != t64Var2 ? 0 : ku2.m2964getMinWidthimpl(j);
        t64 t64Var3 = this.X;
        t64 t64Var4 = t64.Horizontal;
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.Constraints(iM2964getMinWidthimpl, (this.X == t64Var2 || !this.Y) ? ku2.m2962getMaxWidthimpl(j) : Integer.MAX_VALUE, t64Var3 == t64Var4 ? ku2.m2963getMinHeightimpl(j) : 0, (this.X == t64Var4 || !this.Y) ? ku2.m2961getMaxHeightimpl(j) : Integer.MAX_VALUE));
        int iCoerceIn = y6d.coerceIn(tVarMo1911measureBRTryo0.getWidth(), ku2.m2964getMinWidthimpl(j), ku2.m2962getMaxWidthimpl(j));
        int iCoerceIn2 = y6d.coerceIn(tVarMo1911measureBRTryo0.getHeight(), ku2.m2963getMinHeightimpl(j), ku2.m2961getMaxHeightimpl(j));
        return n.layout$default(nVar, iCoerceIn, iCoerceIn2, null, new a(iCoerceIn, tVarMo1911measureBRTryo0, iCoerceIn2, nVar), 4, null);
    }

    public final void setAlignmentCallback(@dza wm6<? super xu7, ? super ti8, gu7> wm6Var) {
        this.Z = wm6Var;
    }

    public final void setDirection(@dza t64 t64Var) {
        this.X = t64Var;
    }

    public final void setUnbounded(boolean z) {
        this.Y = z;
    }
}
