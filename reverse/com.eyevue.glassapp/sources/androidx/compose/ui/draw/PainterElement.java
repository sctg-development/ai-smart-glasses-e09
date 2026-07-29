package androidx.compose.ui.draw;

import defpackage.dza;
import defpackage.gha;
import defpackage.j92;
import defpackage.k1b;
import defpackage.mj8;
import defpackage.ms7;
import defpackage.om;
import defpackage.rw2;
import defpackage.t08;
import defpackage.uh4;
import defpackage.v3f;
import defpackage.vvb;
import defpackage.wvb;

/* JADX INFO: loaded from: classes.dex */
final class PainterElement extends gha<wvb> {

    @k1b
    public final j92 C;

    @dza
    public final vvb c;
    public final boolean d;

    @dza
    public final om e;

    @dza
    public final rw2 f;
    public final float m;

    public PainterElement(@dza vvb vvbVar, boolean z, @dza om omVar, @dza rw2 rw2Var, float f, @k1b j92 j92Var) {
        this.c = vvbVar;
        this.d = z;
        this.e = omVar;
        this.f = rw2Var;
        this.m = f;
        this.C = j92Var;
    }

    public static /* synthetic */ PainterElement copy$default(PainterElement painterElement, vvb vvbVar, boolean z, om omVar, rw2 rw2Var, float f, j92 j92Var, int i, Object obj) {
        if ((i & 1) != 0) {
            vvbVar = painterElement.c;
        }
        if ((i & 2) != 0) {
            z = painterElement.d;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            omVar = painterElement.e;
        }
        om omVar2 = omVar;
        if ((i & 8) != 0) {
            rw2Var = painterElement.f;
        }
        rw2 rw2Var2 = rw2Var;
        if ((i & 16) != 0) {
            f = painterElement.m;
        }
        float f2 = f;
        if ((i & 32) != 0) {
            j92Var = painterElement.C;
        }
        return painterElement.copy(vvbVar, z2, omVar2, rw2Var2, f2, j92Var);
    }

    @dza
    public final vvb component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    @dza
    public final om component3() {
        return this.e;
    }

    @dza
    public final rw2 component4() {
        return this.f;
    }

    public final float component5() {
        return this.m;
    }

    @k1b
    public final j92 component6() {
        return this.C;
    }

    @dza
    public final PainterElement copy(@dza vvb vvbVar, boolean z, @dza om omVar, @dza rw2 rw2Var, float f, @k1b j92 j92Var) {
        return new PainterElement(vvbVar, z, omVar, rw2Var, f, j92Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return t08.areEqual(this.c, painterElement.c) && this.d == painterElement.d && t08.areEqual(this.e, painterElement.e) && t08.areEqual(this.f, painterElement.f) && Float.compare(this.m, painterElement.m) == 0 && t08.areEqual(this.C, painterElement.C);
    }

    @dza
    public final om getAlignment() {
        return this.e;
    }

    public final float getAlpha() {
        return this.m;
    }

    @k1b
    public final j92 getColorFilter() {
        return this.C;
    }

    @dza
    public final rw2 getContentScale() {
        return this.f;
    }

    @dza
    public final vvb getPainter() {
        return this.c;
    }

    public final boolean getSizeToIntrinsics() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((((((this.c.hashCode() * 31) + Boolean.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + Float.hashCode(this.m)) * 31;
        j92 j92Var = this.C;
        return iHashCode + (j92Var == null ? 0 : j92Var.hashCode());
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("paint");
        ms7Var.getProperties().set("painter", this.c);
        ms7Var.getProperties().set("sizeToIntrinsics", Boolean.valueOf(this.d));
        ms7Var.getProperties().set("alignment", this.e);
        ms7Var.getProperties().set("contentScale", this.f);
        ms7Var.getProperties().set("alpha", Float.valueOf(this.m));
        ms7Var.getProperties().set("colorFilter", this.C);
    }

    @dza
    public String toString() {
        return "PainterElement(painter=" + this.c + ", sizeToIntrinsics=" + this.d + ", alignment=" + this.e + ", contentScale=" + this.f + ", alpha=" + this.m + ", colorFilter=" + this.C + ')';
    }

    @Override // defpackage.gha
    @dza
    public wvb create() {
        return new wvb(this.c, this.d, this.e, this.f, this.m, this.C);
    }

    @Override // defpackage.gha
    public void update(@dza wvb wvbVar) {
        boolean sizeToIntrinsics = wvbVar.getSizeToIntrinsics();
        boolean z = this.d;
        boolean z2 = sizeToIntrinsics != z || (z && !v3f.m4814equalsimpl0(wvbVar.getPainter().mo3843getIntrinsicSizeNHjbRc(), this.c.mo3843getIntrinsicSizeNHjbRc()));
        wvbVar.setPainter(this.c);
        wvbVar.setSizeToIntrinsics(this.d);
        wvbVar.setAlignment(this.e);
        wvbVar.setContentScale(this.f);
        wvbVar.setAlpha(this.m);
        wvbVar.setColorFilter(this.C);
        if (z2) {
            mj8.invalidateMeasurement(wvbVar);
        }
        uh4.invalidateDraw(wvbVar);
    }
}
