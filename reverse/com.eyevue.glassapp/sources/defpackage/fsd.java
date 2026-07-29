package defpackage;

import com.google.auto.value.AutoValue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@us4
@AutoValue
public abstract class fsd {
    public static final int a = 256;
    public static final jf3 b = new u78().configureWith(lh0.b).build();

    public static fsd a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return create(jSONObject.getString(esd.a), jSONObject.getString(esd.c), jSONObject.getString(esd.d), jSONObject.getString(esd.b), jSONObject.getLong(esd.e));
    }

    public static fsd create(String str, String str2, String str3, String str4, long j) {
        return new zj0(str, str2, validate(str3), str4, j);
    }

    private static String validate(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    public abstract String getParameterKey();

    public abstract String getParameterValue();

    public abstract String getRolloutId();

    public abstract long getTemplateVersion();

    public abstract String getVariantId();

    public t33.f.d.e toReportProto() {
        return t33.f.d.e.builder().setRolloutVariant(t33.f.d.e.b.builder().setVariantId(getVariantId()).setRolloutId(getRolloutId()).build()).setParameterKey(getParameterKey()).setParameterValue(getParameterValue()).setTemplateVersion(getTemplateVersion()).build();
    }
}
