package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yzh implements pbe {
    public static final String k = "XingSeeker";
    public final long d;
    public final int e;
    public final long f;
    public final int g;
    public final long h;
    public final long i;

    @l1b
    public final long[] j;

    private yzh(long j, int i, long j2, int i2, long j3, @l1b long[] jArr) {
        this.d = j;
        this.e = i;
        this.f = j2;
        this.g = i2;
        this.h = j3;
        this.j = jArr;
        this.i = j3 != -1 ? j + j3 : -1L;
    }

    @l1b
    public static yzh create(xzh xzhVar, long j) {
        long jComputeDurationUs = xzhVar.computeDurationUs();
        if (jComputeDurationUs == ij1.b) {
            return null;
        }
        zka.a aVar = xzhVar.a;
        return new yzh(j, aVar.c, jComputeDurationUs, aVar.f, xzhVar.c, xzhVar.f);
    }

    private long getTimeUsForTableIndex(int i) {
        return (this.f * ((long) i)) / 100;
    }

    @Override // defpackage.pbe
    public int getAverageBitrate() {
        return this.g;
    }

    @Override // defpackage.pbe
    public long getDataEndPosition() {
        return this.i;
    }

    @Override // defpackage.pbe
    public long getDataStartPosition() {
        return this.d + ((long) this.e);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.f;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        if (!isSeekable()) {
            return new lbe.a(new nbe(0L, this.d + ((long) this.e)));
        }
        long jConstrainValue = x8h.constrainValue(j, 0L, this.f);
        double d = (jConstrainValue * 100.0d) / this.f;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = (long[]) r80.checkStateNotNull(this.j);
                double d3 = jArr[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new lbe.a(new nbe(jConstrainValue, this.d + x8h.constrainValue(Math.round((d2 / 256.0d) * this.h), this.e, this.h - 1)));
    }

    @Override // defpackage.pbe
    public long getTimeUs(long j) {
        long j2 = j - this.d;
        if (!isSeekable() || j2 <= this.e) {
            return 0L;
        }
        long[] jArr = (long[]) r80.checkStateNotNull(this.j);
        double d = (j2 * 256.0d) / this.h;
        int iBinarySearchFloor = x8h.binarySearchFloor(jArr, (long) d, true, true);
        long timeUsForTableIndex = getTimeUsForTableIndex(iBinarySearchFloor);
        long j3 = jArr[iBinarySearchFloor];
        int i = iBinarySearchFloor + 1;
        long timeUsForTableIndex2 = getTimeUsForTableIndex(i);
        long j4 = iBinarySearchFloor == 99 ? 256L : jArr[i];
        return timeUsForTableIndex + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (timeUsForTableIndex2 - timeUsForTableIndex));
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return this.j != null;
    }
}
