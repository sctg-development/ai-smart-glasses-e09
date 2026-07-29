package com.google.android.recaptcha.internal;

import defpackage.d92;
import defpackage.dza;
import defpackage.jo7;
import defpackage.k1b;
import defpackage.t08;
import defpackage.zlf;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfu {

    @k1b
    private Set zza;

    @k1b
    private Set zzb;

    @k1b
    private Long zzc;
    private int zzd;

    private static final boolean zzc(String str, Set set) {
        Iterator it = zlf.split$default((CharSequence) str, new char[]{jo7.c}, false, 0, 6, (Object) null).iterator();
        String strConcat = "";
        while (it.hasNext()) {
            String strConcat2 = strConcat.concat(String.valueOf((String) it.next()));
            if (set.contains(strConcat2)) {
                return true;
            }
            strConcat = strConcat2.concat(".");
        }
        return false;
    }

    public final void zza(@dza zzrv zzrvVar) {
        this.zza = d92.toSet(zzrvVar.zzf().zzi());
        this.zzb = d92.toSet(zzrvVar.zzg().zzi());
    }

    public final boolean zzb(@dza String str) {
        Set set = this.zza;
        if (set == null || this.zzb == null) {
            if (this.zzc == null) {
                this.zzc = Long.valueOf(System.currentTimeMillis());
            }
            this.zzd++;
            return true;
        }
        t08.checkNotNull(set, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        if (set.isEmpty()) {
            return true;
        }
        Set set2 = this.zzb;
        t08.checkNotNull(set2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        if (zzc(str, set2)) {
            return false;
        }
        return zzc(str, set);
    }
}
