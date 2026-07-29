package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class eu8 {
    public static final int a = 0;

    @ddf(parameters = 0)
    public static final class a extends eu8 {
        public static final int e = 8;

        @dza
        public final String b;

        @k1b
        public final n5g c;

        @k1b
        public final hu8 d;

        public /* synthetic */ a(String str, n5g n5gVar, hu8 hu8Var, int i, oo3 oo3Var) {
            this(str, (i & 2) != 0 ? null : n5gVar, hu8Var);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.b, aVar.b) && t08.areEqual(getStyles(), aVar.getStyles()) && t08.areEqual(getLinkInteractionListener(), aVar.getLinkInteractionListener());
        }

        @Override // defpackage.eu8
        @k1b
        public hu8 getLinkInteractionListener() {
            return this.d;
        }

        @Override // defpackage.eu8
        @k1b
        public n5g getStyles() {
            return this.c;
        }

        @dza
        public final String getTag() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = this.b.hashCode() * 31;
            n5g styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            hu8 linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        @dza
        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.b + ')';
        }

        public a(@dza String str, @k1b n5g n5gVar, @k1b hu8 hu8Var) {
            super(null);
            this.b = str;
            this.c = n5gVar;
            this.d = hu8Var;
        }
    }

    @ddf(parameters = 0)
    public static final class b extends eu8 {
        public static final int e = 8;

        @dza
        public final String b;

        @k1b
        public final n5g c;

        @k1b
        public final hu8 d;

        public /* synthetic */ b(String str, n5g n5gVar, hu8 hu8Var, int i, oo3 oo3Var) {
            this(str, (i & 2) != 0 ? null : n5gVar, (i & 4) != 0 ? null : hu8Var);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(this.b, bVar.b) && t08.areEqual(getStyles(), bVar.getStyles()) && t08.areEqual(getLinkInteractionListener(), bVar.getLinkInteractionListener());
        }

        @Override // defpackage.eu8
        @k1b
        public hu8 getLinkInteractionListener() {
            return this.d;
        }

        @Override // defpackage.eu8
        @k1b
        public n5g getStyles() {
            return this.c;
        }

        @dza
        public final String getUrl() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = this.b.hashCode() * 31;
            n5g styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            hu8 linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        @dza
        public String toString() {
            return "LinkAnnotation.Url(url=" + this.b + ')';
        }

        public b(@dza String str, @k1b n5g n5gVar, @k1b hu8 hu8Var) {
            super(null);
            this.b = str;
            this.c = n5gVar;
            this.d = hu8Var;
        }
    }

    public /* synthetic */ eu8(oo3 oo3Var) {
        this();
    }

    @k1b
    public abstract hu8 getLinkInteractionListener();

    @k1b
    public abstract n5g getStyles();

    private eu8() {
    }
}
