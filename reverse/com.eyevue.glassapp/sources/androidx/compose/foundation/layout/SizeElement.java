package androidx.compose.foundation.layout;

import defpackage.d4f;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends gha<d4f> {

    @dza
    public final gm6<ms7, u1h> C;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final boolean m;

    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, boolean z, gm6 gm6Var, oo3 oo3Var) {
        this(f, f2, f3, f4, z, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return yf4.m5431equalsimpl0(this.c, sizeElement.c) && yf4.m5431equalsimpl0(this.d, sizeElement.d) && yf4.m5431equalsimpl0(this.e, sizeElement.e) && yf4.m5431equalsimpl0(this.f, sizeElement.f) && this.m == sizeElement.m;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((((yf4.m5432hashCodeimpl(this.c) * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + yf4.m5432hashCodeimpl(this.e)) * 31) + yf4.m5432hashCodeimpl(this.f)) * 31) + Boolean.hashCode(this.m);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.C.invoke(ms7Var);
    }

    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, boolean z, gm6 gm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f, (i & 2) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, (i & 4) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f3, (i & 8) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f4, z, gm6Var, null);
    }

    @Override // defpackage.gha
    @dza
    public d4f create() {
        return new d4f(this.c, this.d, this.e, this.f, this.m, null);
    }

    @Override // defpackage.gha
    public void update(@dza d4f d4fVar) {
        d4fVar.m1231setMinWidth0680j_4(this.c);
        d4fVar.m1230setMinHeight0680j_4(this.d);
        d4fVar.m1229setMaxWidth0680j_4(this.e);
        d4fVar.m1228setMaxHeight0680j_4(this.f);
        d4fVar.setEnforceIncoming(this.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SizeElement(float f, float f2, float f3, float f4, boolean z, gm6<? super ms7, u1h> gm6Var) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.m = z;
        this.C = gm6Var;
    }
}
