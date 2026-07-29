package com.google.android.recaptcha.internal;

import defpackage.d92;
import defpackage.dza;
import defpackage.qxg;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhz implements zzhx {

    @dza
    private final zzhy zza;

    public zzhz(@dza zzhy zzhyVar, @dza zzhw zzhwVar) {
        this.zza = zzhyVar;
    }

    private final zztz zzb(String str, List list) throws zzce {
        if (str.length() == 0) {
            throw new zzce(3, 17, null);
        }
        try {
            zzhv zzhvVar = new zzhv(this.zza.zza(d92.toLongArray(list)), 255L, zzhv.zza);
            StringBuilder sb = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                sb.append((char) qxg.m4029constructorimpl(qxg.m4029constructorimpl(str.charAt(i)) ^ qxg.m4029constructorimpl((int) zzhvVar.zza())));
            }
            return zztz.zzg(zzkh.zzh().zzj(sb.toString()));
        } catch (Exception e) {
            throw new zzce(3, 18, e);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzhx
    @dza
    public final zztz zza(@dza zzub zzubVar) throws zzce {
        zzjh zzjhVarZzb = zzjh.zzb();
        zztz zztzVarZzb = zzb(zzubVar.zzj(), zzubVar.zzk());
        zzjhVarZzb.zzf();
        long jZza = zzjhVarZzb.zza(TimeUnit.MICROSECONDS);
        int i = zzbk.zza;
        zzbk.zza(zzbl.zzh.zza(), jZza);
        return zztzVarZzb;
    }
}
