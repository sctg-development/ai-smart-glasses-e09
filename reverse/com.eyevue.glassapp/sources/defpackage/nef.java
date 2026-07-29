package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class nef {
    public final long a;

    private /* synthetic */ nef(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ nef m3405boximpl(long j) {
        return new nef(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m3407constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ long m3408constructorimpl$default(int i, int i2, int i3, oo3 oo3Var) {
        if ((i3 & 2) != 0) {
            i2 = qef.b.m3968getDelayEo1U57Q();
        }
        return m3406constructorimpl(i, i2);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3409equalsimpl(long j, Object obj) {
        return (obj instanceof nef) && j == ((nef) obj).m3415unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3410equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getOffsetMillis-impl, reason: not valid java name */
    public static final int m3411getOffsetMillisimpl(long j) {
        return Math.abs((int) j);
    }

    /* JADX INFO: renamed from: getOffsetType-Eo1U57Q, reason: not valid java name */
    public static final int m3412getOffsetTypeEo1U57Q(long j) {
        boolean z = j > 0;
        if (z) {
            return qef.b.m3969getFastForwardEo1U57Q();
        }
        if (z) {
            throw new ixa();
        }
        return qef.b.m3968getDelayEo1U57Q();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3413hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3414toStringimpl(long j) {
        return "StartOffset(value=" + j + ')';
    }

    public boolean equals(Object obj) {
        return m3409equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3413hashCodeimpl(this.a);
    }

    public String toString() {
        return m3414toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3415unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m3406constructorimpl(int i, int i2) {
        return m3407constructorimpl(i * i2);
    }
}
