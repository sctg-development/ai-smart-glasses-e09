package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.internal.zzaf;
import com.google.firebase.auth.internal.zzz;
import defpackage.bei;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.om5;
import defpackage.ula;

/* JADX INFO: loaded from: classes4.dex */
@mkh
final class zzacy extends zzaff<AuthResult, bei> {
    private final ula zzv;
    private final String zzw;

    @l1b
    private final String zzx;

    public zzacy(ula ulaVar, String str, @l1b String str2) {
        super(2);
        this.zzv = (ula) Preconditions.checkNotNull(ulaVar);
        this.zzw = Preconditions.checkNotEmpty(str);
        this.zzx = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzaf zzafVarZza = zzacq.zza(this.zzc, this.zzk);
        FirebaseUser firebaseUser = this.zzd;
        if (firebaseUser != null && !firebaseUser.getUid().equalsIgnoreCase(zzafVarZza.getUid())) {
            zza(new Status(om5.t));
        } else {
            ((bei) this.zze).zza(this.zzj, zzafVarZza);
            zzb(new zzz(zzafVarZza));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource taskCompletionSource, zzaeo zzaeoVar) {
        this.zzg = new zzafp(this, taskCompletionSource);
        zzaeoVar.zza(this.zzw, this.zzv, this.zzx, this.zzb);
    }
}
