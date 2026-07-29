package defpackage;

import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.content.FileProvider;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class x53 extends j53 {

    @dza
    public static final a n = new a(null);

    @dza
    public static final String o = "androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH";

    @dza
    public static final String p = "androidx.credentials.BUNDLE_KEY_REQUEST_JSON";

    @dza
    public static final String q = "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST";

    @dza
    public final String l;

    @k1b
    public final byte[] m;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ j53.b getRequestDisplayInfo$credentials_release$default(a aVar, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return aVar.getRequestDisplayInfo$credentials_release(str, str2);
        }

        public static /* synthetic */ Bundle toCredentialDataBundle$credentials_release$default(a aVar, String str, byte[] bArr, int i, Object obj) {
            if ((i & 2) != 0) {
                bArr = null;
            }
            return aVar.toCredentialDataBundle$credentials_release(str, bArr);
        }

        @lb8
        @smd(23)
        @dza
        public final x53 createFrom$credentials_release(@dza Bundle bundle, @k1b String str, @dza Bundle bundle2) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(bundle2, "candidateQueryData");
            try {
                String string = bundle.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                t08.checkNotNull(string);
                byte[] byteArray = bundle.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                boolean z = bundle.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
                j53.b fromCredentialDataBundle = j53.b.e.parseFromCredentialDataBundle(bundle);
                if (fromCredentialDataBundle == null) {
                    fromCredentialDataBundle = getRequestDisplayInfo$credentials_release$default(this, string, null, 2, null);
                }
                return new x53(string, byteArray, bundle.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), z, fromCredentialDataBundle, str, bundle, bundle2, null);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final j53.b getRequestDisplayInfo$credentials_release(@dza String str, @k1b String str2) {
            t08.checkNotNullParameter(str, "requestJson");
            try {
                JSONObject jSONObject = new JSONObject(str).getJSONObject("user");
                String string = jSONObject.getString("name");
                String string2 = jSONObject.isNull(FileProvider.Y) ? null : jSONObject.getString(FileProvider.Y);
                t08.checkNotNullExpressionValue(string, "userName");
                return new j53.b(string, string2, (Icon) null, str2);
            } catch (Exception unused) {
                throw new IllegalArgumentException("user.name must be defined in requestJson");
            }
        }

        @lb8
        @dza
        public final Bundle toCandidateDataBundle$credentials_release(@dza String str, @k1b byte[] bArr) {
            t08.checkNotNullParameter(str, "requestJson");
            Bundle bundle = new Bundle();
            bundle.putString(z0d.g, x53.q);
            bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
            bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", bArr);
            return bundle;
        }

        @lb8
        @dza
        public final Bundle toCredentialDataBundle$credentials_release(@dza String str, @k1b byte[] bArr) {
            t08.checkNotNullParameter(str, "requestJson");
            Bundle bundle = new Bundle();
            bundle.putString(z0d.g, x53.q);
            bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
            bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", bArr);
            return bundle;
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public x53(@dza String str) {
        this(str, null, false, null, false, 30, null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    @k1b
    public final byte[] getClientDataHash() {
        return this.m;
    }

    @dza
    public final String getRequestJson() {
        return this.l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public x53(@dza String str, @k1b byte[] bArr) {
        this(str, bArr, false, null, false, 28, null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public x53(@dza String str, @k1b byte[] bArr, boolean z) {
        this(str, bArr, z, null, false, 24, null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public x53(@dza String str, @k1b byte[] bArr, boolean z, @k1b String str2) {
        this(str, bArr, z, str2, false, 16, null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    public /* synthetic */ x53(String str, byte[] bArr, boolean z, boolean z2, j53.b bVar, String str2, Bundle bundle, Bundle bundle2, oo3 oo3Var) {
        this(str, bArr, z, z2, bVar, str2, bundle, bundle2);
    }

    public /* synthetic */ x53(String str, byte[] bArr, boolean z, boolean z2, j53.b bVar, String str2, Bundle bundle, Bundle bundle2, int i, oo3 oo3Var) {
        this(str, bArr, z, z2, bVar, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? n.toCredentialDataBundle$credentials_release(str, bArr) : bundle, (i & 128) != 0 ? n.toCandidateDataBundle$credentials_release(str, bArr) : bundle2);
    }

    private x53(String str, byte[] bArr, boolean z, boolean z2, j53.b bVar, String str2, Bundle bundle, Bundle bundle2) {
        super(z0d.f, bundle, bundle2, false, z, bVar, str2, z2);
        this.l = str;
        this.m = bArr;
        if (!imd.a.isValidJSON(str)) {
            throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
        }
    }

    public /* synthetic */ x53(String str, byte[] bArr, boolean z, String str2, boolean z2, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : bArr, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public x53(@dza String str, @k1b byte[] bArr, boolean z, @k1b String str2, boolean z2) {
        this(str, bArr, z2, z, a.getRequestDisplayInfo$credentials_release$default(n, str, null, 2, null), str2, null, null, u0d.x, null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x53(@dza String str, @k1b byte[] bArr, boolean z, @k1b String str2, @k1b String str3, boolean z2) {
        this(str, bArr, z2, z, n.getRequestDisplayInfo$credentials_release(str, str3), str2, null, null, u0d.x, null);
        t08.checkNotNullParameter(str, "requestJson");
    }
}
