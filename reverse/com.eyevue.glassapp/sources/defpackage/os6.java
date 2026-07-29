package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class os6 extends n63 {

    @dza
    public static final a k = new a(null);

    @dza
    public static final String l = "androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH";

    @dza
    public static final String m = "androidx.credentials.BUNDLE_KEY_REQUEST_JSON";

    @dza
    public static final String n = "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION";

    @dza
    public final String i;

    @k1b
    public final byte[] j;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final os6 createFrom$credentials_release(@dza Bundle bundle, @dza Set<ComponentName> set, @dza Bundle bundle2) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(set, "allowedProviders");
            t08.checkNotNullParameter(bundle2, "candidateQueryData");
            try {
                String string = bundle.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                byte[] byteArray = bundle.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                t08.checkNotNull(string);
                return new os6(string, byteArray, set, bundle, bundle2, null);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final Bundle toRequestDataBundle$credentials_release(@dza String str, @k1b byte[] bArr) {
            t08.checkNotNullParameter(str, "requestJson");
            Bundle bundle = new Bundle();
            bundle.putString(z0d.g, os6.n);
            bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
            bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", bArr);
            return bundle;
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public os6(@dza String str) {
        this(str, (byte[]) null, (Set) null, 6, (oo3) null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    @k1b
    public final byte[] getClientDataHash() {
        return this.j;
    }

    @dza
    public final String getRequestJson() {
        return this.i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public os6(@dza String str, @k1b byte[] bArr) {
        this(str, bArr, (Set) null, 4, (oo3) null);
        t08.checkNotNullParameter(str, "requestJson");
    }

    public /* synthetic */ os6(String str, byte[] bArr, Set set, Bundle bundle, Bundle bundle2, oo3 oo3Var) {
        this(str, bArr, (Set<ComponentName>) set, bundle, bundle2);
    }

    private os6(String str, byte[] bArr, Set<ComponentName> set, Bundle bundle, Bundle bundle2) {
        super(z0d.f, bundle, bundle2, false, true, set);
        this.i = str;
        this.j = bArr;
        if (!imd.a.isValidJSON(str)) {
            throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
        }
    }

    public /* synthetic */ os6(String str, byte[] bArr, Set set, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : bArr, (i & 4) != 0 ? vne.emptySet() : set);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @gb8
    public os6(@dza String str, @k1b byte[] bArr, @dza Set<ComponentName> set) {
        t08.checkNotNullParameter(str, "requestJson");
        t08.checkNotNullParameter(set, "allowedProviders");
        a aVar = k;
        this(str, bArr, set, aVar.toRequestDataBundle$credentials_release(str, bArr), aVar.toRequestDataBundle$credentials_release(str, bArr));
    }
}
