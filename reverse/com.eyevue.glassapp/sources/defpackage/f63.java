package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f63 {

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
        public final f63 createFrom(@dza String str, @dza Bundle bundle) {
            t08.checkNotNullParameter(str, "type");
            t08.checkNotNullParameter(bundle, "data");
            try {
                if (t08.areEqual(str, p1c.g)) {
                    return p1c.f.createFrom$credentials_release(bundle);
                }
                if (t08.areEqual(str, z0d.f)) {
                    return z0d.e.createFrom$credentials_release(bundle);
                }
                throw new mj6();
            } catch (mj6 unused) {
                return new dc3(str, bundle);
            }
        }

        private a() {
        }
    }

    public f63(@dza String str, @dza Bundle bundle) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "data");
        this.a = str;
        this.b = bundle;
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY})
    public static final f63 createFrom(@dza String str, @dza Bundle bundle) {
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
