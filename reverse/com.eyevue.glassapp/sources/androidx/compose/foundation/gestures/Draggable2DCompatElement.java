package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.an6;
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
import defpackage.r13;
import defpackage.t08;
import defpackage.u0d;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class Draggable2DCompatElement extends gha<e> {
    public static final int L = 0;

    @dza
    public final an6<r13, kch, uy2<? super u1h>, Object> C;
    public final boolean F;

    @dza
    public final eh4 c;
    public final boolean d;

    @k1b
    public final voa e;
    public final boolean f;

    @dza
    public final an6<r13, kib, uy2<? super u1h>, Object> m;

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
            return Draggable2DCompatElement.M;
        }

        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Draggable2DCompatElement(@dza eh4 eh4Var, boolean z, @k1b voa voaVar, boolean z2, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza an6<? super r13, ? super kch, ? super uy2<? super u1h>, ? extends Object> an6Var2, boolean z3) {
        this.c = eh4Var;
        this.d = z;
        this.e = voaVar;
        this.f = z2;
        this.m = an6Var;
        this.C = an6Var2;
        this.F = z3;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Draggable2DCompatElement.class != obj.getClass()) {
            return false;
        }
        Draggable2DCompatElement draggable2DCompatElement = (Draggable2DCompatElement) obj;
        return t08.areEqual(this.c, draggable2DCompatElement.c) && this.d == draggable2DCompatElement.d && t08.areEqual(this.e, draggable2DCompatElement.e) && this.f == draggable2DCompatElement.f && this.m == draggable2DCompatElement.m && this.C == draggable2DCompatElement.C && this.F == draggable2DCompatElement.F;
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
        return new e(this.c, M, this.d, this.e, this.f, this.F, this.m, null, this.C, null, 640, null);
    }

    @Override // defpackage.gha
    public void update(@dza e eVar) {
        eVar.update(this.c, M, this.d, this.e, this.f, this.F, (u0d.x & 64) != 0 ? eVar.t1 : this.m, (u0d.x & 128) != 0 ? eVar.v1 : this.C, (u0d.x & 256) != 0 ? eVar.u1 : null, (u0d.x & 512) != 0 ? eVar.w1 : null);
    }
}
