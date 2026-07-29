package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nBeginGetPublicKeyCredentialOption.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeginGetPublicKeyCredentialOption.kt\nandroidx/credentials/provider/BeginGetPublicKeyCredentialOption\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class gy0 extends mw0 {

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
        public final gy0 createFrom$credentials_release(@dza Bundle bundle, @dza String str) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(str, "id");
            try {
                String string = bundle.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                byte[] byteArray = bundle.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                t08.checkNotNull(string);
                return new gy0(bundle, str, string, byteArray);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final gy0 createFromEntrySlice$credentials_release(@dza Bundle bundle, @dza String str) {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(str, "id");
            return new gy0(bundle, str, "{\"dummy_key\":\"dummy_value\"}", null, 8, null);
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public gy0(@dza Bundle bundle, @dza String str, @dza String str2) {
        this(bundle, str, str2, null, 8, null);
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "requestJson");
    }

    @k1b
    public final byte[] getClientDataHash() {
        return this.f;
    }

    @dza
    public final String getRequestJson() {
        return this.e;
    }

    public /* synthetic */ gy0(Bundle bundle, String str, String str2, byte[] bArr, int i, oo3 oo3Var) {
        this(bundle, str, str2, (i & 8) != 0 ? null : bArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public gy0(@dza Bundle bundle, @dza String str, @dza String str2, @k1b byte[] bArr) {
        super(str, z0d.f, bundle);
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "requestJson");
        this.e = str2;
        this.f = bArr;
        if (!jmd.a.isValidJSON(str2)) {
            throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
        }
    }
}
