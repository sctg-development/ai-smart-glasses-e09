package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class glc {

    @dza
    public static final a b = new a(null);
    public static final int c = m1967constructorimpl(0);
    public static final int d = m1967constructorimpl(1);
    public static final int e = m1967constructorimpl(2);
    public static final int f = m1967constructorimpl(3);
    public static final int g = m1967constructorimpl(4);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getEraser-T8wyACA, reason: not valid java name */
        public final int m1973getEraserT8wyACA() {
            return glc.g;
        }

        /* JADX INFO: renamed from: getMouse-T8wyACA, reason: not valid java name */
        public final int m1974getMouseT8wyACA() {
            return glc.e;
        }

        /* JADX INFO: renamed from: getStylus-T8wyACA, reason: not valid java name */
        public final int m1975getStylusT8wyACA() {
            return glc.f;
        }

        /* JADX INFO: renamed from: getTouch-T8wyACA, reason: not valid java name */
        public final int m1976getTouchT8wyACA() {
            return glc.d;
        }

        /* JADX INFO: renamed from: getUnknown-T8wyACA, reason: not valid java name */
        public final int m1977getUnknownT8wyACA() {
            return glc.c;
        }

        private a() {
        }
    }

    private /* synthetic */ glc(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ glc m1966boximpl(int i) {
        return new glc(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1967constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1968equalsimpl(int i, Object obj) {
        return (obj instanceof glc) && i == ((glc) obj).m1972unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1969equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1970hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1971toStringimpl(int i) {
        if (i == 1) {
            return "Touch";
        }
        if (i == 2) {
            return "Mouse";
        }
        if (i != 3) {
            return i != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }

    public boolean equals(Object obj) {
        return m1968equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1970hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1971toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1972unboximpl() {
        return this.a;
    }
}
