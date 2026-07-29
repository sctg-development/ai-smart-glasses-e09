package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class i2f implements lbe {
    public final long d;
    public final long e;

    public i2f(long j) {
        this(j, 0L);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.d;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        return new lbe.a(new nbe(j, this.e));
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }

    public i2f(long j, long j2) {
        this.d = j;
        this.e = j2;
    }
}
