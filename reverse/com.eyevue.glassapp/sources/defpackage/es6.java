package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class es6 extends vr6 {

    @dza
    public static final b p = new b(null);

    @dza
    public final String i;

    @k1b
    public final String j;
    public final boolean k;

    @k1b
    public final String l;

    @k1b
    public final List m;
    public final boolean n;
    public final boolean o;

    public static final class a {

        @k1b
        public String b;

        @k1b
        public String c;
        public boolean e;
        public boolean f;

        @k1b
        public List g;

        @dza
        public String a = "";
        public boolean d = true;

        @dza
        public final a associateLinkedAccounts(@kya String str, @k1b List<String> list) {
            t08.checkNotNullParameter(str, "linkedServiceId");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("linkedServiceId must be provided if you want to associate linked accounts.");
            }
            this.b = str;
            this.g = list != null ? d92.toList(list) : null;
            return this;
        }

        @dza
        public final es6 build() {
            return new es6(this.a, this.c, this.d, this.b, this.g, this.e, this.f);
        }

        @dza
        public final a setAutoSelectEnabled(boolean z) {
            this.f = z;
            return this;
        }

        @dza
        public final a setFilterByAuthorizedAccounts(boolean z) {
            this.d = z;
            return this;
        }

        @dza
        public final a setNonce(@k1b String str) {
            this.c = str;
            return this;
        }

        @dza
        public final a setRequestVerifiedPhoneNumber(boolean z) {
            this.e = z;
            return this;
        }

        @dza
        public final a setServerClientId(@kya String str) {
            t08.checkNotNullParameter(str, "serverClientId");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("serverClientId should not be empty");
            }
            this.a = str;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        @lb8
        @dza
        public static final Bundle zza(@kya String str, @k1b String str2, boolean z, @k1b String str3, @k1b List list, boolean z2, boolean z3) {
            t08.checkNotNullParameter(str, "serverClientId");
            Bundle bundle = new Bundle();
            bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_SERVER_CLIENT_ID", str);
            bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_NONCE", str2);
            bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FILTER_BY_AUTHORIZED_ACCOUNTS", z);
            bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_LINKED_SERVICE_ID", str3);
            bundle.putStringArrayList("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN_DEPOSITION_SCOPES", list == null ? null : new ArrayList<>(list));
            bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_REQUEST_VERIFIED_PHONE_NUMBER", z2);
            bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_AUTO_SELECT_ENABLED", z3);
            return bundle;
        }

        @lb8
        @dza
        public final es6 createFrom(@kya Bundle bundle) throws yv6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_SERVER_CLIENT_ID");
                t08.checkNotNull(string);
                return new es6(string, bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_NONCE"), bundle.getBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FILTER_BY_AUTHORIZED_ACCOUNTS", true), bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_LINKED_SERVICE_ID"), bundle.getStringArrayList("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN_DEPOSITION_SCOPES"), bundle.getBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_REQUEST_VERIFIED_PHONE_NUMBER", false), bundle.getBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_AUTO_SELECT_ENABLED", false));
            } catch (Exception e) {
                throw new yv6(e);
            }
        }

        public /* synthetic */ b(@kya oo3 oo3Var) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es6(@kya String str, @k1b String str2, boolean z, @k1b String str3, @k1b List<String> list, boolean z2, boolean z3) {
        super(wv6.l, b.zza(str, str2, z, str3, list, z2, z3), b.zza(str, str2, z, str3, list, z2, z3), true, z3, null, 32, null);
        t08.checkNotNullParameter(str, "serverClientId");
        this.i = str;
        this.j = str2;
        this.k = z;
        this.l = str3;
        this.m = list;
        this.n = z2;
        this.o = z3;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("serverClientId should not be empty");
        }
        if (z && z2) {
            throw new IllegalArgumentException("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true;  the Verified Phone Number feature only works in sign-ups.");
        }
    }

    @lb8
    @dza
    public static final es6 createFrom(@kya Bundle bundle) {
        return p.createFrom(bundle);
    }

    public final boolean getAutoSelectEnabled() {
        return this.o;
    }

    public final boolean getFilterByAuthorizedAccounts() {
        return this.k;
    }

    @l1b
    public final List<String> getIdTokenDepositionScopes() {
        return this.m;
    }

    @l1b
    public final String getLinkedServiceId() {
        return this.l;
    }

    @l1b
    public final String getNonce() {
        return this.j;
    }

    public final boolean getRequestVerifiedPhoneNumber() {
        return this.n;
    }

    @dza
    public final String getServerClientId() {
        return this.i;
    }
}
