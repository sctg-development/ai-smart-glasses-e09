package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mhc {
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    public static final int R = 3;
    public static final int S = 4;
    public static final int T = 5;
    public static final int U = 6;
    public static final int V = 7;
    public static final int W = 9;
    public static final int X = 10;
    public static final int Y = 11;
    public static final int Z = 12;
    public static final int a0 = 13;
    public static final int b0 = 14;
    public static final int c0 = 15;
    public static final int d0 = 16;
    public static final mhc e0 = merge(new mhc[0]);
    public final int A;
    public final long B;
    public final int C;
    public final long D;
    public final long E;
    public final long F;
    public final long G;
    public final long H;
    public final int I;
    public final int J;
    public final int K;
    public final List<a> L;
    public final List<a> M;
    public final long[] N;
    public final int a;
    public final List<c> b;
    public final List<long[]> c;
    public final long d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final long o;
    public final int p;
    public final List<b> q;
    public final List<b> r;
    public final long s;
    public final long t;
    public final long u;
    public final long v;
    public final long w;
    public final long x;
    public final int y;
    public final int z;

    public static final class a {
        public final zn.b a;
        public final Exception b;

        public a(zn.b bVar, Exception exc) {
            this.a = bVar;
            this.b = exc;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a.equals(aVar.a)) {
                return this.b.equals(aVar.b);
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }

    public static final class b {
        public final zn.b a;

        @l1b
        public final androidx.media3.common.a b;

        public b(zn.b bVar, @l1b androidx.media3.common.a aVar) {
            this.a = bVar;
            this.b = aVar;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.a.equals(bVar.a)) {
                return false;
            }
            androidx.media3.common.a aVar = this.b;
            androidx.media3.common.a aVar2 = bVar.b;
            if (aVar != null) {
                return aVar.equals(aVar2);
            }
            return aVar2 == null;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            androidx.media3.common.a aVar = this.b;
            return iHashCode + (aVar != null ? aVar.hashCode() : 0);
        }
    }

    public static final class c {
        public final zn.b a;
        public final int b;

        public c(zn.b bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.b != cVar.b) {
                return false;
            }
            return this.a.equals(cVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b;
        }
    }

    public mhc(int i, long[] jArr, List<c> list, List<long[]> list2, long j, int i2, int i3, int i4, int i5, long j2, int i6, int i7, int i8, int i9, int i10, long j3, int i11, List<b> list3, List<b> list4, long j4, long j5, long j6, long j7, long j8, long j9, int i12, int i13, int i14, long j10, int i15, long j11, long j12, long j13, long j14, long j15, int i16, int i17, int i18, List<a> list5, List<a> list6) {
        this.a = i;
        this.N = jArr;
        this.b = Collections.unmodifiableList(list);
        this.c = Collections.unmodifiableList(list2);
        this.d = j;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = j2;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = Collections.unmodifiableList(list3);
        this.r = Collections.unmodifiableList(list4);
        this.s = j4;
        this.t = j5;
        this.u = j6;
        this.v = j7;
        this.w = j8;
        this.x = j9;
        this.y = i12;
        this.z = i13;
        this.A = i14;
        this.B = j10;
        this.C = i15;
        this.D = j11;
        this.E = j12;
        this.F = j13;
        this.G = j14;
        this.H = j15;
        this.I = i16;
        this.J = i17;
        this.K = i18;
        this.L = Collections.unmodifiableList(list5);
        this.M = Collections.unmodifiableList(list6);
    }

    public static mhc merge(mhc... mhcVarArr) {
        int i;
        int i2 = 16;
        long[] jArr = new long[16];
        int length = mhcVarArr.length;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        long jMax = ij1.b;
        long jMin = ij1.b;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        long j11 = ij1.b;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        long j12 = -1;
        int i18 = 0;
        long j13 = -1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i3 < length) {
            mhc mhcVar = mhcVarArr[i3];
            i4 += mhcVar.a;
            for (int i22 = 0; i22 < i2; i22++) {
                jArr[i22] = jArr[i22] + mhcVar.N[i22];
            }
            if (jMin == ij1.b) {
                jMin = mhcVar.d;
                i = length;
            } else {
                i = length;
                long j14 = mhcVar.d;
                if (j14 != ij1.b) {
                    jMin = Math.min(jMin, j14);
                }
            }
            i6 += mhcVar.e;
            i7 += mhcVar.f;
            i8 += mhcVar.g;
            i9 += mhcVar.h;
            if (j11 == ij1.b) {
                j11 = mhcVar.i;
            } else {
                long j15 = mhcVar.i;
                if (j15 != ij1.b) {
                    j11 += j15;
                }
            }
            i10 += mhcVar.j;
            i11 += mhcVar.k;
            i12 += mhcVar.l;
            i13 += mhcVar.m;
            i14 += mhcVar.n;
            if (jMax == ij1.b) {
                jMax = mhcVar.o;
            } else {
                long j16 = mhcVar.o;
                if (j16 != ij1.b) {
                    jMax = Math.max(jMax, j16);
                }
            }
            i15 += mhcVar.p;
            j += mhcVar.s;
            j2 += mhcVar.t;
            j3 += mhcVar.u;
            j4 += mhcVar.v;
            j5 += mhcVar.w;
            j6 += mhcVar.x;
            i16 += mhcVar.y;
            i17 += mhcVar.z;
            if (i5 == -1) {
                i5 = mhcVar.A;
            } else {
                int i23 = mhcVar.A;
                if (i23 != -1) {
                    i5 += i23;
                }
            }
            if (j12 == -1) {
                j12 = mhcVar.B;
            } else {
                long j17 = mhcVar.B;
                if (j17 != -1) {
                    j12 += j17;
                }
            }
            i18 += mhcVar.C;
            if (j13 == -1) {
                j13 = mhcVar.D;
            } else {
                long j18 = mhcVar.D;
                if (j18 != -1) {
                    j13 += j18;
                }
            }
            j7 += mhcVar.E;
            j8 += mhcVar.F;
            j9 += mhcVar.G;
            j10 += mhcVar.H;
            i19 += mhcVar.I;
            i20 += mhcVar.J;
            i21 += mhcVar.K;
            i3++;
            length = i;
            i2 = 16;
        }
        return new mhc(i4, jArr, Collections.emptyList(), Collections.emptyList(), jMin, i6, i7, i8, i9, j11, i10, i11, i12, i13, i14, jMax, i15, Collections.emptyList(), Collections.emptyList(), j, j2, j3, j4, j5, j6, i16, i17, i5, j12, i18, j13, j7, j8, j9, j10, i19, i20, i21, Collections.emptyList(), Collections.emptyList());
    }

    public float getAbandonedBeforeReadyRatio() {
        int i = this.f;
        int i2 = this.a;
        int i3 = this.e;
        int i4 = i - (i2 - i3);
        if (i3 == 0) {
            return 0.0f;
        }
        return i4 / i3;
    }

    public float getAudioUnderrunRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.H * 1000.0f) / totalPlayTimeMs;
    }

    public float getDroppedFramesRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.G * 1000.0f) / totalPlayTimeMs;
    }

    public float getEndedRatio() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.g / i;
    }

    public float getFatalErrorRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.J * 1000.0f) / totalPlayTimeMs;
    }

    public float getFatalErrorRatio() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.I / i;
    }

    public float getJoinTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalJoinTimeMs() / totalPlayAndWaitTimeMs;
    }

    public int getMeanAudioFormatBitrate() {
        long j = this.w;
        if (j == 0) {
            return -1;
        }
        return (int) (this.x / j);
    }

    public int getMeanBandwidth() {
        long j = this.E;
        if (j == 0) {
            return -1;
        }
        return (int) ((this.F * 8000) / j);
    }

    public long getMeanElapsedTimeMs() {
        return this.a == 0 ? ij1.b : getTotalElapsedTimeMs() / ((long) this.a);
    }

    public int getMeanInitialAudioFormatBitrate() {
        int i = this.C;
        if (i == 0) {
            return -1;
        }
        return (int) (this.D / ((long) i));
    }

    public int getMeanInitialVideoFormatBitrate() {
        int i = this.z;
        if (i == 0) {
            return -1;
        }
        return (int) (this.B / ((long) i));
    }

    public int getMeanInitialVideoFormatHeight() {
        int i = this.y;
        if (i == 0) {
            return -1;
        }
        return this.A / i;
    }

    public long getMeanJoinTimeMs() {
        int i = this.j;
        return i == 0 ? ij1.b : this.i / ((long) i);
    }

    public float getMeanNonFatalErrorCount() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.K / i;
    }

    public float getMeanPauseBufferCount() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.l / i;
    }

    public float getMeanPauseCount() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.k / i;
    }

    public long getMeanPausedTimeMs() {
        return this.e == 0 ? ij1.b : getTotalPausedTimeMs() / ((long) this.e);
    }

    public long getMeanPlayAndWaitTimeMs() {
        return this.e == 0 ? ij1.b : getTotalPlayAndWaitTimeMs() / ((long) this.e);
    }

    public long getMeanPlayTimeMs() {
        return this.e == 0 ? ij1.b : getTotalPlayTimeMs() / ((long) this.e);
    }

    public float getMeanRebufferCount() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.n / i;
    }

    public long getMeanRebufferTimeMs() {
        return this.e == 0 ? ij1.b : getTotalRebufferTimeMs() / ((long) this.e);
    }

    public float getMeanSeekCount() {
        int i = this.e;
        if (i == 0) {
            return 0.0f;
        }
        return this.m / i;
    }

    public long getMeanSeekTimeMs() {
        return this.e == 0 ? ij1.b : getTotalSeekTimeMs() / ((long) this.e);
    }

    public long getMeanSingleRebufferTimeMs() {
        return this.n == 0 ? ij1.b : (getPlaybackStateDurationMs(6) + getPlaybackStateDurationMs(7)) / ((long) this.n);
    }

    public long getMeanSingleSeekTimeMs() {
        return this.m == 0 ? ij1.b : getTotalSeekTimeMs() / ((long) this.m);
    }

    public float getMeanTimeBetweenFatalErrors() {
        return 1.0f / getFatalErrorRate();
    }

    public float getMeanTimeBetweenNonFatalErrors() {
        return 1.0f / getNonFatalErrorRate();
    }

    public float getMeanTimeBetweenRebuffers() {
        return 1.0f / getRebufferRate();
    }

    public int getMeanVideoFormatBitrate() {
        long j = this.u;
        if (j == 0) {
            return -1;
        }
        return (int) (this.v / j);
    }

    public int getMeanVideoFormatHeight() {
        long j = this.s;
        if (j == 0) {
            return -1;
        }
        return (int) (this.t / j);
    }

    public long getMeanWaitTimeMs() {
        return this.e == 0 ? ij1.b : getTotalWaitTimeMs() / ((long) this.e);
    }

    public long getMediaTimeMsAtRealtimeMs(long j) {
        if (this.c.isEmpty()) {
            return ij1.b;
        }
        int i = 0;
        while (i < this.c.size() && this.c.get(i)[0] <= j) {
            i++;
        }
        if (i == 0) {
            return this.c.get(0)[1];
        }
        if (i == this.c.size()) {
            List<long[]> list = this.c;
            return list.get(list.size() - 1)[1];
        }
        int i2 = i - 1;
        long j2 = this.c.get(i2)[0];
        long j3 = this.c.get(i2)[1];
        long j4 = this.c.get(i)[0];
        long j5 = this.c.get(i)[1];
        long j6 = j4 - j2;
        if (j6 == 0) {
            return j3;
        }
        return j3 + ((long) ((j5 - j3) * ((j - j2) / j6)));
    }

    public float getNonFatalErrorRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.K * 1000.0f) / totalPlayTimeMs;
    }

    public int getPlaybackStateAtTime(long j) {
        int i = 0;
        for (c cVar : this.b) {
            if (cVar.a.a > j) {
                break;
            }
            i = cVar.b;
        }
        return i;
    }

    public long getPlaybackStateDurationMs(int i) {
        return this.N[i];
    }

    public float getRebufferRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.n * 1000.0f) / totalPlayTimeMs;
    }

    public float getRebufferTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalRebufferTimeMs() / totalPlayAndWaitTimeMs;
    }

    public float getSeekTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalSeekTimeMs() / totalPlayAndWaitTimeMs;
    }

    public long getTotalElapsedTimeMs() {
        long j = 0;
        for (int i = 0; i < 16; i++) {
            j += this.N[i];
        }
        return j;
    }

    public long getTotalJoinTimeMs() {
        return getPlaybackStateDurationMs(2);
    }

    public long getTotalPausedTimeMs() {
        return getPlaybackStateDurationMs(4) + getPlaybackStateDurationMs(7);
    }

    public long getTotalPlayAndWaitTimeMs() {
        return getTotalPlayTimeMs() + getTotalWaitTimeMs();
    }

    public long getTotalPlayTimeMs() {
        return getPlaybackStateDurationMs(3);
    }

    public long getTotalRebufferTimeMs() {
        return getPlaybackStateDurationMs(6);
    }

    public long getTotalSeekTimeMs() {
        return getPlaybackStateDurationMs(5);
    }

    public long getTotalWaitTimeMs() {
        return getPlaybackStateDurationMs(2) + getPlaybackStateDurationMs(6) + getPlaybackStateDurationMs(5);
    }

    public float getWaitTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalWaitTimeMs() / totalPlayAndWaitTimeMs;
    }
}
