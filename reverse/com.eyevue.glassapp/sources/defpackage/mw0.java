package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mw0 {

    @dza
    public static final a d = new a(null);

    @dza
    public final String a;

    @dza
    public final String b;

    @dza
    public final Bundle c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final mw0 createFrom$credentials_release(@dza String str, @dza String str2, @dza Bundle bundle) {
            t08.checkNotNullParameter(str, "id");
            t08.checkNotNullParameter(str2, "type");
            t08.checkNotNullParameter(bundle, "candidateQueryData");
            if (t08.areEqual(str2, p1c.g)) {
                return fy0.f.createFrom$credentials_release(bundle, str);
            }
            return t08.areEqual(str2, z0d.f) ? gy0.g.createFrom$credentials_release(bundle, str) : new ey0(str, str2, bundle);
        }

        private a() {
        }
    }

    public mw0(@dza String str, @dza String str2, @dza Bundle bundle) {
        t08.checkNotNullParameter(str, "id");
        t08.checkNotNullParameter(str2, "type");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        this.a = str;
        this.b = str2;
        this.c = bundle;
    }

    @dza
    public final Bundle getCandidateQueryData() {
        return this.c;
    }

    @dza
    public final String getId() {
        return this.a;
    }

    @dza
    public final String getType() {
        return this.b;
    }
}
