package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.AdditionalUserInfo;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.zze;
import defpackage.kya;
import defpackage.l1b;
import defpackage.xei;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DefaultAuthResultCreator")
public final class zzz implements AuthResult {
    public static final Parcelable.Creator<zzz> CREATOR = new xei();

    @kya
    @SafeParcelable.Field(getter = "getUser", id = 1)
    public zzaf a;

    @l1b
    @SafeParcelable.Field(getter = "getAdditionalUserInfo", id = 2)
    public zzx b;

    @l1b
    @SafeParcelable.Field(getter = "getOAuthCredential", id = 3)
    public zze c;

    public zzz(zzaf zzafVar) {
        zzaf zzafVar2 = (zzaf) Preconditions.checkNotNull(zzafVar);
        this.a = zzafVar2;
        List<zzab> listZzj = zzafVar2.zzj();
        this.b = null;
        for (int i = 0; i < listZzj.size(); i++) {
            if (!TextUtils.isEmpty(listZzj.get(i).zza())) {
                this.b = new zzx(listZzj.get(i).getProviderId(), listZzj.get(i).zza(), zzafVar.zzk());
            }
        }
        if (this.b == null) {
            this.b = new zzx(zzafVar.zzk());
        }
        this.c = zzafVar.zzh();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.firebase.auth.AuthResult
    @l1b
    public final AdditionalUserInfo getAdditionalUserInfo() {
        return this.b;
    }

    @Override // com.google.firebase.auth.AuthResult
    @l1b
    public final AuthCredential getCredential() {
        return this.c;
    }

    @Override // com.google.firebase.auth.AuthResult
    @l1b
    public final FirebaseUser getUser() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, getUser(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, getAdditionalUserInfo(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.c, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzz(@SafeParcelable.Param(id = 1) @kya zzaf zzafVar, @SafeParcelable.Param(id = 2) @l1b zzx zzxVar, @SafeParcelable.Param(id = 3) @l1b zze zzeVar) {
        this.a = zzafVar;
        this.b = zzxVar;
        this.c = zzeVar;
    }
}
