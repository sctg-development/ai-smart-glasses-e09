package defpackage;

import com.google.auto.value.AutoValue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@us4
@AutoValue
public abstract class esd {
    public static final String a = "rolloutId";
    public static final String b = "variantId";
    public static final String c = "parameterKey";
    public static final String d = "parameterValue";
    public static final String e = "templateVersion";
    public static final jf3 f = new u78().configureWith(mh0.b).build();

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract esd build();

        @kya
        public abstract a setParameterKey(@kya String str);

        @kya
        public abstract a setParameterValue(@kya String str);

        @kya
        public abstract a setRolloutId(@kya String str);

        @kya
        public abstract a setTemplateVersion(long j);

        @kya
        public abstract a setVariantId(@kya String str);
    }

    @kya
    public static a builder() {
        return new yj0.b();
    }

    @kya
    public static esd create(@kya JSONObject jSONObject) throws JSONException {
        return builder().setRolloutId(jSONObject.getString(a)).setVariantId(jSONObject.getString(b)).setParameterKey(jSONObject.getString(c)).setParameterValue(jSONObject.getString(d)).setTemplateVersion(jSONObject.getLong(e)).build();
    }

    @kya
    public abstract String getParameterKey();

    @kya
    public abstract String getParameterValue();

    @kya
    public abstract String getRolloutId();

    public abstract long getTemplateVersion();

    @kya
    public abstract String getVariantId();

    @kya
    public static esd create(@kya String str) throws JSONException {
        return create(new JSONObject(str));
    }
}
