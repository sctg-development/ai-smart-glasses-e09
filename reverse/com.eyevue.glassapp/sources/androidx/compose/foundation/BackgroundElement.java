package androidx.compose.foundation;

import defpackage.dza;
import defpackage.e92;
import defpackage.gha;
import defpackage.gm6;
import defpackage.hm0;
import defpackage.k1b;
import defpackage.lpe;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.qc1;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends gha<hm0> {
    public final long c;

    @k1b
    public final qc1 d;
    public final float e;

    @dza
    public final lpe f;

    @dza
    public final gm6<ms7, u1h> m;

    public /* synthetic */ BackgroundElement(long j, qc1 qc1Var, float f, lpe lpeVar, gm6 gm6Var, oo3 oo3Var) {
        this(j, qc1Var, f, lpeVar, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && e92.m1585equalsimpl0(this.c, backgroundElement.c) && t08.areEqual(this.d, backgroundElement.d) && this.e == backgroundElement.e && t08.areEqual(this.f, backgroundElement.f);
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iM1591hashCodeimpl = e92.m1591hashCodeimpl(this.c) * 31;
        qc1 qc1Var = this.d;
        return ((((iM1591hashCodeimpl + (qc1Var != null ? qc1Var.hashCode() : 0)) * 31) + Float.hashCode(this.e)) * 31) + this.f.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.m.invoke(ms7Var);
    }

    public /* synthetic */ BackgroundElement(long j, qc1 qc1Var, float f, lpe lpeVar, gm6 gm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? null : qc1Var, f, lpeVar, gm6Var, null);
    }

    @Override // defpackage.gha
    @dza
    public hm0 create() {
        return new hm0(this.c, this.d, this.e, this.f, null);
    }

    @Override // defpackage.gha
    public void update(@dza hm0 hm0Var) {
        hm0Var.m2205setColor8_81llA(this.c);
        hm0Var.setBrush(this.d);
        hm0Var.setAlpha(this.e);
        hm0Var.setShape(this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BackgroundElement(long j, qc1 qc1Var, float f, lpe lpeVar, gm6<? super ms7, u1h> gm6Var) {
        this.c = j;
        this.d = qc1Var;
        this.e = f;
        this.f = lpeVar;
        this.m = gm6Var;
    }
}
