package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.an6;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kh4;
import defpackage.kib;
import defpackage.ms7;
import defpackage.okc;
import defpackage.oo3;
import defpackage.r13;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.voa;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class DraggableElement extends gha<f> {
    public static final int M = 0;

    @dza
    public final an6<r13, kib, uy2<? super u1h>, Object> C;

    @dza
    public final an6<r13, Float, uy2<? super u1h>, Object> F;
    public final boolean H;

    @dza
    public final kh4 c;

    @dza
    public final xqb d;
    public final boolean e;

    @k1b
    public final voa f;
    public final boolean m;

    @dza
    public static final b L = new b(null);

    @dza
    public static final gm6<okc, Boolean> N = a.a;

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
            return DraggableElement.N;
        }

        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DraggableElement(@dza kh4 kh4Var, @dza xqb xqbVar, boolean z, @k1b voa voaVar, boolean z2, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza an6<? super r13, ? super Float, ? super uy2<? super u1h>, ? extends Object> an6Var2, boolean z3) {
        this.c = kh4Var;
        this.d = xqbVar;
        this.e = z;
        this.f = voaVar;
        this.m = z2;
        this.C = an6Var;
        this.F = an6Var2;
        this.H = z3;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return t08.areEqual(this.c, draggableElement.c) && this.d == draggableElement.d && this.e == draggableElement.e && t08.areEqual(this.f, draggableElement.f) && this.m == draggableElement.m && t08.areEqual(this.C, draggableElement.C) && t08.areEqual(this.F, draggableElement.F) && this.H == draggableElement.H;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + Boolean.hashCode(this.e)) * 31;
        voa voaVar = this.f;
        return ((((((((iHashCode + (voaVar != null ? voaVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.m)) * 31) + this.C.hashCode()) * 31) + this.F.hashCode()) * 31) + Boolean.hashCode(this.H);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("draggable");
        ms7Var.getProperties().set("orientation", this.d);
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.e));
        ms7Var.getProperties().set("reverseDirection", Boolean.valueOf(this.H));
        ms7Var.getProperties().set("interactionSource", this.f);
        ms7Var.getProperties().set("startDragImmediately", Boolean.valueOf(this.m));
        ms7Var.getProperties().set("onDragStarted", this.C);
        ms7Var.getProperties().set("onDragStopped", this.F);
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
    }

    @Override // defpackage.gha
    @dza
    public f create() {
        return new f(this.c, N, this.d, this.e, this.f, this.m, this.C, this.F, this.H);
    }

    @Override // defpackage.gha
    public void update(@dza f fVar) {
        fVar.update(this.c, N, this.d, this.e, this.f, this.m, this.C, this.F, this.H);
    }
}
