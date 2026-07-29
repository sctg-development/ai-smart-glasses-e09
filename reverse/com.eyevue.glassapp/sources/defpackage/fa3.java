package defpackage;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@qz3(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
public final class fa3 {
    public static final int s = 8;

    @dza
    public final inc a;

    @dza
    public final cr7 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    @k1b
    public v3g j;

    @k1b
    public d5g k;

    @k1b
    public pib l;

    @k1b
    public ocd n;

    @k1b
    public ocd o;

    @dza
    public final Object c = new Object();

    @dza
    public gm6<? super nq9, u1h> m = b.a;

    @dza
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();

    @dza
    public final float[] q = nq9.m3439constructorimpl$default(null, 1, null);

    @dza
    public final Matrix r = new Matrix();

    public static final class a extends ah8 implements gm6<nq9, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(nq9 nq9Var) {
            m1785invoke58bKbWc(nq9Var.m3460unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
        public final void m1785invoke58bKbWc(@dza float[] fArr) {
        }
    }

    public static final class b extends ah8 implements gm6<nq9, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(nq9 nq9Var) {
            m1786invoke58bKbWc(nq9Var.m3460unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
        public final void m1786invoke58bKbWc(@dza float[] fArr) {
        }
    }

    public fa3(@dza inc incVar, @dza cr7 cr7Var) {
        this.a = incVar;
        this.b = cr7Var;
    }

    private final void updateCursorAnchorInfo() {
        if (this.b.isActive()) {
            this.m.invoke(nq9.m3437boximpl(this.q));
            this.a.mo715localToScreen58bKbWc(this.q);
            pt.m3873setFromEL8BTi8(this.r, this.q);
            cr7 cr7Var = this.b;
            CursorAnchorInfo.Builder builder = this.p;
            v3g v3gVar = this.j;
            t08.checkNotNull(v3gVar);
            pib pibVar = this.l;
            t08.checkNotNull(pibVar);
            d5g d5gVar = this.k;
            t08.checkNotNull(d5gVar);
            Matrix matrix = this.r;
            ocd ocdVar = this.n;
            t08.checkNotNull(ocdVar);
            ocd ocdVar2 = this.o;
            t08.checkNotNull(ocdVar2);
            cr7Var.updateCursorAnchorInfo(da3.build(builder, v3gVar, pibVar, d5gVar, matrix, ocdVar, ocdVar2, this.f, this.g, this.h, this.i));
            this.e = false;
        }
    }

    public final void invalidate() {
        synchronized (this.c) {
            this.j = null;
            this.l = null;
            this.k = null;
            this.m = a.a;
            this.n = null;
            this.o = null;
            u1h u1hVar = u1h.a;
        }
    }

    public final void requestUpdate(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        synchronized (this.c) {
            try {
                this.f = z3;
                this.g = z4;
                this.h = z5;
                this.i = z6;
                if (z) {
                    this.e = true;
                    if (this.j != null) {
                        updateCursorAnchorInfo();
                    }
                }
                this.d = z2;
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza gm6<? super nq9, u1h> gm6Var, @dza ocd ocdVar, @dza ocd ocdVar2) {
        synchronized (this.c) {
            try {
                this.j = v3gVar;
                this.l = pibVar;
                this.k = d5gVar;
                this.m = gm6Var;
                this.n = ocdVar;
                this.o = ocdVar2;
                if (this.e || this.d) {
                    updateCursorAnchorInfo();
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
