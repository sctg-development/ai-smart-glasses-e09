package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class q08 extends e.d implements jj8 {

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
            t.a.m685placeRelative70tqf50$default(aVar, this.a, gu7.b.m2089getZeronOccac(), 0.0f, 2, null);
        }
    }

    /* JADX INFO: renamed from: calculateContentConstraints-l58MMJ0 */
    public abstract long mo2531calculateContentConstraintsl58MMJ0(@dza n nVar, @dza fy9 fy9Var, long j);

    public abstract boolean getEnforceIncoming();

    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.maxIntrinsicHeight(i);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.maxIntrinsicWidth(i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        long jMo2531calculateContentConstraintsl58MMJ0 = mo2531calculateContentConstraintsl58MMJ0(nVar, fy9Var, j);
        if (getEnforceIncoming()) {
            jMo2531calculateContentConstraintsl58MMJ0 = nu2.m3481constrainN9IONVI(j, jMo2531calculateContentConstraintsl58MMJ0);
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(jMo2531calculateContentConstraintsl58MMJ0);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.minIntrinsicHeight(i);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.minIntrinsicWidth(i);
    }
}
