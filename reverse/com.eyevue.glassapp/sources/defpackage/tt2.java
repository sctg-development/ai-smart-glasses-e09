package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class tt2 implements lbe {
    public final long d;
    public final long e;
    public final int f;
    public final long g;
    public final int h;
    public final long i;
    public final boolean j;

    public tt2(long j, long j2, int i, int i2) {
        this(j, j2, i, i2, false);
    }

    private long getFramePositionForTimeUs(long j) {
        long j2 = (j * ((long) this.h)) / 8000000;
        int i = this.f;
        long jMin = (j2 / ((long) i)) * ((long) i);
        long j3 = this.g;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - ((long) i));
        }
        return this.e + Math.max(jMin, 0L);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.i;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        if (this.g == -1 && !this.j) {
            return new lbe.a(new nbe(0L, this.e));
        }
        long framePositionForTimeUs = getFramePositionForTimeUs(j);
        long timeUsAtPosition = getTimeUsAtPosition(framePositionForTimeUs);
        nbe nbeVar = new nbe(timeUsAtPosition, framePositionForTimeUs);
        if (this.g != -1 && timeUsAtPosition < j) {
            int i = this.f;
            if (((long) i) + framePositionForTimeUs < this.d) {
                long j2 = framePositionForTimeUs + ((long) i);
                return new lbe.a(nbeVar, new nbe(getTimeUsAtPosition(j2), j2));
            }
        }
        return new lbe.a(nbeVar);
    }

    public long getTimeUsAtPosition(long j) {
        return getTimeUsAtPosition(j, this.e, this.h);
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return this.g != -1 || this.j;
    }

    public tt2(long j, long j2, int i, int i2, boolean z) {
        this.d = j;
        this.e = j2;
        this.f = i2 == -1 ? 1 : i2;
        this.h = i;
        this.j = z;
        if (j == -1) {
            this.g = -1L;
            this.i = ij1.b;
        } else {
            this.g = j - j2;
            this.i = getTimeUsAtPosition(j, j2, i);
        }
    }

    private static long getTimeUsAtPosition(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / ((long) i);
    }
}
