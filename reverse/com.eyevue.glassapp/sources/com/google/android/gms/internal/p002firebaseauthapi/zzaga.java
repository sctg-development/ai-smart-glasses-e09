package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import defpackage.kya;
import defpackage.pm5;

/* JADX INFO: loaded from: classes4.dex */
final class zzaga extends PhoneAuthProvider.a {
    private final /* synthetic */ PhoneAuthProvider.a zza;
    private final /* synthetic */ String zzb;

    public zzaga(PhoneAuthProvider.a aVar, String str) {
        this.zza = aVar;
        this.zzb = str;
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onCodeAutoRetrievalTimeOut(@kya String str) {
        zzagb.zza.remove(this.zzb);
        this.zza.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onCodeSent(@kya String str, @kya PhoneAuthProvider.ForceResendingToken forceResendingToken) {
        this.zza.onCodeSent(str, forceResendingToken);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onVerificationCompleted(@kya PhoneAuthCredential phoneAuthCredential) {
        zzagb.zza.remove(this.zzb);
        this.zza.onVerificationCompleted(phoneAuthCredential);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onVerificationFailed(@kya pm5 pm5Var) {
        zzagb.zza.remove(this.zzb);
        this.zza.onVerificationFailed(pm5Var);
    }
}
