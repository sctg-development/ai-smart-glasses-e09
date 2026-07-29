package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class wc6 {

    @dza
    public static final a b = new a(null);
    public static final int c = m5015constructorimpl(0);
    public static final int d = m5015constructorimpl(1);
    public static final int e = m5015constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAsync-PKNRLFQ, reason: not valid java name */
        public final int m5021getAsyncPKNRLFQ() {
            return wc6.e;
        }

        /* JADX INFO: renamed from: getBlocking-PKNRLFQ, reason: not valid java name */
        public final int m5022getBlockingPKNRLFQ() {
            return wc6.c;
        }

        /* JADX INFO: renamed from: getOptionalLocal-PKNRLFQ, reason: not valid java name */
        public final int m5023getOptionalLocalPKNRLFQ() {
            return wc6.d;
        }

        private a() {
        }
    }

    private /* synthetic */ wc6(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ wc6 m5014boximpl(int i) {
        return new wc6(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m5015constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5016equalsimpl(int i, Object obj) {
        return (obj instanceof wc6) && i == ((wc6) obj).m5020unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5017equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5018hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5019toStringimpl(int i) {
        if (m5017equalsimpl0(i, c)) {
            return "Blocking";
        }
        if (m5017equalsimpl0(i, d)) {
            return "Optional";
        }
        if (m5017equalsimpl0(i, e)) {
            return "Async";
        }
        return "Invalid(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m5016equalsimpl(this.a, obj);
    }

    public final int getValue() {
        return this.a;
    }

    public int hashCode() {
        return m5018hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5019toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5020unboximpl() {
        return this.a;
    }
}
