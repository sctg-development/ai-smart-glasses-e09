package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.eq4;
import defpackage.hdi;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s8;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "EmailAuthCredentialCreator")
public class EmailAuthCredential extends AuthCredential {

    @kya
    public static final Parcelable.Creator<EmailAuthCredential> CREATOR = new hdi();

    @SafeParcelable.Field(getter = "getEmail", id = 1)
    public String a;

    @l1b
    @SafeParcelable.Field(getter = "getPassword", id = 2)
    public String b;

    @l1b
    @SafeParcelable.Field(getter = "getSignInLink", id = 3)
    public final String c;

    @l1b
    @SafeParcelable.Field(getter = "getCachedState", id = 4)
    public String d;

    @SafeParcelable.Field(getter = "isForLinking", id = 5)
    public boolean e;

    public EmailAuthCredential(String str, String str2) {
        this(str, str2, null, null, false);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "password";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return !TextUtils.isEmpty(this.b) ? "password" : eq4.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.a, false);
        SafeParcelWriter.writeString(parcel, 2, this.b, false);
        SafeParcelWriter.writeString(parcel, 3, this.c, false);
        SafeParcelWriter.writeString(parcel, 4, this.d, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.e);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public final AuthCredential zza() {
        return new EmailAuthCredential(this.a, this.b, this.c, this.d, this.e);
    }

    @l1b
    public final String zzb() {
        return this.d;
    }

    @kya
    public final String zzc() {
        return this.a;
    }

    @l1b
    public final String zzd() {
        return this.b;
    }

    @l1b
    public final String zze() {
        return this.c;
    }

    public final boolean zzf() {
        return !TextUtils.isEmpty(this.c);
    }

    public final boolean zzg() {
        return this.e;
    }

    @SafeParcelable.Constructor
    public EmailAuthCredential(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) @l1b String str2, @SafeParcelable.Param(id = 3) @l1b String str3, @SafeParcelable.Param(id = 4) @l1b String str4, @SafeParcelable.Param(id = 5) boolean z) {
        this.a = Preconditions.checkNotEmpty(str);
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    @kya
    public final EmailAuthCredential zza(@kya FirebaseUser firebaseUser) {
        this.d = firebaseUser.zze();
        this.e = true;
        return this;
    }

    public static boolean zza(@kya String str) {
        s8 link;
        return (TextUtils.isEmpty(str) || (link = s8.parseLink(str)) == null || link.getOperation() != 4) ? false : true;
    }
}
