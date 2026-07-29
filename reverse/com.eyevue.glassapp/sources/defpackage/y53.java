package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class y53 extends k53 {

    @dza
    public static final a e = new a(null);

    @dza
    public static final String f = "androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON";

    @dza
    public final String d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final y53 createFrom$credentials_release(@dza Bundle bundle) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString(y53.f);
                t08.checkNotNull(string);
                return new y53(string, bundle, null);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final Bundle toBundle$credentials_release(@dza String str) {
            t08.checkNotNullParameter(str, "registrationResponseJson");
            Bundle bundle = new Bundle();
            bundle.putString(y53.f, str);
            return bundle;
        }

        private a() {
        }
    }

    public /* synthetic */ y53(String str, Bundle bundle, oo3 oo3Var) {
        this(str, bundle);
    }

    @dza
    public final String getRegistrationResponseJson() {
        return this.d;
    }

    private y53(String str, Bundle bundle) {
        super(z0d.f, bundle);
        this.d = str;
        if (!imd.a.isValidJSON(str)) {
            throw new IllegalArgumentException("registrationResponseJson must not be empty, and must be a valid JSON");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y53(@dza String str) {
        this(str, e.toBundle$credentials_release(str));
        t08.checkNotNullParameter(str, "registrationResponseJson");
    }
}
