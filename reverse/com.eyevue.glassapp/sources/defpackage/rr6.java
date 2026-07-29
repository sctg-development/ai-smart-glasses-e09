package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nGetCredentialRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetCredentialRequest.kt\nandroidx/credentials/GetCredentialRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
public final class rr6 {

    @dza
    public static final b f = new b(null);

    @dza
    public static final String g = "androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS";

    @dza
    public static final String h = "androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI";

    @dza
    public static final String i = "androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME";

    @dza
    public final List<n63> a;

    @k1b
    public final String b;
    public final boolean c;

    @k1b
    public final ComponentName d;
    public final boolean e;

    public static final class a {

        @dza
        public List<n63> a = new ArrayList();

        @k1b
        public String b;
        public boolean c;
        public boolean d;

        @k1b
        public ComponentName e;

        @dza
        public final a addCredentialOption(@dza n63 n63Var) {
            t08.checkNotNullParameter(n63Var, "credentialOption");
            this.a.add(n63Var);
            return this;
        }

        @dza
        public final rr6 build() {
            return new rr6(d92.toList(this.a), this.b, this.c, this.e, this.d);
        }

        @dza
        public final a setCredentialOptions(@dza List<? extends n63> list) {
            t08.checkNotNullParameter(list, "credentialOptions");
            this.a = d92.toMutableList((Collection) list);
            return this;
        }

        @dza
        public final a setOrigin(@dza String str) {
            t08.checkNotNullParameter(str, "origin");
            this.b = str;
            return this;
        }

        @dza
        public final a setPreferIdentityDocUi(boolean z) {
            this.c = z;
            return this;
        }

        @dza
        public final a setPreferImmediatelyAvailableCredentials(boolean z) {
            this.d = z;
            return this;
        }

        @dza
        public final a setPreferUiBrandingComponentName(@k1b ComponentName componentName) {
            this.e = componentName;
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public final rr6 createFrom(@dza List<? extends n63> list, @k1b String str, @dza Bundle bundle) throws mj6 {
            t08.checkNotNullParameter(list, "credentialOptions");
            t08.checkNotNullParameter(bundle, "data");
            try {
                boolean z = bundle.getBoolean(rr6.h);
                a preferImmediatelyAvailableCredentials = new a().setCredentialOptions(list).setPreferIdentityDocUi(z).setPreferUiBrandingComponentName((ComponentName) bundle.getParcelable(rr6.i)).setPreferImmediatelyAvailableCredentials(bundle.getBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS"));
                if (str != null) {
                    preferImmediatelyAvailableCredentials.setOrigin(str);
                }
                return preferImmediatelyAvailableCredentials.build();
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public final Bundle toRequestDataBundle(@dza rr6 rr6Var) {
            t08.checkNotNullParameter(rr6Var, "request");
            Bundle bundle = new Bundle();
            bundle.putBoolean(rr6.h, rr6Var.getPreferIdentityDocUi());
            bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", rr6Var.preferImmediatelyAvailableCredentials());
            bundle.putParcelable(rr6.i, rr6Var.getPreferUiBrandingComponentName());
            return bundle;
        }

        private b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public rr6(@dza List<? extends n63> list) {
        this(list, null, false, null, false, 30, null);
        t08.checkNotNullParameter(list, "credentialOptions");
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY})
    public static final rr6 createFrom(@dza List<? extends n63> list, @k1b String str, @dza Bundle bundle) {
        return f.createFrom(list, str, bundle);
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY})
    public static final Bundle toRequestDataBundle(@dza rr6 rr6Var) {
        return f.toRequestDataBundle(rr6Var);
    }

    @dza
    public final List<n63> getCredentialOptions() {
        return this.a;
    }

    @k1b
    public final String getOrigin() {
        return this.b;
    }

    public final boolean getPreferIdentityDocUi() {
        return this.c;
    }

    @k1b
    public final ComponentName getPreferUiBrandingComponentName() {
        return this.d;
    }

    @fb8(name = "preferImmediatelyAvailableCredentials")
    public final boolean preferImmediatelyAvailableCredentials() {
        return this.e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public rr6(@dza List<? extends n63> list, @k1b String str) {
        this(list, str, false, null, false, 28, null);
        t08.checkNotNullParameter(list, "credentialOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public rr6(@dza List<? extends n63> list, @k1b String str, boolean z) {
        this(list, str, z, null, false, 24, null);
        t08.checkNotNullParameter(list, "credentialOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public rr6(@dza List<? extends n63> list, @k1b String str, boolean z, @k1b ComponentName componentName) {
        this(list, str, z, componentName, false, 16, null);
        t08.checkNotNullParameter(list, "credentialOptions");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public rr6(@dza List<? extends n63> list, @k1b String str, boolean z, @k1b ComponentName componentName, boolean z2) {
        t08.checkNotNullParameter(list, "credentialOptions");
        this.a = list;
        this.b = str;
        this.c = z;
        this.d = componentName;
        this.e = z2;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("credentialOptions should not be empty");
        }
    }

    public /* synthetic */ rr6(List list, String str, boolean z, ComponentName componentName, boolean z2, int i2, oo3 oo3Var) {
        this(list, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : componentName, (i2 & 16) != 0 ? false : z2);
    }
}
