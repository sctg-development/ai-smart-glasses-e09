package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.auth.AdditionalUserInfo;
import defpackage.l1b;
import defpackage.pbi;
import defpackage.uei;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DefaultAdditionalUserInfoCreator")
public final class zzx implements AdditionalUserInfo {
    public static final Parcelable.Creator<zzx> CREATOR = new uei();

    @SafeParcelable.Field(getter = "getProviderId", id = 1)
    public final String a;

    @SafeParcelable.Field(getter = "getRawUserInfo", id = 2)
    public final String b;
    public Map<String, Object> c;

    @SafeParcelable.Field(getter = "isNewUser", id = 3)
    public boolean d;

    public zzx(boolean z) {
        this.d = z;
        this.b = null;
        this.a = null;
        this.c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.firebase.auth.AdditionalUserInfo
    @l1b
    public final Map<String, Object> getProfile() {
        return this.c;
    }

    @Override // com.google.firebase.auth.AdditionalUserInfo
    @l1b
    public final String getProviderId() {
        return this.a;
    }

    @Override // com.google.firebase.auth.AdditionalUserInfo
    @l1b
    public final String getUsername() {
        if ("github.com".equals(this.a)) {
            return (String) this.c.get(FirebaseAnalytics.c.m);
        }
        if ("twitter.com".equals(this.a)) {
            return (String) this.c.get(FirebaseAnalytics.d.p0);
        }
        return null;
    }

    @Override // com.google.firebase.auth.AdditionalUserInfo
    public final boolean isNewUser() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getProviderId(), false);
        SafeParcelWriter.writeString(parcel, 2, this.b, false);
        SafeParcelWriter.writeBoolean(parcel, 3, isNewUser());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzx(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) boolean z) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        this.a = str;
        this.b = str2;
        this.c = pbi.zzb(str2);
        this.d = z;
    }
}
