package defpackage;

import android.graphics.ColorFilter;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class ts8 extends j92 {
    public final long c;
    public final long d;

    public /* synthetic */ ts8(long j, long j2, oo3 oo3Var) {
        this(j, j2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts8)) {
            return false;
        }
        ts8 ts8Var = (ts8) obj;
        return e92.m1585equalsimpl0(this.c, ts8Var.c) && e92.m1585equalsimpl0(this.d, ts8Var.d);
    }

    /* JADX INFO: renamed from: getAdd-0d7_KjU, reason: not valid java name */
    public final long m4539getAdd0d7_KjU() {
        return this.d;
    }

    /* JADX INFO: renamed from: getMultiply-0d7_KjU, reason: not valid java name */
    public final long m4540getMultiply0d7_KjU() {
        return this.c;
    }

    public int hashCode() {
        return (e92.m1591hashCodeimpl(this.c) * 31) + e92.m1591hashCodeimpl(this.d);
    }

    @dza
    public String toString() {
        return "LightingColorFilter(multiply=" + ((Object) e92.m1592toStringimpl(this.c)) + ", add=" + ((Object) e92.m1592toStringimpl(this.d)) + ')';
    }

    public /* synthetic */ ts8(long j, long j2, ColorFilter colorFilter, oo3 oo3Var) {
        this(j, j2, colorFilter);
    }

    private ts8(long j, long j2, ColorFilter colorFilter) {
        super(colorFilter);
        this.c = j;
        this.d = j2;
    }

    private ts8(long j, long j2) {
        this(j, j2, iq.m2303actualLightingColorFilterOWjLjI(j, j2), null);
    }
}
