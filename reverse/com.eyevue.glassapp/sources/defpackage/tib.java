package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class tib extends e.d implements jj8 {

    @dza
    public gm6<? super cz3, gu7> X;
    public boolean Y;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ n b;
        public final /* synthetic */ t c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, t tVar) {
            super(1);
            this.b = nVar;
            this.c = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            long jM2088unboximpl = tib.this.getOffset().invoke(this.b).m2088unboximpl();
            if (tib.this.getRtlAware()) {
                t.a.placeRelativeWithLayer$default(aVar, this.c, gu7.m2079getXimpl(jM2088unboximpl), gu7.m2080getYimpl(jM2088unboximpl), 0.0f, (gm6) null, 12, (Object) null);
            } else {
                t.a.placeWithLayer$default(aVar, this.c, gu7.m2079getXimpl(jM2088unboximpl), gu7.m2080getYimpl(jM2088unboximpl), 0.0f, (gm6) null, 12, (Object) null);
            }
        }
    }

    public tib(@dza gm6<? super cz3, gu7> gm6Var, boolean z) {
        this.X = gm6Var;
        this.Y = z;
    }

    @dza
    public final gm6<cz3, gu7> getOffset() {
        return this.X;
    }

    public final boolean getRtlAware() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(nVar, tVarMo1911measureBRTryo0), 4, null);
    }

    public final void setOffset(@dza gm6<? super cz3, gu7> gm6Var) {
        this.X = gm6Var;
    }

    public final void setRtlAware(boolean z) {
        this.Y = z;
    }
}
