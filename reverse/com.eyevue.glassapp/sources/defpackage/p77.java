package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@o55
public final class p77 {
    public static final int d = 0;
    public final long a;
    public final long b;
    public long c;

    public /* synthetic */ p77(long j, long j2, long j3, oo3 oo3Var) {
        this(j, j2, j3);
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0$ui_release, reason: not valid java name */
    public final long m3825getOriginalEventPositionF1C5BW0$ui_release() {
        return this.c;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m3826getPositionF1C5BW0() {
        return this.b;
    }

    public final long getUptimeMillis() {
        return this.a;
    }

    @dza
    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.a + ", position=" + ((Object) kib.m2907toStringimpl(this.b)) + ')';
    }

    public /* synthetic */ p77(long j, long j2, oo3 oo3Var) {
        this(j, j2);
    }

    private p77(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = kib.b.m2915getZeroF1C5BW0();
    }

    private p77(long j, long j2, long j3) {
        this(j, j2, (oo3) null);
        this.c = j3;
    }
}
