package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qai;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "PlayGamesAuthCredentialCreator")
public class PlayGamesAuthCredential extends AuthCredential {

    @kya
    public static final Parcelable.Creator<PlayGamesAuthCredential> CREATOR = new qai();

    @SafeParcelable.Field(getter = "getServerAuthCode", id = 1)
    public final String a;

    @SafeParcelable.Constructor
    public PlayGamesAuthCredential(@SafeParcelable.Param(id = 1) @kya String str) {
        this.a = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "playgames.google.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return "playgames.google.com";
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
        return new PlayGamesAuthCredential(this.a);
    }

    public static zzajb zza(@kya PlayGamesAuthCredential playGamesAuthCredential, @l1b String str) {
        Preconditions.checkNotNull(playGamesAuthCredential);
        return new zzajb(null, null, playGamesAuthCredential.getProvider(), null, null, playGamesAuthCredential.a, str, null, null);
    }
}
