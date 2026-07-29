package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class qdf {

    @dza
    public static final a b = new a(null);
    public static final int c = m3952constructorimpl(0);
    public static final int d = m3952constructorimpl(1);
    public static final int e = m3952constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getMorph-Ypspkwk, reason: not valid java name */
        public final int m3958getMorphYpspkwk() {
            return qdf.e;
        }

        /* JADX INFO: renamed from: getRotate-Ypspkwk, reason: not valid java name */
        public final int m3959getRotateYpspkwk() {
            return qdf.d;
        }

        /* JADX INFO: renamed from: getTranslate-Ypspkwk, reason: not valid java name */
        public final int m3960getTranslateYpspkwk() {
            return qdf.c;
        }

        private a() {
        }
    }

    private /* synthetic */ qdf(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ qdf m3951boximpl(int i) {
        return new qdf(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3952constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3953equalsimpl(int i, Object obj) {
        return (obj instanceof qdf) && i == ((qdf) obj).m3957unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3954equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3955hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3956toStringimpl(int i) {
        if (m3954equalsimpl0(i, c)) {
            return "Translate";
        }
        if (m3954equalsimpl0(i, d)) {
            return "Rotate";
        }
        return m3954equalsimpl0(i, e) ? "Morph" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m3953equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3955hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3956toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3957unboximpl() {
        return this.a;
    }
}
