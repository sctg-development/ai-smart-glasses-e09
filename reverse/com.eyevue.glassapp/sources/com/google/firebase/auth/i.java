package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import defpackage.pm5;
import defpackage.xdi;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends PhoneAuthProvider.a {
    public final /* synthetic */ c a;
    public final /* synthetic */ xdi b;
    public final /* synthetic */ PhoneAuthProvider.a c;
    public final /* synthetic */ FirebaseAuth d;

    public i(FirebaseAuth firebaseAuth, c cVar, xdi xdiVar, PhoneAuthProvider.a aVar) {
        this.a = cVar;
        this.b = xdiVar;
        this.c = aVar;
        Objects.requireNonNull(firebaseAuth);
        this.d = firebaseAuth;
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onCodeAutoRetrievalTimeOut(String str) {
        this.c.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onCodeSent(String str, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
        this.c.onCodeSent(str, forceResendingToken);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
        this.c.onVerificationCompleted(phoneAuthCredential);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onVerificationFailed(pm5 pm5Var) {
        if (zzaen.zza(pm5Var)) {
            this.a.zza(true);
            new StringBuilder("Re-triggering phone verification with Recaptcha flow forced for phone number ").append(this.a.zzh());
            FirebaseAuth.zza(this.a);
            return;
        }
        if (TextUtils.isEmpty(this.b.zzc())) {
            String strZzh = this.a.zzh();
            String message = pm5Var.getMessage();
            StringBuilder sb = new StringBuilder("Invoking original failure callbacks after phone verification failure for ");
            sb.append(strZzh);
            sb.append(", error - ");
            sb.append(message);
            this.c.onVerificationFailed(pm5Var);
            return;
        }
        if (zzaen.zzb(pm5Var) && this.d.zzb().zza("PHONE_PROVIDER") && TextUtils.isEmpty(this.b.zzb())) {
            this.a.zzb(true);
            new StringBuilder("Re-triggering phone verification with non-reCAPTCHA Enterprise flow for phone number ").append(this.a.zzh());
            FirebaseAuth.zza(this.a);
            return;
        }
        String strZzh2 = this.a.zzh();
        String message2 = pm5Var.getMessage();
        StringBuilder sb2 = new StringBuilder("Invoking original failure callbacks after reCAPTCHA Enterprise + phone verification failure for ");
        sb2.append(strZzh2);
        sb2.append(", error - ");
        sb2.append(message2);
        this.c.onVerificationFailed(pm5Var);
    }
}
