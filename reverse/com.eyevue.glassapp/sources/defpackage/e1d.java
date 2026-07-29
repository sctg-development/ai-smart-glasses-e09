package defpackage;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class e1d {

    @dza
    public final JSONObject a;

    @dza
    public final byte[] b;
    public final long c;

    @dza
    public final String d;

    @dza
    public final String e;

    public e1d(@dza String str) throws JSONException {
        t08.checkNotNullParameter(str, "requestJson");
        JSONObject jSONObject = new JSONObject(str);
        this.a = jSONObject;
        String string = jSONObject.getString(ClientData.KEY_CHALLENGE);
        hph.a aVar = hph.a;
        t08.checkNotNullExpressionValue(string, "challengeString");
        this.b = aVar.b64Decode(string);
        this.c = jSONObject.optLong(p02.g.b, 0L);
        String strOptString = jSONObject.optString("rpId", "");
        t08.checkNotNullExpressionValue(strOptString, "json.optString(\"rpId\", \"\")");
        this.d = strOptString;
        String strOptString2 = jSONObject.optString("userVerification", "preferred");
        t08.checkNotNullExpressionValue(strOptString2, "json.optString(\"userVerification\", \"preferred\")");
        this.e = strOptString2;
    }

    @dza
    public final byte[] getChallenge() {
        return this.b;
    }

    @dza
    public final JSONObject getJson() {
        return this.a;
    }

    @dza
    public final String getRpId() {
        return this.d;
    }

    public final long getTimeout() {
        return this.c;
    }

    @dza
    public final String getUserVerification() {
        return this.e;
    }
}
