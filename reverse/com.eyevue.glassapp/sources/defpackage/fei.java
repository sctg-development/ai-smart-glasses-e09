package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class fei extends xdi {

    @l1b
    public final String a;

    @l1b
    public final String b;

    @l1b
    public final String c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xdi) {
            xdi xdiVar = (xdi) obj;
            String str = this.a;
            if (str != null ? str.equals(xdiVar.zzd()) : xdiVar.zzd() == null) {
                String str2 = this.b;
                if (str2 != null ? str2.equals(xdiVar.zzb()) : xdiVar.zzb() == null) {
                    String str3 = this.c;
                    if (str3 != null ? str3.equals(xdiVar.zzc()) : xdiVar.zzc() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str3 = this.c;
        return iHashCode2 ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "AttestationResult{recaptchaV2Token=" + this.a + ", playIntegrityToken=" + this.b + ", recaptchaEnterpriseToken=" + this.c + qqh.e;
    }

    @Override // defpackage.xdi
    @l1b
    public final String zzb() {
        return this.b;
    }

    @Override // defpackage.xdi
    @l1b
    public final String zzc() {
        return this.c;
    }

    @Override // defpackage.xdi
    @l1b
    public final String zzd() {
        return this.a;
    }

    private fei(@l1b String str, @l1b String str2, @l1b String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
