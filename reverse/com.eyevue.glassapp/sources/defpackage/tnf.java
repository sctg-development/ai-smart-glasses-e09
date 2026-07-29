package defpackage;

import androidx.compose.foundation.text.handwriting.c;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class tnf extends snf implements jj8 {
    public static final int k1 = 0;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, int i, int i2) {
            super(1);
            this.a = tVar;
            this.b = i;
            this.c = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.place$default(aVar, this.a, -this.b, -this.c, 0.0f, 4, null);
        }
    }

    public tnf(@dza dm6<Boolean> dm6Var) {
        super(dm6Var);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        int iMo642roundToPx0680j_4 = nVar.mo642roundToPx0680j_4(c.getHandwritingBoundsVerticalOffset());
        int iMo642roundToPx0680j_5 = nVar.mo642roundToPx0680j_4(c.getHandwritingBoundsHorizontalOffset());
        int i = iMo642roundToPx0680j_5 * 2;
        int i2 = iMo642roundToPx0680j_4 * 2;
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.m3485offsetNN6EwU(j, i, i2));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth() - i, tVarMo1911measureBRTryo0.getHeight() - i2, null, new a(tVarMo1911measureBRTryo0, iMo642roundToPx0680j_5, iMo642roundToPx0680j_4), 4, null);
    }

    @Override // defpackage.wkc
    public boolean sharePointerInputWithSiblings() {
        return true;
    }
}
