package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import defpackage.dai;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "GithubAuthCredentialCreator")
public class GithubAuthCredential extends AuthCredential {

    @kya
    public static final Parcelable.Creator<GithubAuthCredential> CREATOR = new dai();

    @SafeParcelable.Field(getter = "getToken", id = 1)
    public String a;

    @SafeParcelable.Constructor
    public GithubAuthCredential(@SafeParcelable.Param(id = 1) String str) {
        this.a = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "github.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return "github.com";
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
        return new GithubAuthCredential(this.a);
    }

    public static zzajb zza(@kya GithubAuthCredential githubAuthCredential, @l1b String str) {
        Preconditions.checkNotNull(githubAuthCredential);
        return new zzajb(null, githubAuthCredential.a, githubAuthCredential.getProvider(), null, null, null, str, null, null);
    }
}
