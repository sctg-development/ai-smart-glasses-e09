package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class hk0 extends sgf.a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final b14 f;

    public hk0(String str, String str2, String str3, String str4, int i, b14 b14Var) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.d = str4;
        this.e = i;
        if (b14Var == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f = b14Var;
    }

    @Override // sgf.a
    public String appIdentifier() {
        return this.a;
    }

    @Override // sgf.a
    public int deliveryMechanism() {
        return this.e;
    }

    @Override // sgf.a
    public b14 developmentPlatformProvider() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sgf.a)) {
            return false;
        }
        sgf.a aVar = (sgf.a) obj;
        return this.a.equals(aVar.appIdentifier()) && this.b.equals(aVar.versionCode()) && this.c.equals(aVar.versionName()) && this.d.equals(aVar.installUuid()) && this.e == aVar.deliveryMechanism() && this.f.equals(aVar.developmentPlatformProvider());
    }

    public int hashCode() {
        return ((((((((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.f.hashCode();
    }

    @Override // sgf.a
    public String installUuid() {
        return this.d;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + qqh.e;
    }

    @Override // sgf.a
    public String versionCode() {
        return this.b;
    }

    @Override // sgf.a
    public String versionName() {
        return this.c;
    }
}
