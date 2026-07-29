package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import defpackage.kya;
import defpackage.l1b;
import defpackage.uai;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "TwitterAuthCredentialCreator")
public class TwitterAuthCredential extends AuthCredential {

    @kya
    public static final Parcelable.Creator<TwitterAuthCredential> CREATOR = new uai();

    @SafeParcelable.Field(getter = "getToken", id = 1)
    public String a;

    @SafeParcelable.Field(getter = "getSecret", id = 2)
    public String b;

    @SafeParcelable.Constructor
    public TwitterAuthCredential(@SafeParcelable.Param(id = 1) @kya String str, @SafeParcelable.Param(id = 2) @kya String str2) {
        this.a = Preconditions.checkNotEmpty(str);
        this.b = Preconditions.checkNotEmpty(str2);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "twitter.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return "twitter.com";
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
        return new TwitterAuthCredential(this.a, this.b);
    }

    public static zzajb zza(@kya TwitterAuthCredential twitterAuthCredential, @l1b String str) {
        Preconditions.checkNotNull(twitterAuthCredential);
        return new zzajb(null, twitterAuthCredential.a, twitterAuthCredential.getProvider(), null, twitterAuthCredential.b, null, str, null, null);
    }
}
