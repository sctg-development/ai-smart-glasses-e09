package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class lfc {

    @dza
    public static final a b = new a(null);
    public static final int c = m3063constructorimpl(1);
    public static final int d = m3063constructorimpl(2);
    public static final int e = m3063constructorimpl(3);
    public static final int f = m3063constructorimpl(4);
    public static final int g = m3063constructorimpl(5);
    public static final int h = m3063constructorimpl(6);
    public static final int i = m3063constructorimpl(7);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAboveBaseline-J6kI3mc, reason: not valid java name */
        public final int m3069getAboveBaselineJ6kI3mc() {
            return lfc.c;
        }

        /* JADX INFO: renamed from: getBottom-J6kI3mc, reason: not valid java name */
        public final int m3070getBottomJ6kI3mc() {
            return lfc.e;
        }

        /* JADX INFO: renamed from: getCenter-J6kI3mc, reason: not valid java name */
        public final int m3071getCenterJ6kI3mc() {
            return lfc.f;
        }

        /* JADX INFO: renamed from: getTextBottom-J6kI3mc, reason: not valid java name */
        public final int m3072getTextBottomJ6kI3mc() {
            return lfc.h;
        }

        /* JADX INFO: renamed from: getTextCenter-J6kI3mc, reason: not valid java name */
        public final int m3073getTextCenterJ6kI3mc() {
            return lfc.i;
        }

        /* JADX INFO: renamed from: getTextTop-J6kI3mc, reason: not valid java name */
        public final int m3074getTextTopJ6kI3mc() {
            return lfc.g;
        }

        /* JADX INFO: renamed from: getTop-J6kI3mc, reason: not valid java name */
        public final int m3075getTopJ6kI3mc() {
            return lfc.d;
        }

        private a() {
        }
    }

    private /* synthetic */ lfc(int i2) {
        this.a = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ lfc m3062boximpl(int i2) {
        return new lfc(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3063constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3064equalsimpl(int i2, Object obj) {
        return (obj instanceof lfc) && i2 == ((lfc) obj).m3068unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3065equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3066hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3067toStringimpl(int i2) {
        if (m3065equalsimpl0(i2, c)) {
            return "AboveBaseline";
        }
        if (m3065equalsimpl0(i2, d)) {
            return "Top";
        }
        if (m3065equalsimpl0(i2, e)) {
            return "Bottom";
        }
        if (m3065equalsimpl0(i2, f)) {
            return "Center";
        }
        if (m3065equalsimpl0(i2, g)) {
            return "TextTop";
        }
        if (m3065equalsimpl0(i2, h)) {
            return "TextBottom";
        }
        return m3065equalsimpl0(i2, i) ? "TextCenter" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3064equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3066hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3067toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3068unboximpl() {
        return this.a;
    }
}
