package com.google.firebase.auth;

import android.app.Activity;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.logging.Logger;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.pm5;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class PhoneAuthProvider {

    @kya
    public static final String b = "phone";

    @kya
    public static final String c = "phone";
    public final FirebaseAuth a;

    @SafeParcelable.Class(creator = "DefaultForceResendingTokenCreator")
    public static class ForceResendingToken extends AbstractSafeParcelable {

        @kya
        public static final Parcelable.Creator<ForceResendingToken> CREATOR = new f();

        @SafeParcelable.Constructor
        public ForceResendingToken() {
        }

        @kya
        public static ForceResendingToken zza() {
            return new ForceResendingToken();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            SafeParcelWriter.finishObjectHeader(parcel, SafeParcelWriter.beginObjectHeader(parcel));
        }
    }

    public static abstract class a {
        private static final Logger zza = new Logger("PhoneAuthProvider", new String[0]);

        public void onCodeAutoRetrievalTimeOut(@kya String str) {
            zza.i("Sms auto retrieval timed-out.", new Object[0]);
        }

        public void onCodeSent(@kya String str, @kya ForceResendingToken forceResendingToken) {
        }

        public abstract void onVerificationCompleted(@kya PhoneAuthCredential phoneAuthCredential);

        public abstract void onVerificationFailed(@kya pm5 pm5Var);
    }

    private PhoneAuthProvider(FirebaseAuth firebaseAuth) {
        this.a = firebaseAuth;
    }

    @kya
    public static PhoneAuthCredential getCredential(@kya String str, @kya String str2) {
        return PhoneAuthCredential.zza(str, str2);
    }

    @kya
    @Deprecated
    public static PhoneAuthProvider getInstance() {
        return new PhoneAuthProvider(FirebaseAuth.getInstance(jl5.getInstance()));
    }

    public static void verifyPhoneNumber(@kya c cVar) {
        Preconditions.checkNotNull(cVar);
        FirebaseAuth.zza(cVar);
    }

    @kya
    @Deprecated
    public static PhoneAuthProvider getInstance(@kya FirebaseAuth firebaseAuth) {
        return new PhoneAuthProvider(firebaseAuth);
    }

    @Deprecated
    public void verifyPhoneNumber(@kya String str, long j, @kya TimeUnit timeUnit, @kya Activity activity, @kya a aVar) {
        verifyPhoneNumber(c.newBuilder(this.a).setPhoneNumber(str).setTimeout(Long.valueOf(j), timeUnit).setActivity(activity).setCallbacks(aVar).build());
    }

    @Deprecated
    public void verifyPhoneNumber(@kya String str, long j, @kya TimeUnit timeUnit, @kya Activity activity, @kya a aVar, @l1b ForceResendingToken forceResendingToken) {
        c.a callbacks = c.newBuilder(this.a).setPhoneNumber(str).setTimeout(Long.valueOf(j), timeUnit).setActivity(activity).setCallbacks(aVar);
        if (forceResendingToken != null) {
            callbacks.setForceResendingToken(forceResendingToken);
        }
        verifyPhoneNumber(callbacks.build());
    }
}
