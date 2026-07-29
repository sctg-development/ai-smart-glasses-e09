package com.google.firebase.auth.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.FirebaseUserMetadata;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.zzan;
import com.google.firebase.auth.zze;
import defpackage.am5;
import defpackage.b15;
import defpackage.cai;
import defpackage.j7h;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qbi;
import defpackage.t9i;
import defpackage.tla;
import defpackage.xs6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DefaultFirebaseUserCreator")
public final class zzaf extends FirebaseUser {
    public static final Parcelable.Creator<zzaf> CREATOR = new t9i();

    @SafeParcelable.Field(getter = "isAnonymous", id = 8)
    public Boolean C;

    @SafeParcelable.Field(getter = "getMetadata", id = 9)
    public zzah F;

    @SafeParcelable.Field(getter = "isNewUser", id = 10)
    public boolean H;

    @SafeParcelable.Field(getter = "getDefaultOAuthCredential", id = 11)
    public zze L;

    @SafeParcelable.Field(getter = "getMultiFactorInfoList", id = 12)
    public zzbj M;

    @SafeParcelable.Field(getter = "getEnrolledPasskeys", id = 13)
    public List<zzan> N;

    @SafeParcelable.Field(getter = "getCachedTokenState", id = 1)
    public zzahv a;

    @SafeParcelable.Field(getter = "getDefaultAuthUserInfo", id = 2)
    public zzab b;

    @SafeParcelable.Field(getter = "getFirebaseAppName", id = 3)
    public String c;

    @SafeParcelable.Field(getter = "getUserType", id = 4)
    public String d;

    @SafeParcelable.Field(getter = "getUserInfos", id = 5)
    public List<zzab> e;

    @SafeParcelable.Field(getter = "getProviders", id = 6)
    public List<String> f;

    @SafeParcelable.Field(getter = "getCurrentVersion", id = 7)
    public String m;

    public zzaf(jl5 jl5Var, List<? extends j7h> list) {
        Preconditions.checkNotNull(jl5Var);
        this.c = jl5Var.getName();
        this.d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.m = b15.Y4;
        zza(list);
    }

    @Override // com.google.firebase.auth.FirebaseUser, defpackage.j7h
    @l1b
    public final String getDisplayName() {
        return this.b.getDisplayName();
    }

    @Override // com.google.firebase.auth.FirebaseUser, defpackage.j7h
    @l1b
    public final String getEmail() {
        return this.b.getEmail();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final FirebaseUserMetadata getMetadata() {
        return this.F;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final /* synthetic */ tla getMultiFactor() {
        return new cai(this);
    }

    @Override // com.google.firebase.auth.FirebaseUser, defpackage.j7h
    @l1b
    public final String getPhoneNumber() {
        return this.b.getPhoneNumber();
    }

    @Override // com.google.firebase.auth.FirebaseUser, defpackage.j7h
    @l1b
    public final Uri getPhotoUrl() {
        return this.b.getPhotoUrl();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @kya
    public final List<? extends j7h> getProviderData() {
        return this.e;
    }

    @Override // com.google.firebase.auth.FirebaseUser, defpackage.j7h
    @kya
    public final String getProviderId() {
        return this.b.getProviderId();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @l1b
    public final String getTenantId() {
        Map map;
        zzahv zzahvVar = this.a;
        if (zzahvVar == null || zzahvVar.zzc() == null || (map = (Map) qbi.zza(this.a.zzc()).getClaims().get(am5.a)) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // com.google.firebase.auth.FirebaseUser, defpackage.j7h
    @kya
    public final String getUid() {
        return this.b.getUid();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final boolean isAnonymous() {
        xs6 xs6VarZza;
        Boolean bool = this.C;
        if (bool == null || bool.booleanValue()) {
            zzahv zzahvVar = this.a;
            String signInProvider = "";
            if (zzahvVar != null && (xs6VarZza = qbi.zza(zzahvVar.zzc())) != null) {
                signInProvider = xs6VarZza.getSignInProvider();
            }
            boolean z = true;
            if (getProviderData().size() > 1 || (signInProvider != null && signInProvider.equals("custom"))) {
                z = false;
            }
            this.C = Boolean.valueOf(z);
        }
        return this.C.booleanValue();
    }

    @Override // defpackage.j7h
    public final boolean isEmailVerified() {
        return this.b.isEmailVerified();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, zzc(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.b, i, false);
        SafeParcelWriter.writeString(parcel, 3, this.c, false);
        SafeParcelWriter.writeString(parcel, 4, this.d, false);
        SafeParcelWriter.writeTypedList(parcel, 5, this.e, false);
        SafeParcelWriter.writeStringList(parcel, 6, zzg(), false);
        SafeParcelWriter.writeString(parcel, 7, this.m, false);
        SafeParcelWriter.writeBooleanObject(parcel, 8, Boolean.valueOf(isAnonymous()), false);
        SafeParcelWriter.writeParcelable(parcel, 9, getMetadata(), i, false);
        SafeParcelWriter.writeBoolean(parcel, 10, this.H);
        SafeParcelWriter.writeParcelable(parcel, 11, this.L, i, false);
        SafeParcelWriter.writeParcelable(parcel, 12, this.M, i, false);
        SafeParcelWriter.writeTypedList(parcel, 13, zzf(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @kya
    public final jl5 zza() {
        return jl5.getInstance(this.c);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final /* synthetic */ FirebaseUser zzb() {
        this.C = Boolean.FALSE;
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @kya
    public final zzahv zzc() {
        return this.a;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @kya
    public final String zzd() {
        return zzc().zzc();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @kya
    public final String zze() {
        return this.a.zzf();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final List<zzan> zzf() {
        return this.N;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @l1b
    public final List<String> zzg() {
        return this.f;
    }

    @l1b
    public final zze zzh() {
        return this.L;
    }

    public final List<MultiFactorInfo> zzi() {
        zzbj zzbjVar = this.M;
        return zzbjVar != null ? zzbjVar.zza() : new ArrayList();
    }

    public final List<zzab> zzj() {
        return this.e;
    }

    public final boolean zzk() {
        return this.H;
    }

    public static FirebaseUser zza(jl5 jl5Var, FirebaseUser firebaseUser) {
        zzaf zzafVar = new zzaf(jl5Var, firebaseUser.getProviderData());
        if (firebaseUser instanceof zzaf) {
            zzaf zzafVar2 = (zzaf) firebaseUser;
            zzafVar.m = zzafVar2.m;
            zzafVar.d = zzafVar2.d;
            zzafVar.F = (zzah) zzafVar2.getMetadata();
        } else {
            zzafVar.F = null;
        }
        if (firebaseUser.zzc() != null) {
            zzafVar.zza(firebaseUser.zzc());
        }
        if (!firebaseUser.isAnonymous()) {
            zzafVar.zzb();
        }
        return zzafVar;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void zzb(List<zzan> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.N = list;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void zzc(List<MultiFactorInfo> list) {
        this.M = zzbj.zza(list);
    }

    @SafeParcelable.Constructor
    public zzaf(@SafeParcelable.Param(id = 1) zzahv zzahvVar, @SafeParcelable.Param(id = 2) zzab zzabVar, @SafeParcelable.Param(id = 3) String str, @SafeParcelable.Param(id = 4) String str2, @SafeParcelable.Param(id = 5) List<zzab> list, @SafeParcelable.Param(id = 6) List<String> list2, @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) Boolean bool, @SafeParcelable.Param(id = 9) zzah zzahVar, @SafeParcelable.Param(id = 10) boolean z, @SafeParcelable.Param(id = 11) zze zzeVar, @SafeParcelable.Param(id = 12) zzbj zzbjVar, @SafeParcelable.Param(id = 13) List<zzan> list3) {
        this.a = zzahvVar;
        this.b = zzabVar;
        this.c = str;
        this.d = str2;
        this.e = list;
        this.f = list2;
        this.m = str3;
        this.C = bool;
        this.F = zzahVar;
        this.H = z;
        this.L = zzeVar;
        this.M = zzbjVar;
        this.N = list3;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    @kya
    public final synchronized FirebaseUser zza(List<? extends j7h> list) {
        try {
            Preconditions.checkNotNull(list);
            this.e = new ArrayList(list.size());
            this.f = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                j7h j7hVar = list.get(i);
                if (j7hVar.getProviderId().equals(am5.a)) {
                    this.b = (zzab) j7hVar;
                } else {
                    this.f.add(j7hVar.getProviderId());
                }
                this.e.add((zzab) j7hVar);
            }
            if (this.b == null) {
                this.b = this.e.get(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final zzaf zza(String str) {
        this.m = str;
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void zza(zzahv zzahvVar) {
        this.a = (zzahv) Preconditions.checkNotNull(zzahvVar);
    }

    public final void zza(@l1b zze zzeVar) {
        this.L = zzeVar;
    }

    public final void zza(boolean z) {
        this.H = z;
    }

    public final void zza(zzah zzahVar) {
        this.F = zzahVar;
    }
}
