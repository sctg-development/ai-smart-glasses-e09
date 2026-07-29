package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class soe implements joe {
    private static zne.a buildFeatureFlagDataFrom(JSONObject jSONObject) {
        return new zne.a(jSONObject.optBoolean(hoe.j, true), jSONObject.optBoolean(hoe.k, false), jSONObject.optBoolean(hoe.l, false));
    }

    private static zne.b buildSessionDataFrom(JSONObject jSONObject) {
        return new zne.b(jSONObject.optInt(hoe.q, 8), 4);
    }

    private static long getExpiresAtFrom(q93 q93Var, long j, JSONObject jSONObject) {
        return jSONObject.has(hoe.a) ? jSONObject.optLong(hoe.a) : q93Var.getCurrentTimeMillis() + (j * 1000);
    }

    @Override // defpackage.joe
    public zne buildFromJson(q93 q93Var, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt(hoe.c, 0);
        int iOptInt2 = jSONObject.optInt(hoe.e, 3600);
        return new zne(getExpiresAtFrom(q93Var, iOptInt2, jSONObject), jSONObject.has(hoe.b) ? buildSessionDataFrom(jSONObject.getJSONObject(hoe.b)) : buildSessionDataFrom(new JSONObject()), buildFeatureFlagDataFrom(jSONObject.getJSONObject(hoe.d)), iOptInt, iOptInt2, jSONObject.optDouble(hoe.f, 10.0d), jSONObject.optDouble(hoe.g, 1.2d), jSONObject.optInt(hoe.h, 60));
    }
}
