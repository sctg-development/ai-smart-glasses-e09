package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class kt8 {

    @dza
    public static final b c;
    public static final int d = 0;

    @dza
    public static final kt8 e;
    public final float a;
    public final int b;

    @db8
    public static final class a {

        @dza
        public static final C0476a b = new C0476a(null);
        public static final float c = m2927constructorimpl(0.0f);
        public static final float d = m2927constructorimpl(0.5f);
        public static final float e = m2927constructorimpl(-1.0f);
        public static final float f = m2927constructorimpl(1.0f);
        public final float a;

        /* JADX INFO: renamed from: kt8$a$a, reason: collision with other inner class name */
        public static final class C0476a {
            public /* synthetic */ C0476a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getBottom-PIaL0Z0, reason: not valid java name */
            public final float m2933getBottomPIaL0Z0() {
                return a.f;
            }

            /* JADX INFO: renamed from: getCenter-PIaL0Z0, reason: not valid java name */
            public final float m2934getCenterPIaL0Z0() {
                return a.d;
            }

            /* JADX INFO: renamed from: getProportional-PIaL0Z0, reason: not valid java name */
            public final float m2935getProportionalPIaL0Z0() {
                return a.e;
            }

            /* JADX INFO: renamed from: getTop-PIaL0Z0, reason: not valid java name */
            public final float m2936getTopPIaL0Z0() {
                return a.c;
            }

            private C0476a() {
            }
        }

        private /* synthetic */ a(float f2) {
            this.a = f2;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m2926boximpl(float f2) {
            return new a(f2);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static float m2927constructorimpl(float f2) {
            if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
                throw new IllegalStateException("topRatio should be in [0..1] range or -1");
            }
            return f2;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m2928equalsimpl(float f2, Object obj) {
            return (obj instanceof a) && Float.compare(f2, ((a) obj).m2932unboximpl()) == 0;
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m2929equalsimpl0(float f2, float f3) {
            return Float.compare(f2, f3) == 0;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m2930hashCodeimpl(float f2) {
            return Float.hashCode(f2);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m2931toStringimpl(float f2) {
            if (f2 == c) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f2 == d) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f2 == e) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f2 == f) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f2 + ')';
        }

        public boolean equals(Object obj) {
            return m2928equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m2930hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m2931toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ float m2932unboximpl() {
            return this.a;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final kt8 getDefault() {
            return kt8.e;
        }

        private b() {
        }
    }

    @db8
    public static final class c {
        public static final int c = 1;
        public static final int d = 16;
        public final int a;

        @dza
        public static final a b = new a(null);
        public static final int e = m2938constructorimpl(1);
        public static final int f = m2938constructorimpl(16);
        public static final int g = m2938constructorimpl(17);
        public static final int h = m2938constructorimpl(0);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getBoth-EVpEnUU, reason: not valid java name */
            public final int m2946getBothEVpEnUU() {
                return c.g;
            }

            /* JADX INFO: renamed from: getFirstLineTop-EVpEnUU, reason: not valid java name */
            public final int m2947getFirstLineTopEVpEnUU() {
                return c.e;
            }

            /* JADX INFO: renamed from: getLastLineBottom-EVpEnUU, reason: not valid java name */
            public final int m2948getLastLineBottomEVpEnUU() {
                return c.f;
            }

            /* JADX INFO: renamed from: getNone-EVpEnUU, reason: not valid java name */
            public final int m2949getNoneEVpEnUU() {
                return c.h;
            }

            private a() {
            }
        }

        private /* synthetic */ c(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ c m2937boximpl(int i) {
            return new c(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        private static int m2938constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m2939equalsimpl(int i, Object obj) {
            return (obj instanceof c) && i == ((c) obj).m2945unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m2940equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m2941hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* JADX INFO: renamed from: isTrimFirstLineTop-impl$ui_text_release, reason: not valid java name */
        public static final boolean m2942isTrimFirstLineTopimpl$ui_text_release(int i) {
            return (i & 1) > 0;
        }

        /* JADX INFO: renamed from: isTrimLastLineBottom-impl$ui_text_release, reason: not valid java name */
        public static final boolean m2943isTrimLastLineBottomimpl$ui_text_release(int i) {
            return (i & 16) > 0;
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m2944toStringimpl(int i) {
            if (i == e) {
                return "LineHeightStyle.Trim.FirstLineTop";
            }
            if (i == f) {
                return "LineHeightStyle.Trim.LastLineBottom";
            }
            if (i == g) {
                return "LineHeightStyle.Trim.Both";
            }
            return i == h ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m2939equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m2941hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m2944toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m2945unboximpl() {
            return this.a;
        }
    }

    static {
        oo3 oo3Var = null;
        c = new b(oo3Var);
        e = new kt8(a.b.m2935getProportionalPIaL0Z0(), c.b.m2946getBothEVpEnUU(), oo3Var);
    }

    public /* synthetic */ kt8(float f, int i, oo3 oo3Var) {
        this(f, i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt8)) {
            return false;
        }
        kt8 kt8Var = (kt8) obj;
        return a.m2929equalsimpl0(this.a, kt8Var.a) && c.m2940equalsimpl0(this.b, kt8Var.b);
    }

    /* JADX INFO: renamed from: getAlignment-PIaL0Z0, reason: not valid java name */
    public final float m2924getAlignmentPIaL0Z0() {
        return this.a;
    }

    /* JADX INFO: renamed from: getTrim-EVpEnUU, reason: not valid java name */
    public final int m2925getTrimEVpEnUU() {
        return this.b;
    }

    public int hashCode() {
        return (a.m2930hashCodeimpl(this.a) * 31) + c.m2941hashCodeimpl(this.b);
    }

    @dza
    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) a.m2931toStringimpl(this.a)) + ", trim=" + ((Object) c.m2944toStringimpl(this.b)) + ')';
    }

    private kt8(float f, int i) {
        this.a = f;
        this.b = i;
    }
}
