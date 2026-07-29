package com.google.android.recaptcha.internal;

import defpackage.dza;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbr {

    @dza
    private final String zza;

    @dza
    private final String zzb;

    @dza
    private final String zzc;

    @dza
    private final String zzd;

    public zzbr(@dza String str) {
        this.zza = "https://www.recaptcha.net/recaptcha/api3";
        this.zzb = "https://www.recaptcha.net/recaptcha/api3".concat("/mri");
        this.zzc = "https://www.recaptcha.net/recaptcha/api3".concat("/mlg");
        this.zzd = "https://www.recaptcha.net/recaptcha/api3".concat("/mrr");
    }

    @dza
    public final String zza() {
        return this.zza;
    }

    @dza
    public final String zzb() {
        return this.zzb;
    }

    @dza
    public final String zzc() {
        return this.zzc;
    }

    @dza
    public final String zzd() {
        return this.zzd;
    }

    public zzbr() {
        this("https://www.recaptcha.net/recaptcha/api3");
    }
}
