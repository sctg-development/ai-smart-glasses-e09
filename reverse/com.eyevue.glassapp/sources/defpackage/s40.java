package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@f55
public final class s40 {

    @dza
    public static final a b = new a(null);
    public static final int c = m4260constructorimpl(5);
    public static final int d = m4260constructorimpl(4);
    public static final int e = m4260constructorimpl(0);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getArcAbove--9T-Mq4, reason: not valid java name */
        public final int m4266getArcAbove9TMq4() {
            return s40.c;
        }

        /* JADX INFO: renamed from: getArcBelow--9T-Mq4, reason: not valid java name */
        public final int m4267getArcBelow9TMq4() {
            return s40.d;
        }

        /* JADX INFO: renamed from: getArcLinear--9T-Mq4, reason: not valid java name */
        public final int m4268getArcLinear9TMq4() {
            return s40.e;
        }

        private a() {
        }
    }

    private /* synthetic */ s40(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ s40 m4259boximpl(int i) {
        return new s40(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4260constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4261equalsimpl(int i, Object obj) {
        return (obj instanceof s40) && i == ((s40) obj).m4265unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4262equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4263hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4264toStringimpl(int i) {
        return "ArcMode(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m4261equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4263hashCodeimpl(this.a);
    }

    public String toString() {
        return m4264toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4265unboximpl() {
        return this.a;
    }
}
