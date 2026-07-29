package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class voh implements lbe {
    public final toh d;
    public final int e;
    public final long f;
    public final long g;
    public final long h;

    public voh(toh tohVar, int i, long j, long j2) {
        this.d = tohVar;
        this.e = i;
        this.f = j;
        long j3 = (j2 - j) / ((long) tohVar.e);
        this.g = j3;
        this.h = blockIndexToTimeUs(j3);
    }

    private long blockIndexToTimeUs(long j) {
        return x8h.scaleLargeTimestamp(j * ((long) this.e), 1000000L, this.d.c);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.h;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        long jConstrainValue = x8h.constrainValue((((long) this.d.c) * j) / (((long) this.e) * 1000000), 0L, this.g - 1);
        long j2 = this.f + (((long) this.d.e) * jConstrainValue);
        long jBlockIndexToTimeUs = blockIndexToTimeUs(jConstrainValue);
        nbe nbeVar = new nbe(jBlockIndexToTimeUs, j2);
        if (jBlockIndexToTimeUs >= j || jConstrainValue == this.g - 1) {
            return new lbe.a(nbeVar);
        }
        long j3 = jConstrainValue + 1;
        return new lbe.a(nbeVar, new nbe(blockIndexToTimeUs(j3), this.f + (((long) this.d.e) * j3)));
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }
}
