package defpackage;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class fga implements pbe {
    public final long[] d;
    public final long[] e;
    public final long f;

    private fga(long[] jArr, long[] jArr2, long j) {
        this.d = jArr;
        this.e = jArr2;
        this.f = j == ij1.b ? x8h.msToUs(jArr2[jArr2.length - 1]) : j;
    }

    public static fga create(long j, ega egaVar, long j2) {
        int length = egaVar.e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (egaVar.c + egaVar.e[i3]);
            j3 += (long) (egaVar.d + egaVar.f[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new fga(jArr, jArr2, j2);
    }

    private static Pair<Long, Long> linearlyInterpolate(long j, long[] jArr, long[] jArr2) {
        int iBinarySearchFloor = x8h.binarySearchFloor(jArr, j, true, true);
        long j2 = jArr[iBinarySearchFloor];
        long j3 = jArr2[iBinarySearchFloor];
        int i = iBinarySearchFloor + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.pbe
    public int getAverageBitrate() {
        return ij1.f;
    }

    @Override // defpackage.pbe
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // defpackage.pbe
    public long getDataStartPosition() {
        return 0L;
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.f;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        Pair<Long, Long> pairLinearlyInterpolate = linearlyInterpolate(x8h.usToMs(x8h.constrainValue(j, 0L, this.f)), this.e, this.d);
        return new lbe.a(new nbe(x8h.msToUs(((Long) pairLinearlyInterpolate.first).longValue()), ((Long) pairLinearlyInterpolate.second).longValue()));
    }

    @Override // defpackage.pbe
    public long getTimeUs(long j) {
        return x8h.msToUs(((Long) linearlyInterpolate(j, this.d, this.e).second).longValue());
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }
}
