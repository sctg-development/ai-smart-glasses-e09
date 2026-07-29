package androidx.media3.exoplayer;

import android.os.SystemClock;
import defpackage.f4h;
import defpackage.h1a;
import defpackage.ij1;
import defpackage.r80;
import defpackage.uy8;
import defpackage.vn1;
import defpackage.x8h;
import defpackage.z89;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class d implements uy8 {
    public static final float t = 0.97f;
    public static final float u = 1.03f;
    public static final long v = 1000;
    public static final float w = 0.1f;
    public static final long x = 500;
    public static final float y = 0.999f;
    public static final long z = 20;
    public final float a;
    public final float b;
    public final long c;
    public final float d;
    public final long e;
    public final long f;
    public final float g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public long s;

    public static final class b {
        public float a = 0.97f;
        public float b = 1.03f;
        public long c = 1000;
        public float d = 1.0E-7f;
        public long e = x8h.msToUs(20);
        public long f = x8h.msToUs(500);
        public float g = 0.999f;

        public d build() {
            return new d(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        @vn1
        public b setFallbackMaxPlaybackSpeed(float f) {
            r80.checkArgument(f >= 1.0f);
            this.b = f;
            return this;
        }

        @vn1
        public b setFallbackMinPlaybackSpeed(float f) {
            r80.checkArgument(0.0f < f && f <= 1.0f);
            this.a = f;
            return this;
        }

        @vn1
        public b setMaxLiveOffsetErrorMsForUnitSpeed(long j) {
            r80.checkArgument(j > 0);
            this.e = x8h.msToUs(j);
            return this;
        }

        @vn1
        public b setMinPossibleLiveOffsetSmoothingFactor(float f) {
            r80.checkArgument(f >= 0.0f && f < 1.0f);
            this.g = f;
            return this;
        }

        @vn1
        public b setMinUpdateIntervalMs(long j) {
            r80.checkArgument(j > 0);
            this.c = j;
            return this;
        }

        @vn1
        public b setProportionalControlFactor(float f) {
            r80.checkArgument(f > 0.0f);
            this.d = f / 1000000.0f;
            return this;
        }

        @vn1
        public b setTargetLiveOffsetIncrementOnRebufferMs(long j) {
            r80.checkArgument(j >= 0);
            this.f = x8h.msToUs(j);
            return this;
        }
    }

    private void adjustTargetLiveOffsetUs(long j) {
        long j2 = this.r + (this.s * 3);
        if (this.m > j2) {
            float fMsToUs = x8h.msToUs(this.c);
            this.m = z89.max(j2, this.j, this.m - (((long) ((this.p - 1.0f) * fMsToUs)) + ((long) ((this.n - 1.0f) * fMsToUs))));
            return;
        }
        long jConstrainValue = x8h.constrainValue(j - ((long) (Math.max(0.0f, this.p - 1.0f) / this.d)), this.m, j2);
        this.m = jConstrainValue;
        long j3 = this.l;
        if (j3 == ij1.b || jConstrainValue <= j3) {
            return;
        }
        this.m = j3;
    }

    private void maybeResetTargetLiveOffsetUs() {
        long j;
        long j2 = this.h;
        if (j2 != ij1.b) {
            j = this.i;
            if (j == ij1.b) {
                long j3 = this.k;
                if (j3 != ij1.b && j2 < j3) {
                    j2 = j3;
                }
                j = this.l;
                if (j == ij1.b || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.j == j) {
            return;
        }
        this.j = j;
        this.m = j;
        this.r = ij1.b;
        this.s = ij1.b;
        this.q = ij1.b;
    }

    private static long smooth(long j, long j2, float f) {
        return (long) ((j * f) + ((1.0f - f) * j2));
    }

    private void updateSmoothedMinPossibleLiveOffsetUs(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.r;
        if (j4 == ij1.b) {
            this.r = j3;
            this.s = 0L;
        } else {
            long jMax = Math.max(j3, smooth(j4, j3, this.g));
            this.r = jMax;
            this.s = smooth(this.s, Math.abs(j3 - jMax), this.g);
        }
    }

    @Override // defpackage.uy8
    public float getAdjustedPlaybackSpeed(long j, long j2) {
        if (this.h == ij1.b) {
            return 1.0f;
        }
        updateSmoothedMinPossibleLiveOffsetUs(j, j2);
        if (this.q != ij1.b && SystemClock.elapsedRealtime() - this.q < this.c) {
            return this.p;
        }
        this.q = SystemClock.elapsedRealtime();
        adjustTargetLiveOffsetUs(j);
        long j3 = j - this.m;
        if (Math.abs(j3) < this.e) {
            this.p = 1.0f;
        } else {
            this.p = x8h.constrainValue((this.d * j3) + 1.0f, this.o, this.n);
        }
        return this.p;
    }

    @Override // defpackage.uy8
    public long getTargetLiveOffsetUs() {
        return this.m;
    }

    @Override // defpackage.uy8
    public void notifyRebuffer() {
        long j = this.m;
        if (j == ij1.b) {
            return;
        }
        long j2 = j + this.f;
        this.m = j2;
        long j3 = this.l;
        if (j3 != ij1.b && j2 > j3) {
            this.m = j3;
        }
        this.q = ij1.b;
    }

    @Override // defpackage.uy8
    public void setLiveConfiguration(h1a.g gVar) {
        this.h = x8h.msToUs(gVar.a);
        this.k = x8h.msToUs(gVar.b);
        this.l = x8h.msToUs(gVar.c);
        float f = gVar.d;
        if (f == -3.4028235E38f) {
            f = this.a;
        }
        this.o = f;
        float f2 = gVar.e;
        if (f2 == -3.4028235E38f) {
            f2 = this.b;
        }
        this.n = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.h = ij1.b;
        }
        maybeResetTargetLiveOffsetUs();
    }

    @Override // defpackage.uy8
    public void setTargetLiveOffsetOverrideUs(long j) {
        this.i = j;
        maybeResetTargetLiveOffsetUs();
    }

    private d(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = j;
        this.d = f3;
        this.e = j2;
        this.f = j3;
        this.g = f4;
        this.h = ij1.b;
        this.i = ij1.b;
        this.k = ij1.b;
        this.l = ij1.b;
        this.o = f;
        this.n = f2;
        this.p = 1.0f;
        this.q = ij1.b;
        this.j = ij1.b;
        this.m = ij1.b;
        this.r = ij1.b;
        this.s = ij1.b;
    }
}
