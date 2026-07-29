package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;

/* JADX INFO: loaded from: classes4.dex */
public final class zzek {

    @dza
    private final String zza;

    @dza
    private String zzb;

    @dza
    private String zzc;

    @dza
    private final Context zzd;

    @dza
    private final zzeo zze;

    @k1b
    private String zzf;

    @k1b
    private Integer zzg;

    @dza
    private final int zzh;

    private zzek(String str, String str2, String str3, int i, Context context, zzeo zzeoVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzh = i;
        this.zzd = context;
        this.zze = zzeoVar;
    }

    @dza
    public final zzek zza() {
        return new zzek(this);
    }

    @dza
    public final zzek zzb(int i) {
        this.zzg = Integer.valueOf(i);
        return this;
    }

    @dza
    public final zzek zzc(@dza String str) {
        this.zzf = str;
        return this;
    }

    @dza
    public final String zzd() {
        return this.zzc;
    }

    public final void zze(@dza zztx zztxVar) {
        this.zze.zza(zztxVar);
    }

    @dza
    public final zzen zzf(@dza int i) {
        String str = this.zzb;
        String str2 = this.zzc;
        String str3 = this.zzf;
        zzcc zzccVar = new zzcc();
        Context context = this.zzd;
        Integer num = this.zzg;
        return new zzen(i, this.zza, this.zzh, str, str2, str3, null, this.zze, zzccVar, context, num);
    }

    public /* synthetic */ zzek(String str, String str2, String str3, int i, Context context, zzeo zzeoVar, oo3 oo3Var) {
        this(str, str2, str3, i, context, zzeoVar);
    }

    private zzek(zzek zzekVar) {
        this(zzekVar.zza, zzekVar.zzb, zzekVar.zzc, zzekVar.zzh, zzekVar.zzd, zzekVar.zze);
        this.zzf = zzekVar.zzf;
        this.zzg = zzekVar.zzg;
    }
}
