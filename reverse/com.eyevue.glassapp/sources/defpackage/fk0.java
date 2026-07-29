package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class fk0 extends xef {
    public final long a;
    public final long b;
    public final long c;

    public fk0(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xef)) {
            return false;
        }
        xef xefVar = (xef) obj;
        return this.a == xefVar.getEpochMillis() && this.b == xefVar.getElapsedRealtime() && this.c == xefVar.getUptimeMillis();
    }

    @Override // defpackage.xef
    public long getElapsedRealtime() {
        return this.b;
    }

    @Override // defpackage.xef
    public long getEpochMillis() {
        return this.a;
    }

    @Override // defpackage.xef
    public long getUptimeMillis() {
        return this.c;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.b;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j3 = this.c;
        return i2 ^ ((int) ((j3 >>> 32) ^ j3));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.a + ", elapsedRealtime=" + this.b + ", uptimeMillis=" + this.c + qqh.e;
    }
}
