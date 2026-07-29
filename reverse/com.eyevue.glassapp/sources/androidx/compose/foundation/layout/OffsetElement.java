package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.rib;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
final class OffsetElement extends gha<rib> {
    public final float c;
    public final float d;
    public final boolean e;

    @dza
    public final gm6<ms7, u1h> f;

    public /* synthetic */ OffsetElement(float f, float f2, boolean z, gm6 gm6Var, oo3 oo3Var) {
        this(f, f2, z, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        if (offsetElement == null) {
            return false;
        }
        return yf4.m5431equalsimpl0(this.c, offsetElement.c) && yf4.m5431equalsimpl0(this.d, offsetElement.d) && this.e == offsetElement.e;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.f;
    }

    public final boolean getRtlAware() {
        return this.e;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m324getXD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m325getYD9Ej5fM() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((yf4.m5432hashCodeimpl(this.c) * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + Boolean.hashCode(this.e);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.f.invoke(ms7Var);
    }

    @dza
    public String toString() {
        return "OffsetModifierElement(x=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", y=" + ((Object) yf4.m5437toStringimpl(this.d)) + ", rtlAware=" + this.e + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private OffsetElement(float f, float f2, boolean z, gm6<? super ms7, u1h> gm6Var) {
        this.c = f;
        this.d = f2;
        this.e = z;
        this.f = gm6Var;
    }

    @Override // defpackage.gha
    @dza
    public rib create() {
        return new rib(this.c, this.d, this.e, null);
    }

    @Override // defpackage.gha
    public void update(@dza rib ribVar) {
        ribVar.m4156setX0680j_4(this.c);
        ribVar.m4157setY0680j_4(this.d);
        ribVar.setRtlAware(this.e);
    }
}
