package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class j4g {
    public static final int d = 0;
    public final long a;
    public final long b;

    @dza
    public static final a c = new a(null);

    @dza
    public static final j4g e = new j4g(0, 0, 3, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getNone$annotations() {
        }

        @dza
        public final j4g getNone() {
            return j4g.e;
        }

        private a() {
        }
    }

    public /* synthetic */ j4g(long j, long j2, oo3 oo3Var) {
        this(j, j2);
    }

    /* JADX INFO: renamed from: copy-NB67dxo$default, reason: not valid java name */
    public static /* synthetic */ j4g m2415copyNB67dxo$default(j4g j4gVar, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = j4gVar.a;
        }
        if ((i & 2) != 0) {
            j2 = j4gVar.b;
        }
        return j4gVar.m2416copyNB67dxo(j, j2);
    }

    @dza
    /* JADX INFO: renamed from: copy-NB67dxo, reason: not valid java name */
    public final j4g m2416copyNB67dxo(long j, long j2) {
        return new j4g(j, j2, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4g)) {
            return false;
        }
        j4g j4gVar = (j4g) obj;
        return d7g.m1253equalsimpl0(this.a, j4gVar.a) && d7g.m1253equalsimpl0(this.b, j4gVar.b);
    }

    /* JADX INFO: renamed from: getFirstLine-XSAIIZE, reason: not valid java name */
    public final long m2417getFirstLineXSAIIZE() {
        return this.a;
    }

    /* JADX INFO: renamed from: getRestLine-XSAIIZE, reason: not valid java name */
    public final long m2418getRestLineXSAIIZE() {
        return this.b;
    }

    public int hashCode() {
        return (d7g.m1257hashCodeimpl(this.a) * 31) + d7g.m1257hashCodeimpl(this.b);
    }

    @dza
    public String toString() {
        return "TextIndent(firstLine=" + ((Object) d7g.m1263toStringimpl(this.a)) + ", restLine=" + ((Object) d7g.m1263toStringimpl(this.b)) + ')';
    }

    private j4g(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public /* synthetic */ j4g(long j, long j2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e7g.getSp(0) : j, (i & 2) != 0 ? e7g.getSp(0) : j2, null);
    }
}
