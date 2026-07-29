package defpackage;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class hb1 implements xn, jb1 {
    public static final String b = "name";
    public static final String c = "parameters";
    public static final String d = "$A$:";

    @l1b
    public ib1 a;

    @kya
    private static String serializeEvent(@kya String str, @kya Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put(c, jSONObject2);
        return jSONObject.toString();
    }

    @Override // defpackage.xn
    public void onEvent(@kya String str, @kya Bundle bundle) {
        ib1 ib1Var = this.a;
        if (ib1Var != null) {
            try {
                ib1Var.handleBreadcrumb(d + serializeEvent(str, bundle));
            } catch (JSONException unused) {
                w59.getLogger().w("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }

    @Override // defpackage.jb1
    public void registerBreadcrumbHandler(@l1b ib1 ib1Var) {
        this.a = ib1Var;
        w59.getLogger().d("Registered Firebase Analytics event receiver for breadcrumbs");
    }
}
