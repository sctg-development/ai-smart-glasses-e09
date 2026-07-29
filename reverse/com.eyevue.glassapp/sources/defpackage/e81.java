package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class e81 extends mhd {

    @k1b
    public final mhd b;
    public final float c;
    public final float d;
    public final int e;

    public /* synthetic */ e81(mhd mhdVar, float f, float f2, int i, oo3 oo3Var) {
        this(mhdVar, f, f2, i);
    }

    @Override // defpackage.mhd
    @smd(31)
    @dza
    public RenderEffect a() {
        return shd.a.m4340createBlurEffect8A3gB4(this.b, this.c, this.d, this.e);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e81)) {
            return false;
        }
        e81 e81Var = (e81) obj;
        return this.c == e81Var.c && this.d == e81Var.d && mag.m3257equalsimpl0(this.e, e81Var.e) && t08.areEqual(this.b, e81Var.b);
    }

    public int hashCode() {
        mhd mhdVar = this.b;
        return ((((((mhdVar != null ? mhdVar.hashCode() : 0) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d)) * 31) + mag.m3258hashCodeimpl(this.e);
    }

    @dza
    public String toString() {
        return "BlurEffect(renderEffect=" + this.b + ", radiusX=" + this.c + ", radiusY=" + this.d + ", edgeTreatment=" + ((Object) mag.m3259toStringimpl(this.e)) + ')';
    }

    private e81(mhd mhdVar, float f, float f2, int i) {
        super(null);
        this.b = mhdVar;
        this.c = f;
        this.d = f2;
        this.e = i;
    }

    public /* synthetic */ e81(mhd mhdVar, float f, float f2, int i, int i2, oo3 oo3Var) {
        this(mhdVar, f, (i2 & 4) != 0 ? f : f2, (i2 & 8) != 0 ? mag.b.m3261getClamp3opZhB0() : i, null);
    }
}
