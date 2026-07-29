package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class mag {

    @dza
    public static final a b = new a(null);
    public static final int c = m3255constructorimpl(0);
    public static final int d = m3255constructorimpl(1);
    public static final int e = m3255constructorimpl(2);
    public static final int f = m3255constructorimpl(3);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getClamp-3opZhB0, reason: not valid java name */
        public final int m3261getClamp3opZhB0() {
            return mag.c;
        }

        /* JADX INFO: renamed from: getDecal-3opZhB0, reason: not valid java name */
        public final int m3262getDecal3opZhB0() {
            return mag.f;
        }

        /* JADX INFO: renamed from: getMirror-3opZhB0, reason: not valid java name */
        public final int m3263getMirror3opZhB0() {
            return mag.e;
        }

        /* JADX INFO: renamed from: getRepeated-3opZhB0, reason: not valid java name */
        public final int m3264getRepeated3opZhB0() {
            return mag.d;
        }

        private a() {
        }
    }

    private /* synthetic */ mag(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ mag m3254boximpl(int i) {
        return new mag(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3255constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3256equalsimpl(int i, Object obj) {
        return (obj instanceof mag) && i == ((mag) obj).m3260unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3257equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3258hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3259toStringimpl(int i) {
        if (m3257equalsimpl0(i, c)) {
            return "Clamp";
        }
        if (m3257equalsimpl0(i, d)) {
            return "Repeated";
        }
        if (m3257equalsimpl0(i, e)) {
            return "Mirror";
        }
        return m3257equalsimpl0(i, f) ? "Decal" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m3256equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3258hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3259toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3260unboximpl() {
        return this.a;
    }
}
