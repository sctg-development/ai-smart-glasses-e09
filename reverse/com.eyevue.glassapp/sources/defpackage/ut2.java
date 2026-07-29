package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ut2 extends tt2 implements pbe {
    public final long k;
    public final int l;
    public final int m;
    public final boolean n;
    public final long o;

    public ut2(long j, long j2, zka.a aVar, boolean z) {
        this(j, j2, aVar.f, aVar.c, z);
    }

    public ut2 copyWithNewDataEndPosition(long j) {
        return new ut2(j, this.k, this.l, this.m, this.n);
    }

    @Override // defpackage.pbe
    public int getAverageBitrate() {
        return this.l;
    }

    @Override // defpackage.pbe
    public long getDataEndPosition() {
        return this.o;
    }

    @Override // defpackage.pbe
    public long getDataStartPosition() {
        return this.k;
    }

    @Override // defpackage.pbe
    public long getTimeUs(long j) {
        return getTimeUsAtPosition(j);
    }

    public ut2(long j, long j2, int i, int i2, boolean z) {
        super(j, j2, i, i2, z);
        this.k = j2;
        this.l = i;
        this.m = i2;
        this.n = z;
        this.o = j == -1 ? -1L : j;
    }
}
