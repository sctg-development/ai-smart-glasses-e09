package androidx.compose.foundation;

import com.arthenica.ffmpegkit.MediaInformation;
import defpackage.cz3;
import defpackage.ddf;
import defpackage.dg4;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.hgc;
import defpackage.k1b;
import defpackage.kib;
import defpackage.md9;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class MagnifierElement extends gha<md9> {
    public static final int N = 0;
    public final long C;
    public final float F;
    public final float H;
    public final boolean L;

    @dza
    public final hgc M;

    @dza
    public final gm6<cz3, kib> c;

    @k1b
    public final gm6<cz3, kib> d;

    @k1b
    public final gm6<dg4, u1h> e;
    public final float f;
    public final boolean m;

    public /* synthetic */ MagnifierElement(gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar, oo3 oo3Var) {
        this(gm6Var, gm6Var2, gm6Var3, f, z, j, f2, f3, z2, hgcVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.c == magnifierElement.c && this.d == magnifierElement.d && this.f == magnifierElement.f && this.m == magnifierElement.m && dg4.m1330equalsimpl0(this.C, magnifierElement.C) && yf4.m5431equalsimpl0(this.F, magnifierElement.F) && yf4.m5431equalsimpl0(this.H, magnifierElement.H) && this.L == magnifierElement.L && this.e == magnifierElement.e && t08.areEqual(this.M, magnifierElement.M);
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        gm6<cz3, kib> gm6Var = this.d;
        int iHashCode2 = (((((((((((((iHashCode + (gm6Var != null ? gm6Var.hashCode() : 0)) * 31) + Float.hashCode(this.f)) * 31) + Boolean.hashCode(this.m)) * 31) + dg4.m1335hashCodeimpl(this.C)) * 31) + yf4.m5432hashCodeimpl(this.F)) * 31) + yf4.m5432hashCodeimpl(this.H)) * 31) + Boolean.hashCode(this.L)) * 31;
        gm6<dg4, u1h> gm6Var2 = this.e;
        return ((iHashCode2 + (gm6Var2 != null ? gm6Var2.hashCode() : 0)) * 31) + this.M.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("magnifier");
        ms7Var.getProperties().set("sourceCenter", this.c);
        ms7Var.getProperties().set("magnifierCenter", this.d);
        ms7Var.getProperties().set("zoom", Float.valueOf(this.f));
        ms7Var.getProperties().set(MediaInformation.KEY_SIZE, dg4.m1321boximpl(this.C));
        ms7Var.getProperties().set("cornerRadius", yf4.m5424boximpl(this.F));
        ms7Var.getProperties().set("elevation", yf4.m5424boximpl(this.H));
        ms7Var.getProperties().set("clippingEnabled", Boolean.valueOf(this.L));
    }

    public /* synthetic */ MagnifierElement(gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar, int i, oo3 oo3Var) {
        this(gm6Var, (i & 2) != 0 ? null : gm6Var2, (i & 4) != 0 ? null : gm6Var3, (i & 8) != 0 ? Float.NaN : f, (i & 16) != 0 ? false : z, (i & 32) != 0 ? dg4.b.m1342getUnspecifiedMYxV2XQ() : j, (i & 64) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, (i & 128) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f3, (i & 256) != 0 ? true : z2, hgcVar, null);
    }

    @Override // defpackage.gha
    @dza
    public md9 create() {
        return new md9(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, null);
    }

    @Override // defpackage.gha
    public void update(@dza md9 md9Var) {
        md9Var.m3278update5F03MCQ(this.c, this.d, this.f, this.m, this.C, this.F, this.H, this.L, this.e, this.M);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MagnifierElement(gm6<? super cz3, kib> gm6Var, gm6<? super cz3, kib> gm6Var2, gm6<? super dg4, u1h> gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar) {
        this.c = gm6Var;
        this.d = gm6Var2;
        this.e = gm6Var3;
        this.f = f;
        this.m = z;
        this.C = j;
        this.F = f2;
        this.H = f3;
        this.L = z2;
        this.M = hgcVar;
    }
}
