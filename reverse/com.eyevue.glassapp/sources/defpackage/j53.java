package defpackage;

import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j53 {

    @dza
    public static final a i = new a(null);

    @dza
    @fpd({fpd.a.LIBRARY})
    public static final String j = "androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS";

    @dza
    @fpd({fpd.a.LIBRARY})
    public static final String k = "androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED";

    @dza
    public final String a;

    @dza
    public final Bundle b;

    @dza
    public final Bundle c;
    public final boolean d;
    public final boolean e;

    @dza
    public final b f;

    @k1b
    public final String g;
    public final boolean h;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ j53 createFrom$default(a aVar, String str, Bundle bundle, Bundle bundle2, boolean z, String str2, int i, Object obj) {
            if ((i & 16) != 0) {
                str2 = null;
            }
            return aVar.createFrom(str, bundle, bundle2, z, str2);
        }

        @smd(23)
        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        public final j53 createFrom(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @k1b String str2) {
            t08.checkNotNullParameter(str, "type");
            t08.checkNotNullParameter(bundle, "credentialData");
            t08.checkNotNullParameter(bundle2, "candidateQueryData");
            try {
                if (t08.areEqual(str, p1c.g)) {
                    return t53.n.createFrom$credentials_release(bundle, str2, bundle2);
                }
                if (!t08.areEqual(str, z0d.f)) {
                    throw new mj6();
                }
                String string = bundle.getString(z0d.g);
                if (string != null && string.hashCode() == 589054771 && string.equals(x53.q)) {
                    return x53.n.createFrom$credentials_release(bundle, str2, bundle2);
                }
                throw new mj6();
            } catch (mj6 unused) {
                b fromCredentialDataBundle = b.e.parseFromCredentialDataBundle(bundle);
                if (fromCredentialDataBundle == null) {
                    return null;
                }
                return new n53(str, bundle, bundle2, z, fromCredentialDataBundle, bundle.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), str2, bundle.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false));
            }
        }

        private a() {
        }
    }

    @p9f({"SMAP\nCreateCredentialRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateCredentialRequest.kt\nandroidx/credentials/CreateCredentialRequest$DisplayInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n1#2:262\n*E\n"})
    public static final class b {

        @dza
        public static final a e = new a(null);

        @dza
        @fpd({fpd.a.LIBRARY})
        public static final String f = "androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO";

        @dza
        @fpd({fpd.a.LIBRARY})
        public static final String g = "androidx.credentials.BUNDLE_KEY_USER_ID";

        @dza
        public static final String h = "androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME";

        @dza
        @fpd({fpd.a.LIBRARY})
        public static final String i = "androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON";

        @dza
        public static final String j = "androidx.credentials.BUNDLE_KEY_DEFAULT_PROVIDER";

        @dza
        public final CharSequence a;

        @k1b
        public final CharSequence b;

        @k1b
        public final Icon c;

        @k1b
        public final String d;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @smd(23)
            @fpd({fpd.a.LIBRARY})
            @k1b
            @lb8
            public final b parseFromCredentialDataBundle(@dza Bundle bundle) {
                t08.checkNotNullParameter(bundle, svg.h.c);
                try {
                    Bundle bundle2 = bundle.getBundle(b.f);
                    t08.checkNotNull(bundle2);
                    CharSequence charSequence = bundle2.getCharSequence(b.g);
                    CharSequence charSequence2 = bundle2.getCharSequence(b.h);
                    Icon icon = (Icon) bundle2.getParcelable(b.i);
                    String string = bundle2.getString(b.j);
                    t08.checkNotNull(charSequence);
                    return new b(charSequence, charSequence2, icon, string);
                } catch (Exception unused) {
                    return null;
                }
            }

            private a() {
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        @gb8
        public b(@dza CharSequence charSequence) {
            this(charSequence, (CharSequence) null, 2, (oo3) (0 == true ? 1 : 0));
            t08.checkNotNullParameter(charSequence, "userId");
        }

        @smd(23)
        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        public static final b parseFromCredentialDataBundle(@dza Bundle bundle) {
            return e.parseFromCredentialDataBundle(bundle);
        }

        @fpd({fpd.a.LIBRARY})
        @k1b
        public final Icon getCredentialTypeIcon() {
            return this.c;
        }

        @fpd({fpd.a.LIBRARY})
        @k1b
        public final String getPreferDefaultProvider() {
            return this.d;
        }

        @k1b
        public final CharSequence getUserDisplayName() {
            return this.b;
        }

        @dza
        public final CharSequence getUserId() {
            return this.a;
        }

        @smd(23)
        @dza
        @fpd({fpd.a.LIBRARY})
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putCharSequence(g, this.a);
            if (!TextUtils.isEmpty(this.b)) {
                bundle.putCharSequence(h, this.b);
            }
            if (!TextUtils.isEmpty(this.d)) {
                bundle.putString(j, this.d);
            }
            return bundle;
        }

        public b(@dza CharSequence charSequence, @k1b CharSequence charSequence2, @k1b Icon icon, @k1b String str) {
            t08.checkNotNullParameter(charSequence, "userId");
            this.a = charSequence;
            this.b = charSequence2;
            this.c = icon;
            this.d = str;
            if (charSequence.length() <= 0) {
                throw new IllegalArgumentException("userId should not be empty");
            }
        }

        public /* synthetic */ b(CharSequence charSequence, CharSequence charSequence2, int i2, oo3 oo3Var) {
            this(charSequence, (i2 & 2) != 0 ? null : charSequence2);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @gb8
        public b(@dza CharSequence charSequence, @k1b CharSequence charSequence2) {
            this(charSequence, charSequence2, (Icon) null, (String) null);
            t08.checkNotNullParameter(charSequence, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@dza CharSequence charSequence, @k1b CharSequence charSequence2, @k1b String str) {
            this(charSequence, charSequence2, (Icon) null, str);
            t08.checkNotNullParameter(charSequence, "userId");
        }
    }

    public j53(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, boolean z2, @dza b bVar, @k1b String str2, boolean z3) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "credentialData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(bVar, "displayInfo");
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = z;
        this.e = z2;
        this.f = bVar;
        this.g = str2;
        this.h = z3;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z2);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z3);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z2);
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY})
    @k1b
    @lb8
    public static final j53 createFrom(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @k1b String str2) {
        return i.createFrom(str, bundle, bundle2, z, str2);
    }

    @dza
    public final Bundle getCandidateQueryData() {
        return this.c;
    }

    @dza
    public final Bundle getCredentialData() {
        return this.b;
    }

    @dza
    public final b getDisplayInfo() {
        return this.f;
    }

    @k1b
    public final String getOrigin() {
        return this.g;
    }

    @dza
    public final String getType() {
        return this.a;
    }

    public final boolean isAutoSelectAllowed() {
        return this.e;
    }

    public final boolean isSystemProviderRequired() {
        return this.d;
    }

    @fb8(name = "preferImmediatelyAvailableCredentials")
    public final boolean preferImmediatelyAvailableCredentials() {
        return this.h;
    }
}
