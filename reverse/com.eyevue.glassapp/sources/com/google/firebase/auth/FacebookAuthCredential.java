package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ldi;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "FacebookAuthCredentialCreator")
public class FacebookAuthCredential extends AuthCredential {

    @kya
    public static final Parcelable.Creator<FacebookAuthCredential> CREATOR = new ldi();

    @SafeParcelable.Field(getter = "getAccessToken", id = 1)
    public final String a;

    @SafeParcelable.Constructor
    public FacebookAuthCredential(@SafeParcelable.Param(id = 1) String str) {
        this.a = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "facebook.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return "facebook.com";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.a, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public final AuthCredential zza() {
        return new FacebookAuthCredential(this.a);
    }

    @kya
    public static zzajb zza(@kya FacebookAuthCredential facebookAuthCredential, @l1b String str) {
        Preconditions.checkNotNull(facebookAuthCredential);
        return new zzajb(null, facebookAuthCredential.a, facebookAuthCredential.getProvider(), null, null, null, str, null, null);
    }
}
