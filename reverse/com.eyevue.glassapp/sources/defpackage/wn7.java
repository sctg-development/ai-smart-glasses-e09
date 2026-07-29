package defpackage;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public final class wn7 implements pbe {

    @mkh
    public static final long h = 100000;
    public final long d;
    public final long e;
    public final int f;
    public final vn7 g;

    public wn7(long j, long j2, long j3) {
        this.g = new vn7(new long[]{j2}, new long[]{0}, j);
        this.d = j2;
        this.e = j3;
        int i = ij1.f;
        if (j == ij1.b) {
            this.f = ij1.f;
            return;
        }
        long jScaleLargeValue = x8h.scaleLargeValue(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jScaleLargeValue > 0 && jScaleLargeValue <= 2147483647L) {
            i = (int) jScaleLargeValue;
        }
        this.f = i;
    }

    public void a(long j) {
        this.g.setDurationUs(j);
    }

    @Override // defpackage.pbe
    public int getAverageBitrate() {
        return this.f;
    }

    @Override // defpackage.pbe
    public long getDataEndPosition() {
        return this.e;
    }

    @Override // defpackage.pbe
    public long getDataStartPosition() {
        return this.d;
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.g.getDurationUs();
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        return this.g.getSeekPoints(j);
    }

    @Override // defpackage.pbe
    public long getTimeUs(long j) {
        return this.g.getTimeUs(j);
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return this.g.isSeekable();
    }

    public boolean isTimeUsInIndex(long j) {
        return this.g.isTimeUsInIndex(j, 100000L);
    }

    public void maybeAddSeekPoint(long j, long j2) {
        if (isTimeUsInIndex(j)) {
            return;
        }
        this.g.addSeekPoint(j, j2);
    }
}
