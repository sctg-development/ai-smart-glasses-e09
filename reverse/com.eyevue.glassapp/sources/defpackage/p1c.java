package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPasswordCredential.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordCredential.kt\nandroidx/credentials/PasswordCredential\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class p1c extends f63 {

    @dza
    public static final a f = new a(null);

    @dza
    public static final String g = "android.credentials.TYPE_PASSWORD_CREDENTIAL";

    @dza
    public static final String h = "androidx.credentials.BUNDLE_KEY_ID";

    @dza
    public static final String i = "androidx.credentials.BUNDLE_KEY_PASSWORD";

    @dza
    public final String d;

    @dza
    public final String e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final p1c createFrom$credentials_release(@dza Bundle bundle) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString("androidx.credentials.BUNDLE_KEY_ID");
                String string2 = bundle.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                t08.checkNotNull(string);
                t08.checkNotNull(string2);
                return new p1c(string, string2, bundle, null);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final Bundle toBundle$credentials_release(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "id");
            t08.checkNotNullParameter(str2, "password");
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str2);
            return bundle;
        }

        private a() {
        }
    }

    public /* synthetic */ p1c(String str, String str2, Bundle bundle, oo3 oo3Var) {
        this(str, str2, bundle);
    }

    @dza
    public final String getId() {
        return this.d;
    }

    @dza
    public final String getPassword() {
        return this.e;
    }

    private p1c(String str, String str2, Bundle bundle) {
        super(g, bundle);
        this.d = str;
        this.e = str2;
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("password should not be empty");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p1c(@dza String str, @dza String str2) {
        this(str, str2, f.toBundle$credentials_release(str, str2));
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "password");
    }
}
