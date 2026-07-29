package defpackage;

import android.util.Log;
import androidx.core.content.FileProvider;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class a1d {

    @dza
    public final JSONObject a;

    @dza
    public final f1d b;

    @dza
    public final g1d c;

    @dza
    public final byte[] d;

    @dza
    public final List<d1d> e;
    public long f;

    @dza
    public List<b1d> g;

    @dza
    public ug0 h;

    @dza
    public String i;

    public a1d(@dza String str) throws JSONException {
        t08.checkNotNullParameter(str, "requestJson");
        JSONObject jSONObject = new JSONObject(str);
        this.a = jSONObject;
        String string = jSONObject.getString(ClientData.KEY_CHALLENGE);
        hph.a aVar = hph.a;
        t08.checkNotNullExpressionValue(string, "challengeString");
        this.d = aVar.b64Decode(string);
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String string2 = jSONObject2.getString("name");
        t08.checkNotNullExpressionValue(string2, "rpJson.getString(\"name\")");
        String string3 = jSONObject2.getString("id");
        t08.checkNotNullExpressionValue(string3, "rpJson.getString(\"id\")");
        this.b = new f1d(string2, string3);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        String string4 = jSONObject3.getString("id");
        t08.checkNotNullExpressionValue(string4, "rpUser.getString(\"id\")");
        byte[] bArrB64Decode = aVar.b64Decode(string4);
        String string5 = jSONObject3.getString("name");
        t08.checkNotNullExpressionValue(string5, "rpUser.getString(\"name\")");
        String string6 = jSONObject3.getString(FileProvider.Y);
        t08.checkNotNullExpressionValue(string6, "rpUser.getString(\"displayName\")");
        this.c = new g1d(string5, bArrB64Decode, string6);
        JSONArray jSONArray = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i);
            String string7 = jSONObject4.getString("type");
            t08.checkNotNullExpressionValue(string7, "e.getString(\"type\")");
            arrayList.add(new d1d(string7, jSONObject4.getLong("alg")));
        }
        List<d1d> list = d92.toList(arrayList);
        this.e = list;
        this.f = this.a.optLong(p02.g.b, 0L);
        this.g = t82.emptyList();
        this.h = new ug0("platform", "required", false, null, 12, null);
        String strOptString = this.a.optString("attestation", "none");
        t08.checkNotNullExpressionValue(strOptString, "json.optString(\"attestation\", \"none\")");
        this.i = strOptString;
        Log.i("WebAuthn", "Challenge " + this.d + "()");
        StringBuilder sb = new StringBuilder();
        sb.append("rp ");
        sb.append(this.b);
        Log.i("WebAuthn", sb.toString());
        Log.i("WebAuthn", "user " + this.c);
        Log.i("WebAuthn", "pubKeyCredParams " + list);
        Log.i("WebAuthn", "timeout " + this.f);
        Log.i("WebAuthn", "excludeCredentials " + this.g);
        Log.i("WebAuthn", "authenticatorSelection " + this.h);
        Log.i("WebAuthn", "attestation " + this.i);
    }

    @dza
    public final String getAttestation() {
        return this.i;
    }

    @dza
    public final ug0 getAuthenticatorSelection() {
        return this.h;
    }

    @dza
    public final byte[] getChallenge() {
        return this.d;
    }

    @dza
    public final List<b1d> getExcludeCredentials() {
        return this.g;
    }

    @dza
    public final JSONObject getJson() {
        return this.a;
    }

    @dza
    public final List<d1d> getPubKeyCredParams() {
        return this.e;
    }

    @dza
    public final f1d getRp() {
        return this.b;
    }

    public final long getTimeout() {
        return this.f;
    }

    @dza
    public final g1d getUser() {
        return this.c;
    }

    public final void setAttestation(@dza String str) {
        t08.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    public final void setAuthenticatorSelection(@dza ug0 ug0Var) {
        t08.checkNotNullParameter(ug0Var, "<set-?>");
        this.h = ug0Var;
    }

    public final void setExcludeCredentials(@dza List<b1d> list) {
        t08.checkNotNullParameter(list, "<set-?>");
        this.g = list;
    }

    public final void setTimeout(long j) {
        this.f = j;
    }
}
