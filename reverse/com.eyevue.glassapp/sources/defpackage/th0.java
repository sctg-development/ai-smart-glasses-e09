package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class th0 extends cm0 {
    public final cm0.a a;
    public final long b;

    public th0(cm0.a aVar, long j) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.a = aVar;
        this.b = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cm0)) {
            return false;
        }
        cm0 cm0Var = (cm0) obj;
        return this.a.equals(cm0Var.getStatus()) && this.b == cm0Var.getNextRequestWaitMillis();
    }

    @Override // defpackage.cm0
    public long getNextRequestWaitMillis() {
        return this.b;
    }

    @Override // defpackage.cm0
    public cm0.a getStatus() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.b;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.a + ", nextRequestWaitMillis=" + this.b + qqh.e;
    }
}
