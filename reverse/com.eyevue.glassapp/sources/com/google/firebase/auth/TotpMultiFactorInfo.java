package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import com.google.android.gms.internal.p002firebaseauthapi.zzaiz;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.sai;
import defpackage.tfg;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "TotpMultiFactorInfoCreator")
public class TotpMultiFactorInfo extends MultiFactorInfo {

    @kya
    public static final Parcelable.Creator<TotpMultiFactorInfo> CREATOR = new sai();

    @SafeParcelable.Field(getter = "getUid", id = 1)
    public final String b;

    @l1b
    @SafeParcelable.Field(getter = "getDisplayName", id = 2)
    public final String c;

    @SafeParcelable.Field(getter = "getEnrollmentTimestamp", id = 3)
    public final long d;

    @SafeParcelable.Field(getter = "getTotpInfo", id = 4)
    public final zzaiz e;

    @SafeParcelable.Constructor
    public TotpMultiFactorInfo(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) @l1b String str2, @SafeParcelable.Param(id = 3) long j, @SafeParcelable.Param(id = 4) zzaiz zzaizVar) {
        this.b = Preconditions.checkNotEmpty(str);
        this.c = str2;
        this.d = j;
        this.e = (zzaiz) Preconditions.checkNotNull(zzaizVar, "totpInfo cannot be null.");
    }

    @kya
    public static TotpMultiFactorInfo zza(@kya JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
        }
        long jOptLong = jSONObject.optLong("enrollmentTimestamp");
        if (jSONObject.opt("totpInfo") == null) {
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        return new TotpMultiFactorInfo(jSONObject.optString("uid"), jSONObject.optString(FileProvider.Y), jOptLong, new zzaiz());
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    @l1b
    public String getDisplayName() {
        return this.c;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public long getEnrollmentTimestamp() {
        return this.d;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    @kya
    public String getFactorId() {
        return tfg.a;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    @kya
    public String getUid() {
        return this.b;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    @l1b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(MultiFactorInfo.a, tfg.a);
            jSONObject.putOpt("uid", this.b);
            jSONObject.putOpt(FileProvider.Y, this.c);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.d));
            jSONObject.putOpt("totpInfo", this.e);
            return jSONObject;
        } catch (JSONException e) {
            throw new zzaao(e);
        }
    }

    @Override // android.os.Parcelable
    @nrf({"FirebaseUnknownNullness"})
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getUid(), false);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeLong(parcel, 3, getEnrollmentTimestamp());
        SafeParcelWriter.writeParcelable(parcel, 4, this.e, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
