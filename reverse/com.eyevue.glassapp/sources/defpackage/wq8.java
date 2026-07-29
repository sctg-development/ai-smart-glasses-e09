package defpackage;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class wq8 {
    public static final int r = 8;

    @dza
    public final gm6<nq9, u1h> a;

    @dza
    public final dr7 b;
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
    public ocd m;

    @k1b
    public ocd n;

    @dza
    public final Object c = new Object();

    @dza
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();

    @dza
    public final float[] p = nq9.m3439constructorimpl$default(null, 1, null);

    @dza
    public final Matrix q = new Matrix();

    /* JADX WARN: Multi-variable type inference failed */
    public wq8(@dza gm6<? super nq9, u1h> gm6Var, @dza dr7 dr7Var) {
        this.a = gm6Var;
        this.b = dr7Var;
    }

    private final void updateCursorAnchorInfo() {
        if (this.b.isActive()) {
            nq9.m3448resetimpl(this.p);
            this.a.invoke(nq9.m3437boximpl(this.p));
            float[] fArr = this.p;
            ocd ocdVar = this.n;
            t08.checkNotNull(ocdVar);
            float f = -ocdVar.getLeft();
            ocd ocdVar2 = this.n;
            t08.checkNotNull(ocdVar2);
            nq9.m3458translateimpl(fArr, f, -ocdVar2.getTop(), 0.0f);
            pt.m3873setFromEL8BTi8(this.q, this.p);
            dr7 dr7Var = this.b;
            CursorAnchorInfo.Builder builder = this.o;
            v3g v3gVar = this.j;
            t08.checkNotNull(v3gVar);
            pib pibVar = this.l;
            t08.checkNotNull(pibVar);
            d5g d5gVar = this.k;
            t08.checkNotNull(d5gVar);
            Matrix matrix = this.q;
            ocd ocdVar3 = this.m;
            t08.checkNotNull(ocdVar3);
            ocd ocdVar4 = this.n;
            t08.checkNotNull(ocdVar4);
            dr7Var.updateCursorAnchorInfo(vq8.build(builder, v3gVar, pibVar, d5gVar, matrix, ocdVar3, ocdVar4, this.f, this.g, this.h, this.i));
            this.e = false;
        }
    }

    public final void invalidate() {
        synchronized (this.c) {
            this.j = null;
            this.l = null;
            this.k = null;
            this.m = null;
            this.n = null;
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

    public final void updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza ocd ocdVar, @dza ocd ocdVar2) {
        synchronized (this.c) {
            try {
                this.j = v3gVar;
                this.l = pibVar;
                this.k = d5gVar;
                this.m = ocdVar;
                this.n = ocdVar2;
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
