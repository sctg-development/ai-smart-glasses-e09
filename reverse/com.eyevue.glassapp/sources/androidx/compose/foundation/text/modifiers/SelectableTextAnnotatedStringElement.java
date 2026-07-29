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
public final class SelectableTextAnnotatedStringElement extends gha<a> {
    public static final int X = 0;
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

    @dza
    public final iz c;

    @dza
    public final s6g d;

    @dza
    public final lc6.b e;

    @k1b
    public final gm6<d5g, u1h> f;
    public final int m;

    public /* synthetic */ SelectableTextAnnotatedStringElement(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, gm6Var, i, z, i2, i3, list, gm6Var2, odeVar, z92Var);
    }

    private final iz component1() {
        return this.c;
    }

    private final gm6<List<ocd>, u1h> component10() {
        return this.M;
    }

    private final ode component11() {
        return this.N;
    }

    private final z92 component12() {
        return this.Q;
    }

    private final s6g component2() {
        return this.d;
    }

    private final lc6.b component3() {
        return this.e;
    }

    private final gm6<d5g, u1h> component4() {
        return this.f;
    }

    /* JADX INFO: renamed from: component5-gIe3tQ8, reason: not valid java name */
    private final int m458component5gIe3tQ8() {
        return this.m;
    }

    private final boolean component6() {
        return this.C;
    }

    private final int component7() {
        return this.F;
    }

    private final int component8() {
        return this.H;
    }

    private final List<iz.c<efc>> component9() {
        return this.L;
    }

    @dza
    /* JADX INFO: renamed from: copy-VhcvRP8, reason: not valid java name */
    public final SelectableTextAnnotatedStringElement m460copyVhcvRP8(@dza iz izVar, @dza s6g s6gVar, @dza lc6.b bVar, @k1b gm6<? super d5g, u1h> gm6Var, int i, boolean z, int i2, int i3, @k1b List<iz.c<efc>> list, @k1b gm6<? super List<ocd>, u1h> gm6Var2, @k1b ode odeVar, @k1b z92 z92Var) {
        return new SelectableTextAnnotatedStringElement(izVar, s6gVar, bVar, gm6Var, i, z, i2, i3, list, gm6Var2, odeVar, z92Var, null);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return t08.areEqual(this.Q, selectableTextAnnotatedStringElement.Q) && t08.areEqual(this.c, selectableTextAnnotatedStringElement.c) && t08.areEqual(this.d, selectableTextAnnotatedStringElement.d) && t08.areEqual(this.L, selectableTextAnnotatedStringElement.L) && t08.areEqual(this.e, selectableTextAnnotatedStringElement.e) && this.f == selectableTextAnnotatedStringElement.f && w5g.m5003equalsimpl0(this.m, selectableTextAnnotatedStringElement.m) && this.C == selectableTextAnnotatedStringElement.C && this.F == selectableTextAnnotatedStringElement.F && this.H == selectableTextAnnotatedStringElement.H && this.M == selectableTextAnnotatedStringElement.M && t08.areEqual(this.N, selectableTextAnnotatedStringElement.N);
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
        return iHashCode5 + (z92Var != null ? z92Var.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @dza
    public String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.c) + ", style=" + this.d + ", fontFamilyResolver=" + this.e + ", onTextLayout=" + this.f + ", overflow=" + ((Object) w5g.m5005toStringimpl(this.m)) + ", softWrap=" + this.C + ", maxLines=" + this.F + ", minLines=" + this.H + ", placeholders=" + this.L + ", onPlaceholderLayout=" + this.M + ", selectionController=" + this.N + ", color=" + this.Q + ')';
    }

    public /* synthetic */ SelectableTextAnnotatedStringElement(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, int i4, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, (i4 & 8) != 0 ? null : gm6Var, (i4 & 16) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 32) != 0 ? true : z, (i4 & 64) != 0 ? Integer.MAX_VALUE : i2, (i4 & 128) != 0 ? 1 : i3, (i4 & 256) != 0 ? null : list, (i4 & 512) != 0 ? null : gm6Var2, (i4 & 1024) != 0 ? null : odeVar, (i4 & 2048) != 0 ? null : z92Var, null);
    }

    @Override // defpackage.gha
    @dza
    public a create() {
        return new a(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, this.Q, null, 4096, null);
    }

    @Override // defpackage.gha
    public void update(@dza a aVar) {
        aVar.m461updateL09Iy8E(this.c, this.d, this.L, this.H, this.F, this.C, this.e, this.m, this.f, this.M, this.N, this.Q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SelectableTextAnnotatedStringElement(iz izVar, s6g s6gVar, lc6.b bVar, gm6<? super d5g, u1h> gm6Var, int i, boolean z, int i2, int i3, List<iz.c<efc>> list, gm6<? super List<ocd>, u1h> gm6Var2, ode odeVar, z92 z92Var) {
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
    }
}
