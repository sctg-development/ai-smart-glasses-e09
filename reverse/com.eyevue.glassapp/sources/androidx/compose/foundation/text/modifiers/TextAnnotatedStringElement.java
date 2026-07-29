package androidx.compose.foundation.text.modifiers;

import defpackage.d5g;
import defpackage.ddf;
import defpackage.dza;
import defpackage.efc;
import defpackage.gha;
import defpackage.gm6;
import defpackage.iz;
import defpackage.k1b;
import defpackage.lc6;
import defpackage.ms7;
import defpackage.ocd;
import defpackage.ode;
import defpackage.oo3;
import defpackage.s6g;
import defpackage.t08;
import defpackage.u1h;
import defpackage.w5g;
import defpackage.z92;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class TextAnnotatedStringElement extends gha<b> {
    public static final int Y = 0;
    public final boolean C;
    public final int F;
    public final int H;

    @k1b
    public final List<iz.c<efc>> L;

    @k1b
    public final gm6<List<ocd>, u1h> M;

    @k1b
    public final ode N;

    @k1b
    public final z92 Q;

    @k1b
    public final gm6<b.a, u1h> X;

    @dza
    public final iz c;

    @dza
    public final s6g d;

    @dza
    public final lc6.b e;

    @k1b
    public final gm6<d5g, u1h> f;
    public final int m;

    public /* synthetic */ TextAnnotatedStringElement(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, gm6 gm6Var3, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, gm6Var, i, z, i2, i3, list, gm6Var2, odeVar, z92Var, gm6Var3);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return t08.areEqual(this.Q, textAnnotatedStringElement.Q) && t08.areEqual(this.c, textAnnotatedStringElement.c) && t08.areEqual(this.d, textAnnotatedStringElement.d) && t08.areEqual(this.L, textAnnotatedStringElement.L) && t08.areEqual(this.e, textAnnotatedStringElement.e) && this.f == textAnnotatedStringElement.f && this.X == textAnnotatedStringElement.X && w5g.m5003equalsimpl0(this.m, textAnnotatedStringElement.m) && this.C == textAnnotatedStringElement.C && this.F == textAnnotatedStringElement.F && this.H == textAnnotatedStringElement.H && this.M == textAnnotatedStringElement.M && t08.areEqual(this.N, textAnnotatedStringElement.N);
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        gm6<d5g, u1h> gm6Var = this.f;
        int iHashCode2 = (((((((((iHashCode + (gm6Var != null ? gm6Var.hashCode() : 0)) * 31) + w5g.m5004hashCodeimpl(this.m)) * 31) + Boolean.hashCode(this.C)) * 31) + this.F) * 31) + this.H) * 31;
        List<iz.c<efc>> list = this.L;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        gm6<List<ocd>, u1h> gm6Var2 = this.M;
        int iHashCode4 = (iHashCode3 + (gm6Var2 != null ? gm6Var2.hashCode() : 0)) * 31;
        ode odeVar = this.N;
        int iHashCode5 = (iHashCode4 + (odeVar != null ? odeVar.hashCode() : 0)) * 31;
        z92 z92Var = this.Q;
        int iHashCode6 = (iHashCode5 + (z92Var != null ? z92Var.hashCode() : 0)) * 31;
        gm6<b.a, u1h> gm6Var3 = this.X;
        return iHashCode6 + (gm6Var3 != null ? gm6Var3.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    public /* synthetic */ TextAnnotatedStringElement(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, gm6 gm6Var3, int i4, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, (i4 & 8) != 0 ? null : gm6Var, (i4 & 16) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 32) != 0 ? true : z, (i4 & 64) != 0 ? Integer.MAX_VALUE : i2, (i4 & 128) != 0 ? 1 : i3, (i4 & 256) != 0 ? null : list, (i4 & 512) != 0 ? null : gm6Var2, (i4 & 1024) != 0 ? null : odeVar, (i4 & 2048) != 0 ? null : z92Var, (i4 & 4096) != 0 ? null : gm6Var3, null);
    }

    @Override // defpackage.gha
    @dza
    public b create() {
        return new b(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, this.Q, this.X, null);
    }

    @Override // defpackage.gha
    public void update(@dza b bVar) {
        bVar.doInvalidations(bVar.updateDraw(this.Q, this.d), bVar.updateText$foundation_release(this.c), bVar.m463updateLayoutRelatedArgsMPT68mk(this.d, this.L, this.H, this.F, this.C, this.e, this.m), bVar.updateCallbacks(this.f, this.M, this.N, this.X));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextAnnotatedStringElement(iz izVar, s6g s6gVar, lc6.b bVar, gm6<? super d5g, u1h> gm6Var, int i, boolean z, int i2, int i3, List<iz.c<efc>> list, gm6<? super List<ocd>, u1h> gm6Var2, ode odeVar, z92 z92Var, gm6<? super b.a, u1h> gm6Var3) {
        this.c = izVar;
        this.d = s6gVar;
        this.e = bVar;
        this.f = gm6Var;
        this.m = i;
        this.C = z;
        this.F = i2;
        this.H = i3;
        this.L = list;
        this.M = gm6Var2;
        this.N = odeVar;
        this.Q = z92Var;
        this.X = gm6Var3;
    }
}
