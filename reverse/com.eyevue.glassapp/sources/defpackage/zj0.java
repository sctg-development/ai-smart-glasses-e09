package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class zj0 extends fsd {
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    public zj0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.c = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.d = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.e = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f = str4;
        this.g = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fsd)) {
            return false;
        }
        fsd fsdVar = (fsd) obj;
        return this.c.equals(fsdVar.getRolloutId()) && this.d.equals(fsdVar.getParameterKey()) && this.e.equals(fsdVar.getParameterValue()) && this.f.equals(fsdVar.getVariantId()) && this.g == fsdVar.getTemplateVersion();
    }

    @Override // defpackage.fsd
    public String getParameterKey() {
        return this.d;
    }

    @Override // defpackage.fsd
    public String getParameterValue() {
        return this.e;
    }

    @Override // defpackage.fsd
    public String getRolloutId() {
        return this.c;
    }

    @Override // defpackage.fsd
    public long getTemplateVersion() {
        return this.g;
    }

    @Override // defpackage.fsd
    public String getVariantId() {
        return this.f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.c.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.f.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.g;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.c + ", parameterKey=" + this.d + ", parameterValue=" + this.e + ", variantId=" + this.f + ", templateVersion=" + this.g + qqh.e;
    }
}
