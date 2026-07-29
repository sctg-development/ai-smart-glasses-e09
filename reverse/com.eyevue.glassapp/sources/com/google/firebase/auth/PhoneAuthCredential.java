package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.kai;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "PhoneAuthCredentialCreator")
public class PhoneAuthCredential extends AuthCredential implements Cloneable {

    @kya
    public static final Parcelable.Creator<PhoneAuthCredential> CREATOR = new kai();

    @l1b
    @SafeParcelable.Field(getter = "getSessionInfo", id = 1)
    public String a;

    @l1b
    @SafeParcelable.Field(getter = "getSmsCode", id = 2)
    public String b;

    @l1b
    @SafeParcelable.Field(getter = "getPhoneNumber", id = 4)
    public String c;

    @SafeParcelable.Field(getter = "getAutoCreate", id = 5)
    public boolean d;

    @l1b
    @SafeParcelable.Field(getter = "getTemporaryProof", id = 6)
    public String e;

    @SafeParcelable.Constructor
    public PhoneAuthCredential(@SafeParcelable.Param(id = 1) @l1b String str, @SafeParcelable.Param(id = 2) @l1b String str2, @SafeParcelable.Param(id = 4) @l1b String str3, @SafeParcelable.Param(id = 5) boolean z, @SafeParcelable.Param(id = 6) @l1b String str4) {
        Preconditions.checkArgument(((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) && (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4))) ? false : true, "Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
    }

    @kya
    public static PhoneAuthCredential zzb(@kya String str, @kya String str2) {
        return new PhoneAuthCredential(null, null, str, true, str2);
    }

    @kya
    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return new PhoneAuthCredential(this.a, getSmsCode(), this.c, this.d, this.e);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getProvider() {
        return "phone";
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public String getSignInMethod() {
        return "phone";
    }

    @l1b
    public String getSmsCode() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.a, false);
        SafeParcelWriter.writeString(parcel, 2, getSmsCode(), false);
        SafeParcelWriter.writeString(parcel, 4, this.c, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.d);
        SafeParcelWriter.writeString(parcel, 6, this.e, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.AuthCredential
    @kya
    public final AuthCredential zza() {
        return (PhoneAuthCredential) clone();
    }

    @l1b
    public final String zzc() {
        return this.a;
    }

    @l1b
    public final String zzd() {
        return this.e;
    }

    public final boolean zze() {
        return this.d;
    }

    @kya
    public static PhoneAuthCredential zza(@kya String str, @kya String str2) {
        return new PhoneAuthCredential(str, str2, null, true, null);
    }

    @l1b
    public final String zzb() {
        return this.c;
    }

    @kya
    public final PhoneAuthCredential zza(boolean z) {
        this.d = false;
        return this;
    }
}
