package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import defpackage.k01;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;

/* JADX INFO: loaded from: classes4.dex */
@mkh
public final class zzd extends zzz {

    @l1b
    private BaseGmsClient zza;
    private final int zzb;

    public zzd(@kya BaseGmsClient baseGmsClient, int i) {
        this.zza = baseGmsClient;
        this.zzb = i;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @k01
    public final void onPostInitComplete(int i, @kya IBinder iBinder, @l1b Bundle bundle) {
        Preconditions.checkNotNull(this.zza, "onPostInitComplete can be called only once per call to getRemoteService");
        this.zza.onPostInitHandler(i, iBinder, bundle, this.zzb);
        this.zza = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @k01
    public final void zzb(int i, @l1b Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @k01
    public final void zzc(int i, @kya IBinder iBinder, @kya zzj zzjVar) {
        BaseGmsClient baseGmsClient = this.zza;
        Preconditions.checkNotNull(baseGmsClient, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        Preconditions.checkNotNull(zzjVar);
        baseGmsClient.zzc(zzjVar);
        onPostInitComplete(i, iBinder, zzjVar.zza);
    }
}
