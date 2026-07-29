package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCreatePasswordRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePasswordRequest.kt\nandroidx/credentials/CreatePasswordRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
public final class t53 extends j53 {

    @dza
    public static final a n = new a(null);

    @dza
    @fpd({fpd.a.LIBRARY})
    public static final String o = "androidx.credentials.BUNDLE_KEY_ID";

    @dza
    @fpd({fpd.a.LIBRARY})
    public static final String p = "androidx.credentials.BUNDLE_KEY_PASSWORD";

    @dza
    public final String l;

    @dza
    public final String m;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @smd(23)
        @dza
        public final t53 createFrom$credentials_release(@dza Bundle bundle, @k1b String str, @dza Bundle bundle2) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            t08.checkNotNullParameter(bundle2, "candidateQueryData");
            try {
                String string = bundle.getString("androidx.credentials.BUNDLE_KEY_ID");
                t08.checkNotNull(string);
                String string2 = bundle.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                t08.checkNotNull(string2);
                j53.b fromCredentialDataBundle = j53.b.e.parseFromCredentialDataBundle(bundle);
                if (fromCredentialDataBundle == null) {
                    fromCredentialDataBundle = new j53.b(string, null);
                }
                boolean z = bundle.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
                return new t53(string, string2, bundle.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), fromCredentialDataBundle, str, z, bundle, bundle2, null);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        public final Bundle toCandidateDataBundle$credentials_release() {
            return new Bundle();
        }

        @lb8
        @dza
        public final Bundle toCredentialDataBundle$credentials_release(@dza String str, @dza String str2) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public t53(@dza String str, @dza String str2) {
        this(str, str2, null, false, false, 28, null);
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "password");
    }

    @dza
    public final String getId() {
        return this.l;
    }

    @dza
    public final String getPassword() {
        return this.m;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public t53(@dza String str, @dza String str2, @k1b String str3) {
        this(str, str2, str3, false, false, 24, null);
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "password");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public t53(@dza String str, @dza String str2, @k1b String str3, boolean z) {
        this(str, str2, str3, z, false, 16, null);
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "password");
    }

    public /* synthetic */ t53(String str, String str2, boolean z, j53.b bVar, String str3, boolean z2, Bundle bundle, Bundle bundle2, oo3 oo3Var) {
        this(str, str2, z, bVar, str3, z2, bundle, bundle2);
    }

    public /* synthetic */ t53(String str, String str2, boolean z, j53.b bVar, String str3, boolean z2, Bundle bundle, Bundle bundle2, int i, oo3 oo3Var) {
        this(str, str2, z, bVar, (i & 16) != 0 ? null : str3, z2, (i & 64) != 0 ? n.toCredentialDataBundle$credentials_release(str, str2) : bundle, (i & 128) != 0 ? n.toCandidateDataBundle$credentials_release() : bundle2);
    }

    private t53(String str, String str2, boolean z, j53.b bVar, String str3, boolean z2, Bundle bundle, Bundle bundle2) {
        super(p1c.g, bundle, bundle2, false, z, bVar, str3, z2);
        this.l = str;
        this.m = str2;
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("password should not be empty");
        }
    }

    public /* synthetic */ t53(String str, String str2, String str3, boolean z, boolean z2, int i, oo3 oo3Var) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public t53(@dza String str, @dza String str2, @k1b String str3, boolean z, boolean z2) {
        this(str, str2, z2, new j53.b(str, null), str3, z, null, null, u0d.x, null);
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "password");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t53(@dza String str, @dza String str2, @k1b String str3, @k1b String str4, boolean z, boolean z2) {
        this(str, str2, z2, new j53.b(str, null, str4), str3, z, null, null, u0d.x, null);
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "password");
    }
}
