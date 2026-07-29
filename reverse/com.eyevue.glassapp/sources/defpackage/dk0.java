package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class dk0 extends p9e {
    public final String a;
    public final long b;

    public dk0(String str, long j) {
        if (str == null) {
            throw new NullPointerException("Null sdkName");
        }
        this.a = str;
        this.b = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p9e)) {
            return false;
        }
        p9e p9eVar = (p9e) obj;
        return this.a.equals(p9eVar.getSdkName()) && this.b == p9eVar.getMillis();
    }

    @Override // defpackage.p9e
    public long getMillis() {
        return this.b;
    }

    @Override // defpackage.p9e
    public String getSdkName() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.b;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "SdkHeartBeatResult{sdkName=" + this.a + ", millis=" + this.b + qqh.e;
    }
}
