package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class hj0 extends kg5.a {
    public final v7f c;
    public final fb4 d;
    public final int e;

    public hj0(v7f v7fVar, fb4 fb4Var, int i) {
        if (v7fVar == null) {
            throw new NullPointerException("Null readTime");
        }
        this.c = v7fVar;
        if (fb4Var == null) {
            throw new NullPointerException("Null documentKey");
        }
        this.d = fb4Var;
        this.e = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kg5.a)) {
            return false;
        }
        kg5.a aVar = (kg5.a) obj;
        return this.c.equals(aVar.getReadTime()) && this.d.equals(aVar.getDocumentKey()) && this.e == aVar.getLargestBatchId();
    }

    @Override // kg5.a
    public fb4 getDocumentKey() {
        return this.d;
    }

    @Override // kg5.a
    public int getLargestBatchId() {
        return this.e;
    }

    @Override // kg5.a
    public v7f getReadTime() {
        return this.c;
    }

    public int hashCode() {
        return ((((this.c.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e;
    }

    public String toString() {
        return "IndexOffset{readTime=" + this.c + ", documentKey=" + this.d + ", largestBatchId=" + this.e + qqh.e;
    }
}
