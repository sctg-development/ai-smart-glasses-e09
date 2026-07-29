package com.google.android.gms.fido.u2f.api.common;

import defpackage.kya;
import defpackage.mkh;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class Error {

    @kya
    @mkh
    public static final String JSON_ERROR_CODE = "errorCode";

    @kya
    @mkh
    public static final String JSON_ERROR_MESSAGE = "errorMessage";
    private final ErrorCode zza;
    private final String zzb;

    public Error(@kya ErrorCode errorCode) {
        this.zza = errorCode;
        this.zzb = null;
    }

    @kya
    public ErrorCode getErrorCode() {
        return this.zza;
    }

    @kya
    public String getErrorMessage() {
        return this.zzb;
    }

    @kya
    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", this.zza.getCode());
            String str = this.zzb;
            if (str != null) {
                jSONObject.put("errorMessage", str);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @kya
    public String toString() {
        return this.zzb == null ? String.format(Locale.ENGLISH, "{errorCode: %d}", Integer.valueOf(this.zza.getCode())) : String.format(Locale.ENGLISH, "{errorCode: %d, errorMessage: %s}", Integer.valueOf(this.zza.getCode()), this.zzb);
    }

    public Error(@kya ErrorCode errorCode, @kya String str) {
        this.zza = errorCode;
        this.zzb = str;
    }
}
