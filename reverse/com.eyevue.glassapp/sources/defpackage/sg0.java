package defpackage;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class sg0 implements tg0 {

    @dza
    public final a1d a;

    @dza
    public final byte[] b;

    @dza
    public final byte[] c;

    @dza
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    @k1b
    public final String i;

    @k1b
    public final byte[] j;

    @dza
    public JSONObject k;

    @dza
    public byte[] l;

    public sg0(@dza a1d a1dVar, @dza byte[] bArr, @dza byte[] bArr2, @dza String str, boolean z, boolean z2, boolean z3, boolean z4, @k1b String str2, @k1b byte[] bArr3) throws JSONException {
        t08.checkNotNullParameter(a1dVar, "requestOptions");
        t08.checkNotNullParameter(bArr, "credentialId");
        t08.checkNotNullParameter(bArr2, "credentialPublicKey");
        t08.checkNotNullParameter(str, "origin");
        this.a = a1dVar;
        this.b = bArr;
        this.c = bArr2;
        this.d = str;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = str2;
        this.j = bArr3;
        this.k = new JSONObject();
        getClientJson().put("type", "webauthn.create");
        getClientJson().put(ClientData.KEY_CHALLENGE, hph.a.b64Encode(a1dVar.getChallenge()));
        getClientJson().put("origin", str);
        if (str2 != null) {
            getClientJson().put("androidPackageName", str2);
        }
        this.l = defaultAttestationObject$credentials_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    private final byte[] authData() throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = this.a.getRp().getId().getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        boolean z = this.e;
        ?? r5 = z;
        if (this.f) {
            r5 = (z ? 1 : 0) | 4;
        }
        ?? r6 = r5;
        if (this.g) {
            r6 = (r5 == true ? 1 : 0) | 8;
        }
        ?? r7 = r6;
        if (this.h) {
            r7 = (r6 == true ? 1 : 0) | 16;
        }
        int i = r7 | 64;
        byte[] bArr = new byte[16];
        for (int i2 = 0; i2 < 16; i2++) {
            bArr[i2] = 0;
        }
        byte[] bArr2 = this.b;
        byte[] bArr3 = {(byte) (bArr2.length >> 8), (byte) bArr2.length};
        t08.checkNotNullExpressionValue(bArrDigest, "rpHash");
        return q70.plus(q70.plus(q70.plus(q70.plus(q70.plus(q70.plus(bArrDigest, new byte[]{(byte) i}), new byte[]{0, 0, 0, 0}), bArr), bArr3), this.b), this.c);
    }

    @dza
    public final byte[] defaultAttestationObject$credentials_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fmt", "none");
        linkedHashMap.put("attStmt", pg9.emptyMap());
        linkedHashMap.put("authData", authData());
        return new ar1().encode(linkedHashMap);
    }

    @dza
    public final byte[] getAttestationObject() {
        return this.l;
    }

    @Override // defpackage.tg0
    @dza
    public JSONObject getClientJson() {
        return this.k;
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
        jSONObject.put("attestationObject", hph.a.b64Encode(this.l));
        jSONObject.put("transports", new JSONArray((Collection) t82.listOf((Object[]) new String[]{"internal", "hybrid"})));
        return jSONObject;
    }

    public final void setAttestationObject(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<set-?>");
        this.l = bArr;
    }

    @Override // defpackage.tg0
    public void setClientJson(@dza JSONObject jSONObject) {
        t08.checkNotNullParameter(jSONObject, "<set-?>");
        this.k = jSONObject;
    }

    public /* synthetic */ sg0(a1d a1dVar, byte[] bArr, byte[] bArr2, String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, byte[] bArr3, int i, oo3 oo3Var) {
        this(a1dVar, bArr, bArr2, str, z, z2, z3, z4, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : bArr3);
    }
}
