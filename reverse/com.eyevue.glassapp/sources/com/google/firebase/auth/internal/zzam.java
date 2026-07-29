package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorInfo;
import defpackage.l1b;
import defpackage.lai;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DefaultMultiFactorSessionCreator")
public final class zzam extends MultiFactorSession {
    public static final Parcelable.Creator<zzam> CREATOR = new lai();

    @l1b
    @SafeParcelable.Field(getter = "getIdToken", id = 1)
    public String a;

    @l1b
    @SafeParcelable.Field(getter = "getPendingCredential", id = 2)
    public String b;

    @l1b
    @SafeParcelable.Field(getter = "getPhoneMultiFactorInfoList", id = 3)
    public List<PhoneMultiFactorInfo> c;

    @l1b
    @SafeParcelable.Field(getter = "getTotpMultiFactorInfoList", id = 4)
    public List<TotpMultiFactorInfo> d;

    @l1b
    @SafeParcelable.Field(getter = "getFirebaseUser", id = 5)
    public zzaf e;

    private zzam() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.a, false);
        SafeParcelWriter.writeString(parcel, 2, this.b, false);
        SafeParcelWriter.writeTypedList(parcel, 3, this.c, false);
        SafeParcelWriter.writeTypedList(parcel, 4, this.d, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.e, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final zzaf zza() {
        return this.e;
    }

    @l1b
    public final String zzb() {
        return this.a;
    }

    @l1b
    public final String zzc() {
        return this.b;
    }

    public final boolean zzd() {
        return this.a != null;
    }

    @SafeParcelable.Constructor
    public zzam(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) List<PhoneMultiFactorInfo> list, @SafeParcelable.Param(id = 4) List<TotpMultiFactorInfo> list2, @SafeParcelable.Param(id = 5) zzaf zzafVar) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = list2;
        this.e = zzafVar;
    }

    public static zzam zza(@l1b String str, @l1b zzaf zzafVar) {
        Preconditions.checkNotEmpty(str);
        zzam zzamVar = new zzam();
        zzamVar.a = str;
        zzamVar.e = zzafVar;
        return zzamVar;
    }

    public static zzam zza(List<MultiFactorInfo> list, String str) {
        Preconditions.checkNotNull(list);
        Preconditions.checkNotEmpty(str);
        zzam zzamVar = new zzam();
        zzamVar.c = new ArrayList();
        zzamVar.d = new ArrayList();
        for (MultiFactorInfo multiFactorInfo : list) {
            if (multiFactorInfo instanceof PhoneMultiFactorInfo) {
                zzamVar.c.add((PhoneMultiFactorInfo) multiFactorInfo);
            } else if (multiFactorInfo instanceof TotpMultiFactorInfo) {
                zzamVar.d.add((TotpMultiFactorInfo) multiFactorInfo);
            } else {
                throw new IllegalArgumentException("MultiFactorInfo must be either PhoneMultiFactorInfo or TotpMultiFactorInfo. The factorId of this MultiFactorInfo: " + multiFactorInfo.getFactorId());
            }
        }
        zzamVar.b = str;
        return zzamVar;
    }
}
