package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n63 {

    @dza
    public static final a g = new a(null);

    @dza
    public static final String h = "androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED";

    @dza
    public final String a;

    @dza
    public final Bundle b;

    @dza
    public final Bundle c;
    public final boolean d;
    public final boolean e;

    @dza
    public final Set<ComponentName> f;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public final n63 createFrom(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @dza Set<ComponentName> set) {
            t08.checkNotNullParameter(str, "type");
            t08.checkNotNullParameter(bundle, "requestData");
            t08.checkNotNullParameter(bundle2, "candidateQueryData");
            t08.checkNotNullParameter(set, "allowedProviders");
            try {
                if (t08.areEqual(str, p1c.g)) {
                    return ls6.j.createFrom$credentials_release(bundle, set, bundle2);
                }
                if (!t08.areEqual(str, z0d.f)) {
                    throw new mj6();
                }
                String string = bundle.getString(z0d.g);
                if (string != null && string.hashCode() == -613058807 && string.equals(os6.n)) {
                    return os6.k.createFrom$credentials_release(bundle, set, bundle2);
                }
                throw new mj6();
            } catch (mj6 unused) {
                return new vr6(str, bundle, bundle2, z, bundle.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false), set);
            }
        }

        public final boolean extractAutoSelectValue$credentials_release(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "data");
            return bundle.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED");
        }

        private a() {
        }
    }

    public n63(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, boolean z2, @dza Set<ComponentName> set) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "requestData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(set, "allowedProviders");
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = z;
        this.e = z2;
        this.f = set;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z2);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z2);
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY})
    public static final n63 createFrom(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @dza Set<ComponentName> set) {
        return g.createFrom(str, bundle, bundle2, z, set);
    }

    @dza
    public final Set<ComponentName> getAllowedProviders() {
        return this.f;
    }

    @dza
    public final Bundle getCandidateQueryData() {
        return this.c;
    }

    @dza
    public final Bundle getRequestData() {
        return this.b;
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
}
