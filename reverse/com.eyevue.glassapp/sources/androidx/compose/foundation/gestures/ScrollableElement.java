package androidx.compose.foundation.gestures;

import defpackage.bc1;
import defpackage.cs5;
import defpackage.dtb;
import defpackage.dza;
import defpackage.gha;
import defpackage.h9e;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.voa;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends gha<h> {

    @k1b
    public final cs5 C;

    @k1b
    public final voa F;

    @k1b
    public final bc1 H;

    @dza
    public final h9e c;

    @dza
    public final xqb d;

    @k1b
    public final dtb e;
    public final boolean f;
    public final boolean m;

    public ScrollableElement(@dza h9e h9eVar, @dza xqb xqbVar, @k1b dtb dtbVar, boolean z, boolean z2, @k1b cs5 cs5Var, @k1b voa voaVar, @k1b bc1 bc1Var) {
        this.c = h9eVar;
        this.d = xqbVar;
        this.e = dtbVar;
        this.f = z;
        this.m = z2;
        this.C = cs5Var;
        this.F = voaVar;
        this.H = bc1Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return t08.areEqual(this.c, scrollableElement.c) && this.d == scrollableElement.d && t08.areEqual(this.e, scrollableElement.e) && this.f == scrollableElement.f && this.m == scrollableElement.m && t08.areEqual(this.C, scrollableElement.C) && t08.areEqual(this.F, scrollableElement.F) && t08.areEqual(this.H, scrollableElement.H);
    }

    @k1b
    public final bc1 getBringIntoViewSpec() {
        return this.H;
    }

    public final boolean getEnabled() {
        return this.f;
    }

    @k1b
    public final cs5 getFlingBehavior() {
        return this.C;
    }

    @k1b
    public final voa getInteractionSource() {
        return this.F;
    }

    @dza
    public final xqb getOrientation() {
        return this.d;
    }

    @k1b
    public final dtb getOverscrollEffect() {
        return this.e;
    }

    public final boolean getReverseDirection() {
        return this.m;
    }

    @dza
    public final h9e getState() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((this.c.hashCode() * 31) + this.d.hashCode()) * 31;
        dtb dtbVar = this.e;
        int iHashCode2 = (((((iHashCode + (dtbVar != null ? dtbVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.m)) * 31;
        cs5 cs5Var = this.C;
        int iHashCode3 = (iHashCode2 + (cs5Var != null ? cs5Var.hashCode() : 0)) * 31;
        voa voaVar = this.F;
        int iHashCode4 = (iHashCode3 + (voaVar != null ? voaVar.hashCode() : 0)) * 31;
        bc1 bc1Var = this.H;
        return iHashCode4 + (bc1Var != null ? bc1Var.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("scrollable");
        ms7Var.getProperties().set("orientation", this.d);
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
        ms7Var.getProperties().set("overscrollEffect", this.e);
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.f));
        ms7Var.getProperties().set("reverseDirection", Boolean.valueOf(this.m));
        ms7Var.getProperties().set("flingBehavior", this.C);
        ms7Var.getProperties().set("interactionSource", this.F);
        ms7Var.getProperties().set("bringIntoViewSpec", this.H);
    }

    @Override // defpackage.gha
    @dza
    public h create() {
        return new h(this.c, this.e, this.C, this.d, this.f, this.m, this.F, this.H);
    }

    @Override // defpackage.gha
    public void update(@dza h hVar) {
        hVar.update(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H);
    }
}
