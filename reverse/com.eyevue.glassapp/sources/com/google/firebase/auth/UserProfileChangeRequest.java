package com.google.firebase.auth;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.kya;
import defpackage.l1b;
import defpackage.wai;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "UserProfileChangeRequestCreator")
@SafeParcelable.Reserved({1})
public class UserProfileChangeRequest extends AbstractSafeParcelable {

    @kya
    public static final Parcelable.Creator<UserProfileChangeRequest> CREATOR = new wai();

    @l1b
    @SafeParcelable.Field(getter = "getDisplayName", id = 2)
    public String a;

    @l1b
    @SafeParcelable.Field(getter = "getPhotoUrl", id = 3)
    public String b;

    @SafeParcelable.Field(getter = "shouldRemoveDisplayName", id = 4)
    public boolean c;

    @SafeParcelable.Field(getter = "shouldRemovePhotoUri", id = 5)
    public boolean d;

    @l1b
    public Uri e;

    public static class a {

        @l1b
        public String a;

        @l1b
        public Uri b;
        public boolean c;
        public boolean d;

        @kya
        public UserProfileChangeRequest build() {
            String str = this.a;
            Uri uri = this.b;
            return new UserProfileChangeRequest(str, uri == null ? null : uri.toString(), this.c, this.d);
        }

        @KeepForSdk
        @l1b
        public String getDisplayName() {
            return this.a;
        }

        @KeepForSdk
        @l1b
        public Uri getPhotoUri() {
            return this.b;
        }

        @kya
        public a setDisplayName(@l1b String str) {
            if (str == null) {
                this.c = true;
            } else {
                this.a = str;
            }
            return this;
        }

        @kya
        public a setPhotoUri(@l1b Uri uri) {
            if (uri == null) {
                this.d = true;
            } else {
                this.b = uri;
            }
            return this;
        }
    }

    @SafeParcelable.Constructor
    public UserProfileChangeRequest(@SafeParcelable.Param(id = 2) @l1b String str, @SafeParcelable.Param(id = 3) @l1b String str2, @SafeParcelable.Param(id = 4) boolean z, @SafeParcelable.Param(id = 5) boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = TextUtils.isEmpty(str2) ? null : Uri.parse(str2);
    }

    @l1b
    public String getDisplayName() {
        return this.a;
    }

    @l1b
    public Uri getPhotoUri() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeString(parcel, 3, this.b, false);
        SafeParcelWriter.writeBoolean(parcel, 4, this.c);
        SafeParcelWriter.writeBoolean(parcel, 5, this.d);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @l1b
    public final String zza() {
        return this.b;
    }

    public final boolean zzb() {
        return this.c;
    }

    public final boolean zzc() {
        return this.d;
    }
}
