package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k53 {

    @dza
    public static final a c = new a(null);

    @dza
    public final String a;

    @dza
    public final Bundle b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public final k53 createFrom(@dza String str, @dza Bundle bundle) {
            t08.checkNotNullParameter(str, "type");
            t08.checkNotNullParameter(bundle, "data");
            try {
                if (t08.areEqual(str, p1c.g)) {
                    return u53.d.createFrom$credentials_release(bundle);
                }
                if (t08.areEqual(str, z0d.f)) {
                    return y53.e.createFrom$credentials_release(bundle);
                }
                throw new mj6();
            } catch (mj6 unused) {
                return new o53(str, bundle);
            }
        }

        private a() {
        }
    }

    public k53(@dza String str, @dza Bundle bundle) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "data");
        this.a = str;
        this.b = bundle;
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY})
    public static final k53 createFrom(@dza String str, @dza Bundle bundle) {
        return c.createFrom(str, bundle);
    }

    @dza
    public final Bundle getData() {
        return this.b;
    }

    @dza
    public final String getType() {
        return this.a;
    }
}
