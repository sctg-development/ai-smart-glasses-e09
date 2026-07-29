package com.google.android.recaptcha.internal;

import defpackage.of1;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public final class zzep extends TimerTask {
    final /* synthetic */ zzes zza;

    public zzep(zzes zzesVar) {
        this.zza = zzesVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzes zzesVar = this.zza;
        of1.launch$default(zzesVar.zzd, null, null, new zzeq(zzesVar, null), 3, null);
    }
}
