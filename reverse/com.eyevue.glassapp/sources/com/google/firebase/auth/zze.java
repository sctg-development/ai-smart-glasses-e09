package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import defpackage.l1b;
import defpackage.vci;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DefaultOAuthCredentialCreator")
public final class zze extends OAuthCredential {
    public static final Parcelable.Creator<zze> CREATOR = new vci();

    @SafeParcelable.Field(getter = "getProvider", id = 1)
    public final String a;

    @l1b
    @SafeParcelable.Field(getter = "getIdToken", id = 2)
    public final String b;

    @l1b
    @SafeParcelable.Field(getter = "getAccessToken", id = 3)
    public final String c;

    @l1b
    @SafeParcelable.Field(getter = "getWebSignInCredential", id = 4)
    public final zzajb d;

    @l1b
    @SafeParcelable.Field(getter = "getPendingToken", id = 5)
    public final String e;

    @l1b
    @SafeParcelable.Field(getter = "getSecret", id = 6)
    public final String f;

    @l1b
    @SafeParcelable.Field(getter = "getRawNonce", id = 7)
    public final String m;

    @SafeParcelable.Constructor
    public zze(@SafeParcelable.Param(id = 1) @l1b String str, @SafeParcelable.Param(id = 2) @l1b String str2, @SafeParcelable.Param(id = 3) @l1b String str3, @SafeParcelable.Param(id = 4) @l1b zzajb zzajbVar, @SafeParcelable.Param(id = 5) @l1b String str4, @SafeParcelable.Param(id = 6) @l1b String str5, @SafeParcelable.Param(id = 7) @l1b String str6) {
        this.a = zzac.zzb(str);
        this.b = str2;
        this.c = str3;
        this.d = zzajbVar;
        this.e = str4;
        this.f = str5;
        this.m = str6;
    }

    public static zze b(String str, @l1b String str2, @l1b String str3, @l1b String str4) {
        Preconditions.checkNotEmpty(str, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        return new zze(str, str2, str3, null, null, null, str4);
    }

    @Override // com.google.firebase.auth.OAuthCredential
    @l1b
    public final String getAccessToken() {
        return this.c;
    }

    @Override // com.google.firebase.auth.OAuthCredential
    @l1b
    public final String getIdToken() {
        return this.b;
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final String getProvider() {
        return this.a;
    }

    @Override // com.google.firebase.auth.OAuthCredential
    @l1b
    public final String getSecret() {
        return this.f;
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final String getSignInMethod() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getProvider(), false);
        SafeParcelWriter.writeString(parcel, 2, getIdToken(), false);
        SafeParcelWriter.writeString(parcel, 3, getAccessToken(), false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.d, i, false);
        SafeParcelWriter.writeString(parcel, 5, this.e, false);
        SafeParcelWriter.writeString(parcel, 6, getSecret(), false);
        SafeParcelWriter.writeString(parcel, 7, this.m, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential zza() {
        return new zze(this.a, this.b, this.c, this.d, this.e, this.f, this.m);
    }

    public static zze zza(zzajb zzajbVar) {
        Preconditions.checkNotNull(zzajbVar, "Must specify a non-null webSignInCredential");
        return new zze(null, null, null, zzajbVar, null, null, null);
    }

    public static zze zza(String str, String str2, String str3) {
        return zza(str, str2, str3, null, null);
    }

    public static zze zza(String str, String str2, String str3, @l1b String str4, @l1b String str5) {
        Preconditions.checkNotEmpty(str, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        return new zze(str, str2, str3, null, str4, str5, null);
    }

    public static zzajb zza(zze zzeVar, @l1b String str) {
        Preconditions.checkNotNull(zzeVar);
        zzajb zzajbVar = zzeVar.d;
        return zzajbVar != null ? zzajbVar : new zzajb(zzeVar.getIdToken(), zzeVar.getAccessToken(), zzeVar.getProvider(), null, zzeVar.getSecret(), null, str, zzeVar.e, zzeVar.m);
    }
}
