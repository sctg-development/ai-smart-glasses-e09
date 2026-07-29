package androidx.compose.ui;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jj8;
import defpackage.jy9;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class f extends e.d implements jj8 {
    public static final int Y = 8;
    public float X;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, f fVar) {
            super(1);
            this.a = tVar;
            this.b = fVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            aVar.place(this.a, 0, 0, this.b.getZIndex());
        }
    }

    public f(float f) {
        this.X = f;
    }

    public final float getZIndex() {
        return this.X;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0, this), 4, null);
    }

    public final void setZIndex(float f) {
        this.X = f;
    }

    @dza
    public String toString() {
        return "ZIndexModifier(zIndex=" + this.X + ')';
    }
}
