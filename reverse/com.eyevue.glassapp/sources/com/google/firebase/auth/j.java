package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import defpackage.pm5;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends PhoneAuthProvider.a {
    public final /* synthetic */ PhoneAuthProvider.a a;
    public final /* synthetic */ FirebaseAuth b;

    public j(FirebaseAuth firebaseAuth, PhoneAuthProvider.a aVar) {
        this.a = aVar;
        Objects.requireNonNull(firebaseAuth);
        this.b = firebaseAuth;
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onCodeAutoRetrievalTimeOut(String str) {
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onCodeSent(String str, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
        this.a.onVerificationCompleted(PhoneAuthProvider.getCredential(str, (String) Preconditions.checkNotNull(this.b.g.zzb())));
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
        this.a.onVerificationCompleted(phoneAuthCredential);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.a
    public final void onVerificationFailed(pm5 pm5Var) {
        this.a.onVerificationFailed(pm5Var);
    }
}
