package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.zze;
import defpackage.l1b;
import defpackage.rbi;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaas {

    @SafeParcelable.Field(getter = "getMfaPendingCredential", id = 1)
    private String zza;

    @SafeParcelable.Field(getter = "getMfaInfoList", id = 2)
    private List<zzahy> zzb;

    @l1b
    @SafeParcelable.Field(getter = "getDefaultOAuthCredential", id = 3)
    private zze zzc;

    @SafeParcelable.Constructor
    public zzaas(String str, List<zzahy> list, @l1b zze zzeVar) {
        this.zza = str;
        this.zzb = list;
        this.zzc = zzeVar;
    }

    @l1b
    public final zze zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zza;
    }

    public final List<MultiFactorInfo> zzc() {
        return rbi.zza(this.zzb);
    }
}
