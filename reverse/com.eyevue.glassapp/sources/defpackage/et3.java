package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class et3 implements roe {
    public static final String d = "X-CRASHLYTICS-GOOGLE-APP-ID";
    public static final String e = "X-CRASHLYTICS-API-CLIENT-TYPE";
    public static final String f = "X-CRASHLYTICS-API-CLIENT-VERSION";
    public static final String g = "User-Agent";
    public static final String h = "Accept";
    public static final String i = "Crashlytics Android SDK/";
    public static final String j = "application/json";
    public static final String k = "android";
    public static final String l = "build_version";
    public static final String m = "display_version";
    public static final String n = "instance";
    public static final String o = "source";
    public static final String p = "X-CRASHLYTICS-DEVICE-MODEL";
    public static final String q = "X-CRASHLYTICS-OS-BUILD-VERSION";
    public static final String r = "X-CRASHLYTICS-OS-DISPLAY-VERSION";
    public static final String s = "X-CRASHLYTICS-INSTALLATION-ID";
    public final String a;
    public final rb7 b;
    public final w59 c;

    public et3(String str, rb7 rb7Var) {
        this(str, rb7Var, w59.getLogger());
    }

    private kb7 applyHeadersTo(kb7 kb7Var, qoe qoeVar) {
        applyNonNullHeader(kb7Var, d, qoeVar.a);
        applyNonNullHeader(kb7Var, e, "android");
        applyNonNullHeader(kb7Var, f, j33.getVersion());
        applyNonNullHeader(kb7Var, "Accept", "application/json");
        applyNonNullHeader(kb7Var, p, qoeVar.b);
        applyNonNullHeader(kb7Var, q, qoeVar.c);
        applyNonNullHeader(kb7Var, r, qoeVar.d);
        applyNonNullHeader(kb7Var, s, qoeVar.e.getInstallIds().getCrashlyticsInstallId());
        return kb7Var;
    }

    private void applyNonNullHeader(kb7 kb7Var, String str, String str2) {
        if (str2 != null) {
            kb7Var.header(str, str2);
        }
    }

    private JSONObject getJsonObjectFrom(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e2) {
            this.c.w("Failed to parse settings JSON from " + this.a, e2);
            this.c.w("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> getQueryParamsFor(qoe qoeVar) {
        HashMap map = new HashMap();
        map.put(l, qoeVar.h);
        map.put(m, qoeVar.g);
        map.put("source", Integer.toString(qoeVar.i));
        String str = qoeVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public kb7 a(Map<String, String> map) {
        return this.b.buildHttpGetRequest(this.a, map).header("User-Agent", i + j33.getVersion()).header("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    public JSONObject b(ub7 ub7Var) {
        int iCode = ub7Var.code();
        this.c.v("Settings response code was: " + iCode);
        if (c(iCode)) {
            return getJsonObjectFrom(ub7Var.body());
        }
        this.c.e("Settings request failed; (status: " + iCode + ") from " + this.a);
        return null;
    }

    public boolean c(int i2) {
        return i2 == 200 || i2 == 201 || i2 == 202 || i2 == 203;
    }

    @Override // defpackage.roe
    public JSONObject invoke(qoe qoeVar, boolean z) {
        a53.checkBlockingThread();
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> queryParamsFor = getQueryParamsFor(qoeVar);
            kb7 kb7VarApplyHeadersTo = applyHeadersTo(a(queryParamsFor), qoeVar);
            this.c.d("Requesting settings from " + this.a);
            this.c.v("Settings query params were: " + queryParamsFor);
            return b(kb7VarApplyHeadersTo.execute());
        } catch (IOException e2) {
            this.c.e("Settings request failed.", e2);
            return null;
        }
    }

    public et3(String str, rb7 rb7Var, w59 w59Var) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.c = w59Var;
        this.b = rb7Var;
        this.a = str;
    }
}
