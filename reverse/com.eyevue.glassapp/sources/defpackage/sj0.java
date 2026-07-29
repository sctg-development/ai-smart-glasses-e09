package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class sj0 extends g59 {
    public final long b;

    public sj0(long j) {
        this.b = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof g59) && this.b == ((g59) obj).getNextRequestWaitMillis();
    }

    @Override // defpackage.g59
    public long getNextRequestWaitMillis() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        return ((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.b + qqh.e;
    }
}
