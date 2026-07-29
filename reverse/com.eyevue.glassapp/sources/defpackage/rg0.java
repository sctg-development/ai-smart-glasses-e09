package defpackage;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class rg0 implements tg0 {

    @dza
    public final e1d a;

    @dza
    public final byte[] b;

    @dza
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    @dza
    public byte[] h;

    @k1b
    public final String i;

    @k1b
    public final byte[] j;

    @dza
    public JSONObject k;

    @dza
    public byte[] l;

    @dza
    public byte[] m;

    public rg0(@dza e1d e1dVar, @dza byte[] bArr, @dza String str, boolean z, boolean z2, boolean z3, boolean z4, @dza byte[] bArr2, @k1b String str2, @k1b byte[] bArr3) throws JSONException {
        t08.checkNotNullParameter(e1dVar, "requestOptions");
        t08.checkNotNullParameter(bArr, "credentialId");
        t08.checkNotNullParameter(str, "origin");
        t08.checkNotNullParameter(bArr2, "userHandle");
        this.a = e1dVar;
        this.b = bArr;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = bArr2;
        this.i = str2;
        this.j = bArr3;
        this.k = new JSONObject();
        this.m = new byte[0];
        getClientJson().put("type", "webauthn.get");
        getClientJson().put(ClientData.KEY_CHALLENGE, hph.a.b64Encode(e1dVar.getChallenge()));
        getClientJson().put("origin", str);
        if (str2 != null) {
            getClientJson().put("androidPackageName", str2);
        }
        this.l = defaultAuthenticatorData();
    }

    @dza
    public final byte[] dataToSign() throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bArrDigest = this.j;
        if (bArrDigest == null) {
            String string = getClientJson().toString();
            t08.checkNotNullExpressionValue(string, "clientJson.toString()");
            byte[] bytes = string.getBytes(tu1.b);
            t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            bArrDigest = messageDigest.digest(bytes);
            t08.checkNotNullExpressionValue(bArrDigest, "md.digest(clientJson.toString().toByteArray())");
        }
        return q70.plus(this.l, bArrDigest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @dza
    public final byte[] defaultAuthenticatorData() throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = this.a.getRpId().getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        boolean z = this.d;
        ?? r3 = z;
        if (this.e) {
            r3 = (z ? 1 : 0) | 4;
        }
        ?? r4 = r3;
        if (this.f) {
            r4 = (r3 == true ? 1 : 0) | 8;
        }
        int i = r4;
        if (this.g) {
            i = (r4 == true ? 1 : 0) | 16;
        }
        t08.checkNotNullExpressionValue(bArrDigest, "rpHash");
        return q70.plus(q70.plus(bArrDigest, new byte[]{(byte) i}), new byte[]{0, 0, 0, 0});
    }

    @dza
    public final byte[] getAuthenticatorData() {
        return this.l;
    }

    @Override // defpackage.tg0
    @dza
    public JSONObject getClientJson() {
        return this.k;
    }

    @dza
    public final byte[] getSignature() {
        return this.m;
    }

    @Override // defpackage.tg0
    @dza
    public JSONObject json() throws JSONException {
        String string = getClientJson().toString();
        t08.checkNotNullExpressionValue(string, "clientJson.toString()");
        byte[] bytes = string.getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        JSONObject jSONObject = new JSONObject();
        if (this.j == null) {
            jSONObject.put("clientDataJSON", hph.a.b64Encode(bytes));
        }
        hph.a aVar = hph.a;
        jSONObject.put("authenticatorData", aVar.b64Encode(this.l));
        jSONObject.put("signature", aVar.b64Encode(this.m));
        jSONObject.put("userHandle", aVar.b64Encode(this.h));
        return jSONObject;
    }

    public final void setAuthenticatorData(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<set-?>");
        this.l = bArr;
    }

    @Override // defpackage.tg0
    public void setClientJson(@dza JSONObject jSONObject) {
        t08.checkNotNullParameter(jSONObject, "<set-?>");
        this.k = jSONObject;
    }

    public final void setSignature(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<set-?>");
        this.m = bArr;
    }

    public /* synthetic */ rg0(e1d e1dVar, byte[] bArr, String str, boolean z, boolean z2, boolean z3, boolean z4, byte[] bArr2, String str2, byte[] bArr3, int i, oo3 oo3Var) {
        this(e1dVar, bArr, str, z, z2, z3, z4, bArr2, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : bArr3);
    }
}
