package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.eh4;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kch;
import defpackage.kib;
import defpackage.ms7;
import defpackage.okc;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u0d;
import defpackage.u1h;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class Draggable2DElement extends gha<e> {
    public static final int L = 0;

    @dza
    public final gm6<kch, u1h> C;
    public final boolean F;

    @dza
    public final eh4 c;
    public final boolean d;

    @k1b
    public final voa e;
    public final boolean f;

    @dza
    public final gm6<kib, u1h> m;

    @dza
    public static final b H = new b(null);

    @dza
    public static final gm6<okc, Boolean> M = a.a;

    public static final class a extends ah8 implements gm6<okc, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza okc okcVar) {
            return Boolean.TRUE;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final gm6<okc, Boolean> getCanDrag() {
            return Draggable2DElement.M;
        }

        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Draggable2DElement(@dza eh4 eh4Var, boolean z, @k1b voa voaVar, boolean z2, @dza gm6<? super kib, u1h> gm6Var, @dza gm6<? super kch, u1h> gm6Var2, boolean z3) {
        this.c = eh4Var;
        this.d = z;
        this.e = voaVar;
        this.f = z2;
        this.m = gm6Var;
        this.C = gm6Var2;
        this.F = z3;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Draggable2DElement.class != obj.getClass()) {
            return false;
        }
        Draggable2DElement draggable2DElement = (Draggable2DElement) obj;
        return t08.areEqual(this.c, draggable2DElement.c) && this.d == draggable2DElement.d && t08.areEqual(this.e, draggable2DElement.e) && this.f == draggable2DElement.f && this.m == draggable2DElement.m && this.C == draggable2DElement.C && this.F == draggable2DElement.F;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((this.c.hashCode() * 31) + Boolean.hashCode(this.d)) * 31;
        voa voaVar = this.e;
        return ((((((((iHashCode + (voaVar != null ? voaVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f)) * 31) + this.m.hashCode()) * 31) + this.C.hashCode()) * 31) + Boolean.hashCode(this.F);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("draggable2D");
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.d));
        ms7Var.getProperties().set("interactionSource", this.e);
        ms7Var.getProperties().set("startDragImmediately", Boolean.valueOf(this.f));
        ms7Var.getProperties().set("onDragStarted", this.m);
        ms7Var.getProperties().set("onDragStopped", this.C);
        ms7Var.getProperties().set("reverseDirection", Boolean.valueOf(this.F));
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
    }

    @Override // defpackage.gha
    @dza
    public e create() {
        return new e(this.c, M, this.d, this.e, this.f, this.F, null, this.m, null, this.C, 320, null);
    }

    @Override // defpackage.gha
    public void update(@dza e eVar) {
        eVar.update(this.c, M, this.d, this.e, this.f, this.F, (u0d.x & 64) != 0 ? eVar.t1 : null, (u0d.x & 128) != 0 ? eVar.v1 : null, (u0d.x & 256) != 0 ? eVar.u1 : this.m, (u0d.x & 512) != 0 ? eVar.w1 : this.C);
    }
}
