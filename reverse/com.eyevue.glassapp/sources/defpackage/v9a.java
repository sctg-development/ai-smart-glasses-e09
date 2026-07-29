package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@u55
public final class v9a {
    public static final int c = 0;

    @dza
    public final String a;

    @dza
    public static final a b = new a(null);

    @dza
    public static final v9a d = new v9a("text/*");

    @dza
    public static final v9a e = new v9a("text/plain");

    @dza
    public static final v9a f = new v9a("text/html");

    @dza
    public static final v9a g = new v9a("image/*");

    @dza
    public static final v9a h = new v9a("*/*");

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final v9a getAll() {
            return v9a.h;
        }

        @dza
        public final v9a getHtmlText() {
            return v9a.f;
        }

        @dza
        public final v9a getImage() {
            return v9a.g;
        }

        @dza
        public final v9a getPlainText() {
            return v9a.e;
        }

        @dza
        public final v9a getText() {
            return v9a.d;
        }

        private a() {
        }
    }

    public v9a(@dza String str) {
        this.a = str;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v9a) {
            return t08.areEqual(this.a, ((v9a) obj).a);
        }
        return false;
    }

    @dza
    public final String getRepresentation() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "MediaType(representation='" + this.a + "')";
    }
}
