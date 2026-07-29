package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
@mkh
public final class lx2 {
    public static final int f = 0;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public /* synthetic */ lx2(long j, long j2, long j3, long j4, long j5, oo3 oo3Var) {
        this(j, j2, j3, j4, j5);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lx2)) {
            return false;
        }
        lx2 lx2Var = (lx2) obj;
        return e92.m1585equalsimpl0(this.a, lx2Var.a) && e92.m1585equalsimpl0(this.b, lx2Var.b) && e92.m1585equalsimpl0(this.c, lx2Var.c) && e92.m1585equalsimpl0(this.d, lx2Var.d) && e92.m1585equalsimpl0(this.e, lx2Var.e);
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m3183getBackgroundColor0d7_KjU() {
        return this.a;
    }

    /* JADX INFO: renamed from: getDisabledIconColor-0d7_KjU, reason: not valid java name */
    public final long m3184getDisabledIconColor0d7_KjU() {
        return this.e;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m3185getDisabledTextColor0d7_KjU() {
        return this.d;
    }

    /* JADX INFO: renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m3186getIconColor0d7_KjU() {
        return this.c;
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m3187getTextColor0d7_KjU() {
        return this.b;
    }

    public int hashCode() {
        return (((((((e92.m1591hashCodeimpl(this.a) * 31) + e92.m1591hashCodeimpl(this.b)) * 31) + e92.m1591hashCodeimpl(this.c)) * 31) + e92.m1591hashCodeimpl(this.d)) * 31) + e92.m1591hashCodeimpl(this.e);
    }

    @dza
    public String toString() {
        return "ContextMenuColors(backgroundColor=" + ((Object) e92.m1592toStringimpl(this.a)) + ", textColor=" + ((Object) e92.m1592toStringimpl(this.b)) + ", iconColor=" + ((Object) e92.m1592toStringimpl(this.c)) + ", disabledTextColor=" + ((Object) e92.m1592toStringimpl(this.d)) + ", disabledIconColor=" + ((Object) e92.m1592toStringimpl(this.e)) + ')';
    }

    private lx2(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }
}
