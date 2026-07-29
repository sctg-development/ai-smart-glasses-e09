package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class q9i extends cm5 {
    public String a;
    public String b;
    public boolean c = false;
    public boolean d = false;

    @Override // defpackage.cm5
    public final void forceRecaptchaFlowForTesting(boolean z) {
        this.d = z;
    }

    @Override // defpackage.cm5
    public final void setAppVerificationDisabledForTesting(boolean z) {
        this.c = z;
    }

    @Override // defpackage.cm5
    public final void setAutoRetrievedSmsCodeForPhoneNumber(@l1b String str, @l1b String str2) {
        this.a = str;
        this.b = str2;
    }

    @l1b
    public final String zza() {
        return this.a;
    }

    @l1b
    public final String zzb() {
        return this.b;
    }

    public final boolean zzc() {
        return this.d;
    }

    public final boolean zzd() {
        return (this.a == null || this.b == null) ? false : true;
    }

    public final boolean zze() {
        return this.c;
    }
}
