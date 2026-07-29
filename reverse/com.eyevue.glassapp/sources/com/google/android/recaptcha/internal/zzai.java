package com.google.android.recaptcha.internal;

import defpackage.of1;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public final class zzai extends TimerTask {
    final /* synthetic */ zzan zza;

    public zzai(zzan zzanVar) {
        this.zza = zzanVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzan zzanVar = this.zza;
        of1.launch$default(zzanVar.zzb, null, null, new zzaj(zzanVar, null), 3, null);
    }
}
