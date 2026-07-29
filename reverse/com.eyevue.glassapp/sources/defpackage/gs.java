package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class gs {

    @dza
    public static final a b = new a(null);
    public static final int c = m2000constructorimpl(0);
    public static final int d = m2000constructorimpl(1);
    public static final int e = m2000constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getBehind-B_4ceCc, reason: not valid java name */
        public final int m2006getBehindB_4ceCc() {
            return gs.c;
        }

        /* JADX INFO: renamed from: getMediaOverlay-B_4ceCc, reason: not valid java name */
        public final int m2007getMediaOverlayB_4ceCc() {
            return gs.d;
        }

        /* JADX INFO: renamed from: getOnTop-B_4ceCc, reason: not valid java name */
        public final int m2008getOnTopB_4ceCc() {
            return gs.e;
        }

        private a() {
        }
    }

    private /* synthetic */ gs(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ gs m1999boximpl(int i) {
        return new gs(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m2000constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2001equalsimpl(int i, Object obj) {
        return (obj instanceof gs) && i == ((gs) obj).m2005unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2002equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2003hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2004toStringimpl(int i) {
        return "AndroidExternalSurfaceZOrder(zOrder=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m2001equalsimpl(this.a, obj);
    }

    public final int getZOrder() {
        return this.a;
    }

    public int hashCode() {
        return m2003hashCodeimpl(this.a);
    }

    public String toString() {
        return m2004toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2005unboximpl() {
        return this.a;
    }
}
