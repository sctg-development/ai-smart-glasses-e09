package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.bei;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.ula;

/* JADX INFO: loaded from: classes4.dex */
@mkh
final class zzacv extends zzaff<Void, bei> {
    private final ula zzv;
    private final String zzw;

    @l1b
    private final String zzx;

    @l1b
    private final String zzy;

    public zzacv(ula ulaVar, String str, @l1b String str2, @l1b String str3) {
        super(2);
        this.zzv = (ula) Preconditions.checkNotNull(ulaVar);
        this.zzw = Preconditions.checkNotEmpty(str);
        this.zzx = str2;
        this.zzy = str3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "finalizeMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        ((bei) this.zze).zza(this.zzj, zzacq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource taskCompletionSource, zzaeo zzaeoVar) {
        this.zzg = new zzafp(this, taskCompletionSource);
        zzaeoVar.zza(this.zzv, this.zzw, this.zzx, this.zzy, this.zzb);
    }
}
