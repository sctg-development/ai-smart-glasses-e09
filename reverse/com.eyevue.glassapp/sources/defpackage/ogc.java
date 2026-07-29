package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ogc {
    public static final int b = 0;

    @dza
    public static final a a = new a(null);

    @dza
    public static final ogc c = new ogc();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final ogc getDefault() {
            return ogc.c;
        }

        private a() {
        }
    }

    public boolean equals(@k1b Object obj) {
        return this == obj || (obj instanceof ogc);
    }

    public int hashCode() {
        return super.hashCode();
    }

    @dza
    public final ogc merge(@k1b ogc ogcVar) {
        return this;
    }

    @dza
    public String toString() {
        return "PlatformSpanStyle()";
    }
}
