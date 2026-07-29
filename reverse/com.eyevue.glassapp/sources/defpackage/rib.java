package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class rib extends e.d implements jj8 {
    public float X;
    public float Y;
    public boolean Z;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t b;
        public final /* synthetic */ n c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, n nVar) {
            super(1);
            this.b = tVar;
            this.c = nVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            if (rib.this.getRtlAware()) {
                t.a.placeRelative$default(aVar, this.b, this.c.mo642roundToPx0680j_4(rib.this.m4154getXD9Ej5fM()), this.c.mo642roundToPx0680j_4(rib.this.m4155getYD9Ej5fM()), 0.0f, 4, null);
            } else {
                t.a.place$default(aVar, this.b, this.c.mo642roundToPx0680j_4(rib.this.m4154getXD9Ej5fM()), this.c.mo642roundToPx0680j_4(rib.this.m4155getYD9Ej5fM()), 0.0f, 4, null);
            }
        }
    }

    public /* synthetic */ rib(float f, float f2, boolean z, oo3 oo3Var) {
        this(f, f2, z);
    }

    public final boolean getRtlAware() {
        return this.Z;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m4154getXD9Ej5fM() {
        return this.X;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m4155getYD9Ej5fM() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0, nVar), 4, null);
    }

    public final void setRtlAware(boolean z) {
        this.Z = z;
    }

    /* JADX INFO: renamed from: setX-0680j_4, reason: not valid java name */
    public final void m4156setX0680j_4(float f) {
        this.X = f;
    }

    /* JADX INFO: renamed from: setY-0680j_4, reason: not valid java name */
    public final void m4157setY0680j_4(float f) {
        this.Y = f;
    }

    private rib(float f, float f2, boolean z) {
        this.X = f;
        this.Y = f2;
        this.Z = z;
    }
}
