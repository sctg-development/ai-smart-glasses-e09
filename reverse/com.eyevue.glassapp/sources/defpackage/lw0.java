package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nBeginCreatePublicKeyCredentialRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeginCreatePublicKeyCredentialRequest.kt\nandroidx/credentials/provider/BeginCreatePublicKeyCredentialRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class lw0 extends kv0 {

    @dza
    public static final a g = new a(null);

    @dza
    public final String e;

    @k1b
    public final byte[] f;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @mkh
        public final lw0 createForTest(@dza Bundle bundle, @k1b bn1 bn1Var) {
            t08.checkNotNullParameter(bundle, "data");
            return createFrom$credentials_release(bundle, bn1Var);
        }

        @dza
        public final lw0 createFrom$credentials_release(@dza Bundle bundle, @k1b bn1 bn1Var) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                byte[] byteArray = bundle.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                t08.checkNotNull(string);
                return new lw0(string, bn1Var, bundle, byteArray);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public lw0(@dza String str, @k1b bn1 bn1Var, @dza Bundle bundle) {
        this(str, bn1Var, bundle, null, 8, null);
        t08.checkNotNullParameter(str, "requestJson");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
    }

    @lb8
    @dza
    @mkh
    public static final lw0 createForTest(@dza Bundle bundle, @k1b bn1 bn1Var) {
        return g.createForTest(bundle, bn1Var);
    }

    private final void initiateBundle(Bundle bundle, String str) {
        bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
    }

    @k1b
    public final byte[] getClientDataHash() {
        return this.f;
    }

    @dza
    public final String getRequestJson() {
        return this.e;
    }

    public /* synthetic */ lw0(String str, bn1 bn1Var, Bundle bundle, byte[] bArr, int i, oo3 oo3Var) {
        this(str, bn1Var, bundle, (i & 8) != 0 ? null : bArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public lw0(@dza String str, @k1b bn1 bn1Var, @dza Bundle bundle, @k1b byte[] bArr) {
        super(z0d.f, bundle, bn1Var);
        t08.checkNotNullParameter(str, "requestJson");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        this.e = str;
        this.f = bArr;
        if (jmd.a.isValidJSON(str)) {
            initiateBundle(bundle, str);
            return;
        }
        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
    }
}
