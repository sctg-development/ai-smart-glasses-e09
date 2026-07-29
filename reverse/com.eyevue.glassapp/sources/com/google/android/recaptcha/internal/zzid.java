package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.dza;
import defpackage.k1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzid implements zzih {

    @dza
    private final Context zza;

    public zzid(@dza Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzie.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    @k1b
    public final Object zza(@dza Object... objArr) {
        return this.zza.getSharedPreferences("_GRECAPTCHA", 0);
    }
}
