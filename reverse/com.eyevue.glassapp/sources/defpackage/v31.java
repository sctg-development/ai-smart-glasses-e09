package defpackage;

import android.graphics.ColorFilter;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class v31 extends j92 {
    public final long c;
    public final int d;

    public /* synthetic */ v31(long j, int i, oo3 oo3Var) {
        this(j, i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v31)) {
            return false;
        }
        v31 v31Var = (v31) obj;
        return e92.m1585equalsimpl0(this.c, v31Var.c) && u31.m4591equalsimpl0(this.d, v31Var.d);
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m4804getBlendMode0nO6VwU() {
        return this.d;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m4805getColor0d7_KjU() {
        return this.c;
    }

    public int hashCode() {
        return (e92.m1591hashCodeimpl(this.c) * 31) + u31.m4592hashCodeimpl(this.d);
    }

    @dza
    public String toString() {
        return "BlendModeColorFilter(color=" + ((Object) e92.m1592toStringimpl(this.c)) + ", blendMode=" + ((Object) u31.m4593toStringimpl(this.d)) + ')';
    }

    public /* synthetic */ v31(long j, int i, ColorFilter colorFilter, oo3 oo3Var) {
        this(j, i, colorFilter);
    }

    private v31(long j, int i, ColorFilter colorFilter) {
        super(colorFilter);
        this.c = j;
        this.d = i;
    }

    private v31(long j, int i) {
        this(j, i, iq.m2304actualTintColorFilterxETnrds(j, i), null);
    }
}
