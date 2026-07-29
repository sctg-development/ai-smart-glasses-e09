package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzam;
import defpackage.gbi;
import defpackage.pm5;
import defpackage.xdi;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements OnCompleteListener<xdi> {
    public final /* synthetic */ c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ FirebaseAuth c;

    public h(FirebaseAuth firebaseAuth, c cVar, String str) {
        this.a = cVar;
        this.b = str;
        Objects.requireNonNull(firebaseAuth);
        this.c = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<xdi> task) {
        String strZzd;
        String strZzb;
        String strZzc;
        if (task.isSuccessful()) {
            strZzd = task.getResult().zzd();
            strZzb = task.getResult().zzb();
            strZzc = task.getResult().zzc();
        } else {
            Exception exception = task.getException();
            String str = "Error while validating application identity: ";
            if (exception != null) {
                str = "Error while validating application identity: " + exception.getMessage();
            }
            Log.e("FirebaseAuth", str);
            if (exception != null && gbi.zza(exception)) {
                FirebaseAuth.zza((pm5) exception, this.a, this.b);
                return;
            }
            Log.e("FirebaseAuth", "Proceeding without any application identifier.");
            strZzc = null;
            strZzd = null;
            strZzb = null;
        }
        long jLongValue = this.a.zzg().longValue();
        PhoneAuthProvider.a aVarZza = this.c.zza(this.a.zzh(), this.a.zze());
        if (TextUtils.isEmpty(strZzd)) {
            aVarZza = this.c.c(this.a, aVarZza, task.getResult());
        }
        PhoneAuthProvider.a aVar = aVarZza;
        zzam zzamVar = (zzam) Preconditions.checkNotNull(this.a.zzc());
        if (zzac.zzc(strZzc) && this.c.zzb() != null && this.c.zzb().zza("PHONE_PROVIDER")) {
            strZzc = "NO_RECAPTCHA";
        }
        String str2 = strZzc;
        if (zzamVar.zzd()) {
            this.c.e.zza(zzamVar, (String) Preconditions.checkNotNull(this.a.zzh()), this.c.i, jLongValue, this.a.zzd() != null, this.a.zzk(), strZzd, strZzb, str2, this.c.i(), aVar, this.a.zzi(), this.a.zza());
        } else {
            this.c.e.zza(zzamVar, (PhoneMultiFactorInfo) Preconditions.checkNotNull(this.a.zzf()), this.c.i, jLongValue, this.a.zzd() != null, this.a.zzk(), strZzd, strZzb, str2, this.c.i(), aVar, this.a.zzi(), this.a.zza());
        }
    }
}
