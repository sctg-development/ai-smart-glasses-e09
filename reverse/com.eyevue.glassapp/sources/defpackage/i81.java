package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class i81 {

    @dza
    public static final a b = new a(null);

    @dza
    public static final lpe c = m2262constructorimpl(zcd.getRectangleShape());

    @dza
    public static final lpe d = m2262constructorimpl(null);

    @k1b
    public final lpe a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        /* JADX INFO: renamed from: getRectangle---Goahg, reason: not valid java name */
        public final lpe m2268getRectangleGoahg() {
            return i81.c;
        }

        @dza
        /* JADX INFO: renamed from: getUnbounded---Goahg, reason: not valid java name */
        public final lpe m2269getUnboundedGoahg() {
            return i81.d;
        }

        private a() {
        }
    }

    private /* synthetic */ i81(lpe lpeVar) {
        this.a = lpeVar;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ i81 m2261boximpl(lpe lpeVar) {
        return new i81(lpeVar);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static lpe m2262constructorimpl(@k1b lpe lpeVar) {
        return lpeVar;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2263equalsimpl(lpe lpeVar, Object obj) {
        return (obj instanceof i81) && t08.areEqual(lpeVar, ((i81) obj).m2267unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2264equalsimpl0(lpe lpeVar, lpe lpeVar2) {
        return t08.areEqual(lpeVar, lpeVar2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2265hashCodeimpl(lpe lpeVar) {
        if (lpeVar == null) {
            return 0;
        }
        return lpeVar.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2266toStringimpl(lpe lpeVar) {
        return "BlurredEdgeTreatment(shape=" + lpeVar + ')';
    }

    public boolean equals(Object obj) {
        return m2263equalsimpl(this.a, obj);
    }

    @k1b
    public final lpe getShape() {
        return this.a;
    }

    public int hashCode() {
        return m2265hashCodeimpl(this.a);
    }

    public String toString() {
        return m2266toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ lpe m2267unboximpl() {
        return this.a;
    }
}
