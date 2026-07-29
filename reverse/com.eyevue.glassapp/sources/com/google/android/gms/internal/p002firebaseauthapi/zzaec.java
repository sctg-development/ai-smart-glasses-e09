package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.bei;
import defpackage.l1b;
import defpackage.mkh;

/* JADX INFO: loaded from: classes4.dex */
@mkh
final class zzaec extends zzaff<Void, bei> {
    private final String zzv;
    private final String zzw;

    @l1b
    private final String zzx;

    public zzaec(String str, String str2, @l1b String str3) {
        super(2);
        this.zzv = Preconditions.checkNotEmpty(str);
        this.zzw = Preconditions.checkNotEmpty(str2);
        this.zzx = str3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "unenrollMfa";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        ((bei) this.zze).zza(this.zzj, zzacq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource taskCompletionSource, zzaeo zzaeoVar) {
        this.zzg = new zzafp(this, taskCompletionSource);
        zzaeoVar.zza(this.zzv, this.zzw, this.zzx, this.zzb);
    }
}
