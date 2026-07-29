package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ioe {
    public final q93 a;

    public ioe(q93 q93Var) {
        this.a = q93Var;
    }

    private static joe getJsonTransformForVersion(int i) {
        if (i == 3) {
            return new soe();
        }
        w59.getLogger().e("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
        return new dt3();
    }

    public zne parseSettingsJson(JSONObject jSONObject) throws JSONException {
        return getJsonTransformForVersion(jSONObject.getInt(hoe.c)).buildFromJson(this.a, jSONObject);
    }
}
