package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class wv6 extends dc3 {

    @dza
    public static final b k = new b(null);

    @dza
    public static final String l = "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL";

    @dza
    public static final String m = "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL";

    @dza
    public static final String n = "com.google.android.libraries.identity.googleid.BUNDLE_KEY_GOOGLE_ID_TOKEN_SUBTYPE";

    @dza
    public final String d;

    @dza
    public final String e;

    @k1b
    public final String f;

    @k1b
    public final String g;

    @k1b
    public final String h;

    @k1b
    public final Uri i;

    @k1b
    public final String j;

    public static final class a {

        @dza
        public String a = "";

        @dza
        public String b = "";

        @k1b
        public String c;

        @k1b
        public String d;

        @k1b
        public String e;

        @k1b
        public Uri f;

        @k1b
        public String g;

        @dza
        public final wv6 build() {
            return new wv6(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        @dza
        public final a setDisplayName(@k1b String str) {
            this.c = str;
            return this;
        }

        @dza
        public final a setFamilyName(@k1b String str) {
            this.d = str;
            return this;
        }

        @dza
        public final a setGivenName(@k1b String str) {
            this.e = str;
            return this;
        }

        @dza
        public final a setId(@kya String str) {
            t08.checkNotNullParameter(str, "id");
            this.a = str;
            return this;
        }

        @dza
        public final a setIdToken(@kya String str) {
            t08.checkNotNullParameter(str, "idToken");
            this.b = str;
            return this;
        }

        @dza
        public final a setPhoneNumber(@k1b String str) {
            this.g = str;
            return this;
        }

        @dza
        public final a setProfilePictureUri(@k1b Uri uri) {
            this.f = uri;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        @lb8
        @dza
        public final wv6 createFrom(@kya Bundle bundle) throws yv6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
                String string2 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
                String string3 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
                String string4 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
                String string5 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
                Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
                String string6 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
                t08.checkNotNull(string);
                t08.checkNotNull(string2);
                return new wv6(string, string2, string3, string4, string5, uri, string6);
            } catch (Exception e) {
                throw new yv6(e);
            }
        }

        public /* synthetic */ b(@kya oo3 oo3Var) {
        }
    }

    public wv6(@kya String str, @kya String str2, @k1b String str3, @k1b String str4, @k1b String str5, @k1b Uri uri, @k1b String str6) {
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "idToken");
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "idToken");
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", str);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", str2);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str3);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str4);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str5);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str6);
        bundle.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
        super(l, bundle);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = uri;
        this.j = str6;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("id should not be empty");
        }
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("idToken should not be empty");
        }
    }

    @lb8
    @dza
    public static final wv6 createFrom(@kya Bundle bundle) {
        return k.createFrom(bundle);
    }

    @l1b
    public final String getDisplayName() {
        return this.f;
    }

    @l1b
    public final String getFamilyName() {
        return this.g;
    }

    @l1b
    public final String getGivenName() {
        return this.h;
    }

    @dza
    public final String getId() {
        return this.d;
    }

    @dza
    public final String getIdToken() {
        return this.e;
    }

    @l1b
    public final String getPhoneNumber() {
        return this.j;
    }

    @l1b
    public final Uri getProfilePictureUri() {
        return this.i;
    }
}
