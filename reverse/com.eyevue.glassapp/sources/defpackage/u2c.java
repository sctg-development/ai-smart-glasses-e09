package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class u2c {

    @dza
    public static final a b = new a(null);
    public static final int c = m4577constructorimpl(0);
    public static final int d = m4577constructorimpl(1);
    public static final int e = m4577constructorimpl(2);
    public static final int f = m4577constructorimpl(3);
    public static final int g = m4577constructorimpl(4);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getDifference-b3I0S0c, reason: not valid java name */
        public final int m4583getDifferenceb3I0S0c() {
            return u2c.c;
        }

        /* JADX INFO: renamed from: getIntersect-b3I0S0c, reason: not valid java name */
        public final int m4584getIntersectb3I0S0c() {
            return u2c.d;
        }

        /* JADX INFO: renamed from: getReverseDifference-b3I0S0c, reason: not valid java name */
        public final int m4585getReverseDifferenceb3I0S0c() {
            return u2c.g;
        }

        /* JADX INFO: renamed from: getUnion-b3I0S0c, reason: not valid java name */
        public final int m4586getUnionb3I0S0c() {
            return u2c.e;
        }

        /* JADX INFO: renamed from: getXor-b3I0S0c, reason: not valid java name */
        public final int m4587getXorb3I0S0c() {
            return u2c.f;
        }

        private a() {
        }
    }

    private /* synthetic */ u2c(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u2c m4576boximpl(int i) {
        return new u2c(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4577constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4578equalsimpl(int i, Object obj) {
        return (obj instanceof u2c) && i == ((u2c) obj).m4582unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4579equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4580hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4581toStringimpl(int i) {
        if (m4579equalsimpl0(i, c)) {
            return "Difference";
        }
        if (m4579equalsimpl0(i, d)) {
            return "Intersect";
        }
        if (m4579equalsimpl0(i, e)) {
            return "Union";
        }
        if (m4579equalsimpl0(i, f)) {
            return "Xor";
        }
        return m4579equalsimpl0(i, g) ? "ReverseDifference" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4578equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4580hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4581toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4582unboximpl() {
        return this.a;
    }
}
