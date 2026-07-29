package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "SignInCredentialCreator")
public final class SignInCredential extends AbstractSafeParcelable {

    @kya
    public static final Parcelable.Creator<SignInCredential> CREATOR = new zbt();

    @SafeParcelable.Field(getter = "getId", id = 1)
    private final String zba;

    @l1b
    @SafeParcelable.Field(getter = "getDisplayName", id = 2)
    private final String zbb;

    @l1b
    @SafeParcelable.Field(getter = "getGivenName", id = 3)
    private final String zbc;

    @l1b
    @SafeParcelable.Field(getter = "getFamilyName", id = 4)
    private final String zbd;

    @l1b
    @SafeParcelable.Field(getter = "getProfilePictureUri", id = 5)
    private final Uri zbe;

    @l1b
    @SafeParcelable.Field(getter = "getPassword", id = 6)
    private final String zbf;

    @l1b
    @SafeParcelable.Field(getter = "getGoogleIdToken", id = 7)
    private final String zbg;

    @l1b
    @SafeParcelable.Field(getter = "getPhoneNumber", id = 8)
    private final String zbh;

    @l1b
    @SafeParcelable.Field(getter = "getPublicKeyCredential", id = 9)
    private final PublicKeyCredential zbi;

    @SafeParcelable.Constructor
    public SignInCredential(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) @l1b String str2, @SafeParcelable.Param(id = 3) @l1b String str3, @SafeParcelable.Param(id = 4) @l1b String str4, @SafeParcelable.Param(id = 5) @l1b Uri uri, @SafeParcelable.Param(id = 6) @l1b String str5, @SafeParcelable.Param(id = 7) @l1b String str6, @SafeParcelable.Param(id = 8) @l1b String str7, @SafeParcelable.Param(id = 9) @l1b PublicKeyCredential publicKeyCredential) {
        this.zba = Preconditions.checkNotEmpty(str);
        this.zbb = str2;
        this.zbc = str3;
        this.zbd = str4;
        this.zbe = uri;
        this.zbf = str5;
        this.zbg = str6;
        this.zbh = str7;
        this.zbi = publicKeyCredential;
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return Objects.equal(this.zba, signInCredential.zba) && Objects.equal(this.zbb, signInCredential.zbb) && Objects.equal(this.zbc, signInCredential.zbc) && Objects.equal(this.zbd, signInCredential.zbd) && Objects.equal(this.zbe, signInCredential.zbe) && Objects.equal(this.zbf, signInCredential.zbf) && Objects.equal(this.zbg, signInCredential.zbg) && Objects.equal(this.zbh, signInCredential.zbh) && Objects.equal(this.zbi, signInCredential.zbi);
    }

    @l1b
    public String getDisplayName() {
        return this.zbb;
    }

    @l1b
    public String getFamilyName() {
        return this.zbd;
    }

    @l1b
    public String getGivenName() {
        return this.zbc;
    }

    @l1b
    public String getGoogleIdToken() {
        return this.zbg;
    }

    @kya
    public String getId() {
        return this.zba;
    }

    @l1b
    public String getPassword() {
        return this.zbf;
    }

    @l1b
    @Deprecated
    public String getPhoneNumber() {
        return this.zbh;
    }

    @l1b
    public Uri getProfilePictureUri() {
        return this.zbe;
    }

    @l1b
    public PublicKeyCredential getPublicKeyCredential() {
        return this.zbi;
    }

    public int hashCode() {
        return Objects.hashCode(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, this.zbh, this.zbi);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getId(), false);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeString(parcel, 3, getGivenName(), false);
        SafeParcelWriter.writeString(parcel, 4, getFamilyName(), false);
        SafeParcelWriter.writeParcelable(parcel, 5, getProfilePictureUri(), i, false);
        SafeParcelWriter.writeString(parcel, 6, getPassword(), false);
        SafeParcelWriter.writeString(parcel, 7, getGoogleIdToken(), false);
        SafeParcelWriter.writeString(parcel, 8, getPhoneNumber(), false);
        SafeParcelWriter.writeParcelable(parcel, 9, getPublicKeyCredential(), i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
