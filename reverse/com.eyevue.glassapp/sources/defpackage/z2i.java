package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class z2i extends a3i {
    public final int a;
    public final long b;

    public z2i(int i, long j) {
        this.a = i;
        this.b = j;
    }

    @Override // defpackage.a3i
    public final int a() {
        return this.a;
    }

    @Override // defpackage.a3i
    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3i) {
            a3i a3iVar = (a3i) obj;
            if (this.a == a3iVar.a() && this.b == a3iVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        return ((int) (j ^ (j >>> 32))) ^ ((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.a + ", eventTimestamp=" + this.b + qqh.e;
    }
}
