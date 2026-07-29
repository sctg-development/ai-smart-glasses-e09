package com.google.firebase.auth.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import com.google.android.gms.internal.p002firebaseauthapi.zzahk;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import defpackage.j7h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.o77;
import defpackage.o9i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DefaultAuthUserInfoCreator")
public final class zzab extends AbstractSafeParcelable implements j7h {
    public static final Parcelable.Creator<zzab> CREATOR = new o9i();

    @SafeParcelable.Field(getter = "isEmailVerified", id = 7)
    public boolean C;

    @l1b
    @SafeParcelable.Field(getter = "getRawUserInfo", id = 8)
    public String F;

    @kya
    @SafeParcelable.Field(getter = "getUid", id = 1)
    public String a;

    @kya
    @SafeParcelable.Field(getter = "getProviderId", id = 2)
    public String b;

    @l1b
    @SafeParcelable.Field(getter = "getDisplayName", id = 3)
    public String c;

    @l1b
    @SafeParcelable.Field(getter = "getPhotoUrlString", id = 4)
    public String d;

    @l1b
    public Uri e;

    @l1b
    @SafeParcelable.Field(getter = "getEmail", id = 5)
    public String f;

    @l1b
    @SafeParcelable.Field(getter = "getPhoneNumber", id = 6)
    public String m;

    public zzab(zzaib zzaibVar) {
        Preconditions.checkNotNull(zzaibVar);
        this.a = zzaibVar.zzd();
        this.b = Preconditions.checkNotEmpty(zzaibVar.zzf());
        this.c = zzaibVar.zzb();
        Uri uriZza = zzaibVar.zza();
        if (uriZza != null) {
            this.d = uriZza.toString();
            this.e = uriZza;
        }
        this.f = zzaibVar.zzc();
        this.m = zzaibVar.zze();
        this.C = false;
        this.F = zzaibVar.zzg();
    }

    @l1b
    public static zzab zza(@kya String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new zzab(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString(o77.A), jSONObject.optString(FileProvider.Y), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e) {
            throw new zzaao(e);
        }
    }

    @Override // defpackage.j7h
    @l1b
    public final String getDisplayName() {
        return this.c;
    }

    @Override // defpackage.j7h
    @l1b
    public final String getEmail() {
        return this.f;
    }

    @Override // defpackage.j7h
    @l1b
    public final String getPhoneNumber() {
        return this.m;
    }

    @Override // defpackage.j7h
    @l1b
    public final Uri getPhotoUrl() {
        if (!TextUtils.isEmpty(this.d) && this.e == null) {
            this.e = Uri.parse(this.d);
        }
        return this.e;
    }

    @Override // defpackage.j7h
    @kya
    public final String getProviderId() {
        return this.b;
    }

    @Override // defpackage.j7h
    @kya
    public final String getUid() {
        return this.a;
    }

    @Override // defpackage.j7h
    public final boolean isEmailVerified() {
        return this.C;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getUid(), false);
        SafeParcelWriter.writeString(parcel, 2, getProviderId(), false);
        SafeParcelWriter.writeString(parcel, 3, getDisplayName(), false);
        SafeParcelWriter.writeString(parcel, 4, this.d, false);
        SafeParcelWriter.writeString(parcel, 5, getEmail(), false);
        SafeParcelWriter.writeString(parcel, 6, getPhoneNumber(), false);
        SafeParcelWriter.writeBoolean(parcel, 7, isEmailVerified());
        SafeParcelWriter.writeString(parcel, 8, this.F, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @l1b
    public final String zzb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.a);
            jSONObject.putOpt("providerId", this.b);
            jSONObject.putOpt(FileProvider.Y, this.c);
            jSONObject.putOpt("photoUrl", this.d);
            jSONObject.putOpt("email", this.f);
            jSONObject.putOpt(o77.A, this.m);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.C));
            jSONObject.putOpt("rawUserInfo", this.F);
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new zzaao(e);
        }
    }

    @l1b
    public final String zza() {
        return this.F;
    }

    public zzab(zzahk zzahkVar, String str) {
        Preconditions.checkNotNull(zzahkVar);
        Preconditions.checkNotEmpty(str);
        this.a = Preconditions.checkNotEmpty(zzahkVar.zzi());
        this.b = str;
        this.f = zzahkVar.zzh();
        this.c = zzahkVar.zzg();
        Uri uriZzc = zzahkVar.zzc();
        if (uriZzc != null) {
            this.d = uriZzc.toString();
            this.e = uriZzc;
        }
        this.C = zzahkVar.zzm();
        this.F = null;
        this.m = zzahkVar.zzj();
    }

    @SafeParcelable.Constructor
    public zzab(@SafeParcelable.Param(id = 1) @kya String str, @SafeParcelable.Param(id = 2) @kya String str2, @SafeParcelable.Param(id = 5) @l1b String str3, @SafeParcelable.Param(id = 4) @l1b String str4, @SafeParcelable.Param(id = 3) @l1b String str5, @SafeParcelable.Param(id = 6) @l1b String str6, @SafeParcelable.Param(id = 7) boolean z, @SafeParcelable.Param(id = 8) @l1b String str7) {
        this.a = str;
        this.b = str2;
        this.f = str3;
        this.m = str4;
        this.c = str5;
        this.d = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.e = Uri.parse(this.d);
        }
        this.C = z;
        this.F = str7;
    }
}
