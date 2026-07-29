package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class vq5 {
    public static final int g = 15;

    @mkh
    public static final long h = 1000000;
    public boolean c;
    public boolean d;
    public int f;
    public a a = new a();
    public a b = new a();
    public long e = ij1.b;

    public static final class a {
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public long f;
        public final boolean[] g = new boolean[15];
        public int h;

        private static int getRecentFrameOutlierIndex(long j) {
            return (int) (j % 15);
        }

        public long getFrameDurationNs() {
            long j = this.e;
            if (j == 0) {
                return 0L;
            }
            return this.f / j;
        }

        public long getMatchingFrameDurationSumNs() {
            return this.f;
        }

        public boolean isLastFrameOutlier() {
            long j = this.d;
            if (j == 0) {
                return false;
            }
            return this.g[getRecentFrameOutlierIndex(j - 1)];
        }

        public boolean isSynced() {
            return this.d > 15 && this.h == 0;
        }

        public void onNextFrame(long j) {
            long j2 = this.d;
            if (j2 == 0) {
                this.a = j;
            } else if (j2 == 1) {
                long j3 = j - this.a;
                this.b = j3;
                this.f = j3;
                this.e = 1L;
            } else {
                long j4 = j - this.c;
                int recentFrameOutlierIndex = getRecentFrameOutlierIndex(j2);
                if (Math.abs(j4 - this.b) <= 1000000) {
                    this.e++;
                    this.f += j4;
                    boolean[] zArr = this.g;
                    if (zArr[recentFrameOutlierIndex]) {
                        zArr[recentFrameOutlierIndex] = false;
                        this.h--;
                    }
                } else {
                    boolean[] zArr2 = this.g;
                    if (!zArr2[recentFrameOutlierIndex]) {
                        zArr2[recentFrameOutlierIndex] = true;
                        this.h++;
                    }
                }
            }
            this.d++;
            this.c = j;
        }

        public void reset() {
            this.d = 0L;
            this.e = 0L;
            this.f = 0L;
            this.h = 0;
            Arrays.fill(this.g, false);
        }
    }

    public long getFrameDurationNs() {
        return isSynced() ? this.a.getFrameDurationNs() : ij1.b;
    }

    public float getFrameRate() {
        if (isSynced()) {
            return (float) (1.0E9d / this.a.getFrameDurationNs());
        }
        return -1.0f;
    }

    public int getFramesWithoutSyncCount() {
        return this.f;
    }

    public long getMatchingFrameDurationSumNs() {
        return isSynced() ? this.a.getMatchingFrameDurationSumNs() : ij1.b;
    }

    public boolean isSynced() {
        return this.a.isSynced();
    }

    public void onNextFrame(long j) {
        this.a.onNextFrame(j);
        if (this.a.isSynced() && !this.d) {
            this.c = false;
        } else if (this.e != ij1.b) {
            if (!this.c || this.b.isLastFrameOutlier()) {
                this.b.reset();
                this.b.onNextFrame(this.e);
            }
            this.c = true;
            this.b.onNextFrame(j);
        }
        if (this.c && this.b.isSynced()) {
            a aVar = this.a;
            this.a = this.b;
            this.b = aVar;
            this.c = false;
            this.d = false;
        }
        this.e = j;
        this.f = this.a.isSynced() ? 0 : this.f + 1;
    }

    public void reset() {
        this.a.reset();
        this.b.reset();
        this.c = false;
        this.e = ij1.b;
        this.f = 0;
    }
}
