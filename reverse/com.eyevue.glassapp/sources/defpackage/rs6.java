package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class rs6 extends vr6 {

    @dza
    public static final b l = new b(null);

    @dza
    public final String i;

    @k1b
    public final String j;

    @k1b
    public final String k;

    public static final class a {

        @dza
        public final String a;

        @k1b
        public String b;

        @k1b
        public String c;

        public a(@kya String str) {
            t08.checkNotNullParameter(str, "serverClientId");
            this.a = str;
        }

        @dza
        public final rs6 build() {
            return new rs6(this.a, this.b, this.c);
        }

        @dza
        public final a setHostedDomainFilter(@kya String str) {
            t08.checkNotNullParameter(str, "hostedDomainFilter");
            this.b = str;
            return this;
        }

        @dza
        public final a setNonce(@k1b String str) {
            this.c = str;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        @lb8
        @dza
        public static final Bundle zza(@kya String str, @k1b String str2, @k1b String str3, boolean z) {
            t08.checkNotNullParameter(str, "serverClientId");
            Bundle bundle = new Bundle();
            bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_SERVER_CLIENT_ID", str);
            bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_NONCE", str3);
            bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_HOSTED_DOMAIN_FILTER", str2);
            bundle.putBoolean("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_AUTO_SELECT_ENABLED", true);
            bundle.putString(wv6.n, wv6.m);
            return bundle;
        }

        @lb8
        @dza
        public final rs6 createFrom(@kya Bundle bundle) throws yv6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_SERVER_CLIENT_ID");
                t08.checkNotNull(string);
                return new rs6(string, bundle.getString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_HOSTED_DOMAIN_FILTER"), bundle.getString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_NONCE"));
            } catch (Exception e) {
                throw new yv6(e);
            }
        }

        public /* synthetic */ b(@kya oo3 oo3Var) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs6(@kya String str, @k1b String str2, @k1b String str3) {
        super(wv6.l, b.zza(str, str2, str3, true), b.zza(str, str2, str3, true), true, true, null, 32, null);
        t08.checkNotNullParameter(str, "serverClientId");
        this.i = str;
        this.j = str2;
        this.k = str3;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("serverClientId should not be empty");
        }
    }

    @lb8
    @dza
    public static final rs6 createFrom(@kya Bundle bundle) {
        return l.createFrom(bundle);
    }

    @l1b
    public final String getHostedDomainFilter() {
        return this.j;
    }

    @l1b
    public final String getNonce() {
        return this.k;
    }

    @dza
    public final String getServerClientId() {
        return this.i;
    }
}
