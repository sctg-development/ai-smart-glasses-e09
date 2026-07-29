package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class nib extends mhd {

    @k1b
    public final mhd b;
    public final long c;

    public /* synthetic */ nib(mhd mhdVar, long j, oo3 oo3Var) {
        this(mhdVar, j);
    }

    @Override // defpackage.mhd
    @smd(31)
    @dza
    public RenderEffect a() {
        return shd.a.m4341createOffsetEffectUv8p0NA(this.b, this.c);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nib)) {
            return false;
        }
        nib nibVar = (nib) obj;
        return t08.areEqual(this.b, nibVar.b) && kib.m2896equalsimpl0(this.c, nibVar.c);
    }

    public int hashCode() {
        mhd mhdVar = this.b;
        return ((mhdVar != null ? mhdVar.hashCode() : 0) * 31) + kib.m2901hashCodeimpl(this.c);
    }

    @dza
    public String toString() {
        return "OffsetEffect(renderEffect=" + this.b + ", offset=" + ((Object) kib.m2907toStringimpl(this.c)) + ')';
    }

    private nib(mhd mhdVar, long j) {
        super(null);
        this.b = mhdVar;
        this.c = j;
    }
}
