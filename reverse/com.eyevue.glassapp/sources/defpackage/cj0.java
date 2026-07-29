package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class cj0 extends ly4 {
    public final long g;
    public final int h;
    public final int i;
    public final long j;
    public final int k;

    public static final class b extends ly4.a {
        public Long a;
        public Integer b;
        public Integer c;
        public Long d;
        public Integer e;

        @Override // ly4.a
        public ly4 a() {
            String str = "";
            if (this.a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.b == null) {
                str = str + " loadBatchSize";
            }
            if (this.c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new cj0(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ly4.a
        public ly4.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // ly4.a
        public ly4.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // ly4.a
        public ly4.a d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // ly4.a
        public ly4.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // ly4.a
        public ly4.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.ly4
    public int b() {
        return this.i;
    }

    @Override // defpackage.ly4
    public long c() {
        return this.j;
    }

    @Override // defpackage.ly4
    public int d() {
        return this.h;
    }

    @Override // defpackage.ly4
    public int e() {
        return this.k;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ly4)) {
            return false;
        }
        ly4 ly4Var = (ly4) obj;
        return this.g == ly4Var.f() && this.h == ly4Var.d() && this.i == ly4Var.b() && this.j == ly4Var.c() && this.k == ly4Var.e();
    }

    @Override // defpackage.ly4
    public long f() {
        return this.g;
    }

    public int hashCode() {
        long j = this.g;
        int i = (((((((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.h) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.i) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.j;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.k;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.g + ", loadBatchSize=" + this.h + ", criticalSectionEnterTimeoutMs=" + this.i + ", eventCleanUpAge=" + this.j + ", maxBlobByteSizePerRow=" + this.k + qqh.e;
    }

    private cj0(long j, int i, int i2, long j2, int i3) {
        this.g = j;
        this.h = i;
        this.i = i2;
        this.j = j2;
        this.k = i3;
    }
}
