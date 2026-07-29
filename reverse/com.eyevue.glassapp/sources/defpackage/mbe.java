package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mbe {
    public static final mbe c;
    public static final mbe d;
    public static final mbe e;
    public static final mbe f;
    public static final mbe g;
    public final long a;
    public final long b;

    static {
        mbe mbeVar = new mbe(0L, 0L);
        c = mbeVar;
        d = new mbe(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new mbe(Long.MAX_VALUE, 0L);
        f = new mbe(0L, Long.MAX_VALUE);
        g = mbeVar;
    }

    public mbe(long j, long j2) {
        r80.checkArgument(j >= 0);
        r80.checkArgument(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mbe.class != obj.getClass()) {
            return false;
        }
        mbe mbeVar = (mbe) obj;
        return this.a == mbeVar.a && this.b == mbeVar.b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public long resolveSeekPositionUs(long j, long j2, long j3) {
        long j4 = this.a;
        if (j4 == 0 && this.b == 0) {
            return j;
        }
        long jSubtractWithOverflowDefault = x8h.subtractWithOverflowDefault(j, j4, Long.MIN_VALUE);
        long jAddWithOverflowDefault = x8h.addWithOverflowDefault(j, this.b, Long.MAX_VALUE);
        boolean z = false;
        boolean z2 = jSubtractWithOverflowDefault <= j2 && j2 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j3 && j3 <= jAddWithOverflowDefault) {
            z = true;
        }
        if (z2 && z) {
            return Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
        }
        if (z2) {
            return j2;
        }
        return z ? j3 : jSubtractWithOverflowDefault;
    }
}
