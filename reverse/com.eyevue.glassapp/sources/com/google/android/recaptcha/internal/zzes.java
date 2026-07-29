package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.d92;
import defpackage.dza;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.of1;
import defpackage.r13;
import defpackage.u1h;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* JADX INFO: loaded from: classes4.dex */
public final class zzes implements zzeo {

    @k1b
    private static Timer zza;

    @dza
    private final Context zzb;

    @dza
    private final zzet zzc;

    @dza
    private final r13 zzd;

    @k1b
    private final zzei zze;

    public zzes(@dza Context context, @dza zzet zzetVar, @dza r13 r13Var) {
        this.zzb = context;
        this.zzc = zzetVar;
        this.zzd = r13Var;
        zzeg zzegVar = zzei.zza;
        zzei zzeiVar = null;
        try {
            zzei zzeiVar2 = zzei.zzd;
            zzeiVar2 = zzeiVar2 == null ? new zzei(context, null) : zzeiVar2;
            zzei.zzd = zzeiVar2;
            zzeiVar = zzeiVar2;
        } catch (Exception unused) {
        }
        this.zze = zzeiVar;
        zzh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() {
        zzei zzeiVar;
        zzei zzeiVar2 = this.zze;
        if (zzeiVar2 != null) {
            for (List<zzej> list : d92.windowed(zzeiVar2.zzd(), 20, 20, true)) {
                zzrd zzrdVarZzi = zzrf.zzi();
                ArrayList arrayList = new ArrayList();
                for (zzej zzejVar : list) {
                    try {
                        zztx zztxVarZzk = zztx.zzk(zzkh.zzg().zzj(zzejVar.zzc()));
                        int iZzN = zztxVarZzk.zzN();
                        int i = iZzN - 1;
                        if (iZzN == 0) {
                            throw null;
                        }
                        if (i == 0) {
                            zzrdVarZzi.zzq(zztxVarZzk.zzf());
                        } else if (i == 1) {
                            zzrdVarZzi.zzr(zztxVarZzk.zzg());
                        } else {
                            if (i != 2) {
                                throw new ixa();
                            }
                            u1h u1hVar = u1h.a;
                        }
                        arrayList.add(zzejVar);
                    } catch (Exception unused) {
                        zzei zzeiVar3 = this.zze;
                        if (zzeiVar3 != null) {
                            zzeiVar3.zzf(zzejVar);
                        }
                    }
                }
                if (zzrdVarZzi.zze() + zzrdVarZzi.zzf() != 0) {
                    if (this.zzc.zza(((zzrf) zzrdVarZzi.zzk()).zzd()) && (zzeiVar = this.zze) != null) {
                        zzeiVar.zza(arrayList);
                    }
                }
            }
        }
    }

    private final void zzh() {
        if (zza == null) {
            Timer timer = new Timer();
            zza = timer;
            timer.schedule(new zzep(this), 120000L, 120000L);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzeo
    public final void zza(@dza zztx zztxVar) {
        of1.launch$default(this.zzd, null, null, new zzer(this, zztxVar, null), 3, null);
        zzh();
    }
}
