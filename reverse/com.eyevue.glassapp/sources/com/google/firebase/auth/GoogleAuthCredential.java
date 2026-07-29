package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import defpackage.fai;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "GoogleAuthCredentialCreator")
public class GoogleAuthCredential extends AuthCredential {

    @kya
    public static final Parcelable.Creator<GoogleAuthCredential> CREATOR = new fai();

    @l1b
    @SafeParcelable.Field(getter = "getIdToken", id = 1)
    public final String a;

    @l1b
    @SafeParcelable.Field(getter = "getAccessToken", id = 2)
    public final String b;

    @SafeParcelable.Constructor
    public GoogleAuthCredential(@SafeParcelable.Param(id = 1) @l1b String str, @SafeParcelable.Param(id = 2) @l1b String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("idToken cannot be empty");
        }
        if (str2 != null && str2.length() == 0) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        this.a = str;
        this.b = str2;
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "google.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return "google.com";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.a, false);
        SafeParcelWriter.writeString(parcel, 2, this.b, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public final AuthCredential zza() {
        return new GoogleAuthCredential(this.a, this.b);
    }

    public static zzajb zza(@kya GoogleAuthCredential googleAuthCredential, @l1b String str) {
        Preconditions.checkNotNull(googleAuthCredential);
        return new zzajb(googleAuthCredential.a, googleAuthCredential.b, googleAuthCredential.getProvider(), null, null, null, str, null, null);
    }
}
