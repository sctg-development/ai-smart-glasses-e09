package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class xf5 {

    @dza
    public final byte[] a;

    @dza
    public final tg0 b;

    @dza
    public final String c;

    public xf5(@dza byte[] bArr, @dza tg0 tg0Var, @dza String str) {
        t08.checkNotNullParameter(bArr, "rawId");
        t08.checkNotNullParameter(tg0Var, "response");
        t08.checkNotNullParameter(str, "authenticatorAttachment");
        this.a = bArr;
        this.b = tg0Var;
        this.c = str;
    }

    @dza
    public final String getAuthenticatorAttachment() {
        return this.c;
    }

    @dza
    public final byte[] getRawId() {
        return this.a;
    }

    @dza
    public final tg0 getResponse() {
        return this.b;
    }

    @dza
    public final String json() throws JSONException {
        String strB64Encode = hph.a.b64Encode(this.a);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", strB64Encode);
        jSONObject.put("rawId", strB64Encode);
        jSONObject.put("type", "public-key");
        jSONObject.put("authenticatorAttachment", this.c);
        jSONObject.put("response", this.b.json());
        jSONObject.put("clientExtensionResults", new JSONObject());
        String string = jSONObject.toString();
        t08.checkNotNullExpressionValue(string, "ret.toString()");
        return string;
    }
}
