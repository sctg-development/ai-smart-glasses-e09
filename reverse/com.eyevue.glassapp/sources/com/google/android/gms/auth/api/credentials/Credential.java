package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.kya;
import defpackage.l1b;
import defpackage.tya;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "CredentialCreator")
@SafeParcelable.Reserved({1000, 1001, 1002})
@Deprecated
public class Credential extends AbstractSafeParcelable implements ReflectedParcelable {

    @kya
    public static final Parcelable.Creator<Credential> CREATOR = new zba();

    @kya
    public static final String EXTRA_KEY = "com.google.android.gms.credentials.Credential";

    @tya
    @SafeParcelable.Field(getter = "getId", id = 1)
    private final String zba;

    @l1b
    @SafeParcelable.Field(getter = "getName", id = 2)
    private final String zbb;

    @l1b
    @SafeParcelable.Field(getter = "getProfilePictureUri", id = 3)
    private final Uri zbc;

    @tya
    @SafeParcelable.Field(getter = "getIdTokens", id = 4)
    private final List zbd;

    @l1b
    @SafeParcelable.Field(getter = "getPassword", id = 5)
    private final String zbe;

    @l1b
    @SafeParcelable.Field(getter = "getAccountType", id = 6)
    private final String zbf;

    @l1b
    @SafeParcelable.Field(getter = "getGivenName", id = 9)
    private final String zbg;

    @l1b
    @SafeParcelable.Field(getter = "getFamilyName", id = 10)
    private final String zbh;

    @Deprecated
    public static class Builder {
        private final String zba;

        @l1b
        private String zbb;

        @l1b
        private Uri zbc;
        private List zbd;

        @l1b
        private String zbe;

        @l1b
        private String zbf;

        @l1b
        private String zbg;

        @l1b
        private String zbh;

        public Builder(@kya String str) {
            this.zba = str;
        }

        @kya
        public Credential build() {
            return new Credential(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, this.zbh);
        }

        @kya
        public Builder setAccountType(@kya String str) {
            this.zbf = str;
            return this;
        }

        @kya
        public Builder setName(@kya String str) {
            this.zbb = str;
            return this;
        }

        @kya
        public Builder setPassword(@l1b String str) {
            this.zbe = str;
            return this;
        }

        @kya
        public Builder setProfilePictureUri(@kya Uri uri) {
            this.zbc = uri;
            return this;
        }

        public Builder(@kya Credential credential) {
            this.zba = credential.zba;
            this.zbb = credential.zbb;
            this.zbc = credential.zbc;
            this.zbd = credential.zbd;
            this.zbe = credential.zbe;
            this.zbf = credential.zbf;
            this.zbg = credential.zbg;
            this.zbh = credential.zbh;
        }
    }

    @SafeParcelable.Constructor
    public Credential(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) @l1b String str2, @SafeParcelable.Param(id = 3) @l1b Uri uri, @SafeParcelable.Param(id = 4) List list, @SafeParcelable.Param(id = 5) @l1b String str3, @SafeParcelable.Param(id = 6) @l1b String str4, @SafeParcelable.Param(id = 9) @l1b String str5, @SafeParcelable.Param(id = 10) @l1b String str6) {
        Boolean boolValueOf;
        String strTrim = ((String) Preconditions.checkNotNull(str, "credential identifier cannot be null")).trim();
        Preconditions.checkNotEmpty(strTrim, "credential identifier cannot be empty");
        if (str3 != null && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password must not be empty if set");
        }
        if (str4 != null) {
            if (TextUtils.isEmpty(str4)) {
                boolValueOf = Boolean.FALSE;
            } else {
                Uri uri2 = Uri.parse(str4);
                if (!uri2.isAbsolute() || !uri2.isHierarchical() || TextUtils.isEmpty(uri2.getScheme()) || TextUtils.isEmpty(uri2.getAuthority())) {
                    boolValueOf = Boolean.FALSE;
                } else {
                    boolean z = true;
                    if (!"http".equalsIgnoreCase(uri2.getScheme()) && !"https".equalsIgnoreCase(uri2.getScheme())) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            if (!boolValueOf.booleanValue()) {
                throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
            }
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
        }
        if (str2 != null && TextUtils.isEmpty(str2.trim())) {
            str2 = null;
        }
        this.zbb = str2;
        this.zbc = uri;
        this.zbd = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.zba = strTrim;
        this.zbe = str3;
        this.zbf = str4;
        this.zbg = str5;
        this.zbh = str6;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) obj;
        return TextUtils.equals(this.zba, credential.zba) && TextUtils.equals(this.zbb, credential.zbb) && Objects.equal(this.zbc, credential.zbc) && TextUtils.equals(this.zbe, credential.zbe) && TextUtils.equals(this.zbf, credential.zbf);
    }

    @l1b
    public String getAccountType() {
        return this.zbf;
    }

    @l1b
    public String getFamilyName() {
        return this.zbh;
    }

    @l1b
    public String getGivenName() {
        return this.zbg;
    }

    @tya
    public String getId() {
        return this.zba;
    }

    @tya
    public List<IdToken> getIdTokens() {
        return this.zbd;
    }

    @l1b
    public String getName() {
        return this.zbb;
    }

    @l1b
    public String getPassword() {
        return this.zbe;
    }

    @l1b
    public Uri getProfilePictureUri() {
        return this.zbc;
    }

    public int hashCode() {
        return Objects.hashCode(this.zba, this.zbb, this.zbc, this.zbe, this.zbf);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getId(), false);
        SafeParcelWriter.writeString(parcel, 2, getName(), false);
        SafeParcelWriter.writeParcelable(parcel, 3, getProfilePictureUri(), i, false);
        SafeParcelWriter.writeTypedList(parcel, 4, getIdTokens(), false);
        SafeParcelWriter.writeString(parcel, 5, getPassword(), false);
        SafeParcelWriter.writeString(parcel, 6, getAccountType(), false);
        SafeParcelWriter.writeString(parcel, 9, getGivenName(), false);
        SafeParcelWriter.writeString(parcel, 10, getFamilyName(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
