package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ij0 extends kg5.b {
    public final long a;
    public final kg5.a b;

    public ij0(long j, kg5.a aVar) {
        this.a = j;
        if (aVar == null) {
            throw new NullPointerException("Null offset");
        }
        this.b = aVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kg5.b)) {
            return false;
        }
        kg5.b bVar = (kg5.b) obj;
        return this.a == bVar.getSequenceNumber() && this.b.equals(bVar.getOffset());
    }

    @Override // kg5.b
    public kg5.a getOffset() {
        return this.b;
    }

    @Override // kg5.b
    public long getSequenceNumber() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a;
        return ((((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode();
    }

    public String toString() {
        return "IndexState{sequenceNumber=" + this.a + ", offset=" + this.b + qqh.e;
    }
}
