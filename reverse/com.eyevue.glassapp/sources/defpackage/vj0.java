package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class vj0 extends h9c {
    public final long a;
    public final mqg b;
    public final ux4 c;

    public vj0(long j, mqg mqgVar, ux4 ux4Var) {
        this.a = j;
        if (mqgVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = mqgVar;
        if (ux4Var == null) {
            throw new NullPointerException("Null event");
        }
        this.c = ux4Var;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h9c)) {
            return false;
        }
        h9c h9cVar = (h9c) obj;
        return this.a == h9cVar.getId() && this.b.equals(h9cVar.getTransportContext()) && this.c.equals(h9cVar.getEvent());
    }

    @Override // defpackage.h9c
    public ux4 getEvent() {
        return this.c;
    }

    @Override // defpackage.h9c
    public long getId() {
        return this.a;
    }

    @Override // defpackage.h9c
    public mqg getTransportContext() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        return ((((((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + qqh.e;
    }
}
