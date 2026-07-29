package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.l1b;
import defpackage.o77;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaiq implements zzafa {
    private final String zza;
    private final String zzb;
    private final String zzc;

    @l1b
    private final String zzd;

    @l1b
    private final String zze;

    @l1b
    private final String zzf;

    @l1b
    private final String zzg;

    @l1b
    private final String zzh;

    @l1b
    private zzagm zzi;

    private zzaiq(String str, String str2, String str3, @l1b String str4, @l1b String str5, @l1b String str6, @l1b String str7, @l1b String str8) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = Preconditions.checkNotEmpty(str2);
        this.zzc = Preconditions.checkNotEmpty(str3);
        this.zze = str4;
        this.zzd = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = str8;
    }

    public static zzaiq zza(String str, String str2, String str3, @l1b String str4, @l1b String str5, @l1b String str6, @l1b String str7) {
        Preconditions.checkNotEmpty(str3);
        return new zzaiq("phone", str, str2, str3, str4, str5, str6, str7);
    }

    @l1b
    public final String zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mfaPendingCredential", this.zzb);
        jSONObject.put("mfaEnrollmentId", this.zzc);
        this.zza.hashCode();
        jSONObject.put("mfaProvider", 1);
        if (this.zze != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(o77.A, this.zze);
            if (!TextUtils.isEmpty(this.zzf)) {
                jSONObject2.put("recaptchaToken", this.zzf);
            }
            if (!TextUtils.isEmpty(this.zzg)) {
                jSONObject2.put("playIntegrityToken", this.zzg);
            }
            String str = this.zzh;
            if (str != null) {
                zzajk.zza(jSONObject2, "captchaResponse", str);
            } else {
                zzajk.zza(jSONObject2);
            }
            zzagm zzagmVar = this.zzi;
            if (zzagmVar != null) {
                jSONObject2.put("autoRetrievalInfo", zzagmVar.zza());
            }
            jSONObject.put("phoneSignInInfo", jSONObject2);
        }
        return jSONObject.toString();
    }

    public final void zza(zzagm zzagmVar) {
        this.zzi = zzagmVar;
    }
}
