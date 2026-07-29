package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class z0d extends f63 {

    @dza
    public static final a e = new a(null);

    @dza
    public static final String f = "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL";

    @dza
    public static final String g = "androidx.credentials.BUNDLE_KEY_SUBTYPE";

    @dza
    public static final String h = "androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON";

    @dza
    public final String d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final z0d createFrom$credentials_release(@dza Bundle bundle) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString(z0d.h);
                t08.checkNotNull(string);
                return new z0d(string, bundle, null);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final Bundle toBundle$credentials_release(@dza String str) {
            t08.checkNotNullParameter(str, "authenticationResponseJson");
            Bundle bundle = new Bundle();
            bundle.putString(z0d.h, str);
            return bundle;
        }

        private a() {
        }
    }

    public /* synthetic */ z0d(String str, Bundle bundle, oo3 oo3Var) {
        this(str, bundle);
    }

    @dza
    public final String getAuthenticationResponseJson() {
        return this.d;
    }

    private z0d(String str, Bundle bundle) {
        super(f, bundle);
        this.d = str;
        if (!imd.a.isValidJSON(str)) {
            throw new IllegalArgumentException("authenticationResponseJson must not be empty, and must be a valid JSON");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z0d(@dza String str) {
        this(str, e.toBundle$credentials_release(str));
        t08.checkNotNullParameter(str, "authenticationResponseJson");
    }
}
