package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class jj0 extends kg5.c {
    public final yg5 a;
    public final kg5.c.a b;

    public jj0(yg5 yg5Var, kg5.c.a aVar) {
        if (yg5Var == null) {
            throw new NullPointerException("Null fieldPath");
        }
        this.a = yg5Var;
        if (aVar == null) {
            throw new NullPointerException("Null kind");
        }
        this.b = aVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kg5.c)) {
            return false;
        }
        kg5.c cVar = (kg5.c) obj;
        return this.a.equals(cVar.getFieldPath()) && this.b.equals(cVar.getKind());
    }

    @Override // kg5.c
    public yg5 getFieldPath() {
        return this.a;
    }

    @Override // kg5.c
    public kg5.c.a getKind() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode();
    }

    public String toString() {
        return "Segment{fieldPath=" + this.a + ", kind=" + this.b + qqh.e;
    }
}
