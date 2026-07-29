package com.google.android.recaptcha.internal;

import defpackage.dza;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzau {
    @dza
    public static final zzav zza() {
        zzav zzavVar = zzav.zzb;
        if (zzavVar != null) {
            return zzavVar;
        }
        zzav zzavVar2 = new zzav((Map) zzav.zzd.invoke(), null);
        zzav.zzc.clear();
        zzav.zzb = zzavVar2;
        return zzavVar2;
    }
}
