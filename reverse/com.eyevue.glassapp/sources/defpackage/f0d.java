package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f0d {

    @dza
    public static final a c = new a(null);

    @dza
    public final List<n63> a;

    @dza
    public final bn1 b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final f0d createFrom$credentials_release(@dza List<? extends n63> list, @dza bn1 bn1Var) {
            t08.checkNotNullParameter(list, "options");
            t08.checkNotNullParameter(bn1Var, "callingAppInfo");
            return new f0d(list, bn1Var);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f0d(@dza List<? extends n63> list, @dza bn1 bn1Var) {
        t08.checkNotNullParameter(list, "credentialOptions");
        t08.checkNotNullParameter(bn1Var, "callingAppInfo");
        this.a = list;
        this.b = bn1Var;
    }

    @dza
    public final bn1 getCallingAppInfo() {
        return this.b;
    }

    @dza
    public final List<n63> getCredentialOptions() {
        return this.a;
    }
}
