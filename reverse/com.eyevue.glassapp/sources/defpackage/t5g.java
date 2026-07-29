package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class t5g {

    @dza
    public static final a c;
    public static final int d = 0;

    @dza
    public static final t5g e;

    @dza
    public static final t5g f;
    public final int a;
    public final boolean b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final t5g getAnimated() {
            return t5g.f;
        }

        @dza
        public final t5g getStatic() {
            return t5g.e;
        }

        private a() {
        }
    }

    @db8
    public static final class b {

        @dza
        public static final a b = new a(null);
        public static final int c = m4472constructorimpl(1);
        public static final int d = m4472constructorimpl(2);
        public static final int e = m4472constructorimpl(3);
        public final int a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getFontHinting-4e0Vf04, reason: not valid java name */
            public final int m4478getFontHinting4e0Vf04() {
                return b.d;
            }

            /* JADX INFO: renamed from: getLinear-4e0Vf04, reason: not valid java name */
            public final int m4479getLinear4e0Vf04() {
                return b.c;
            }

            /* JADX INFO: renamed from: getNone-4e0Vf04, reason: not valid java name */
            public final int m4480getNone4e0Vf04() {
                return b.e;
            }

            private a() {
            }
        }

        private /* synthetic */ b(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ b m4471boximpl(int i) {
            return new b(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        private static int m4472constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m4473equalsimpl(int i, Object obj) {
            return (obj instanceof b) && i == ((b) obj).m4477unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m4474equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m4475hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m4476toStringimpl(int i) {
            if (m4474equalsimpl0(i, c)) {
                return "Linearity.Linear";
            }
            if (m4474equalsimpl0(i, d)) {
                return "Linearity.FontHinting";
            }
            return m4474equalsimpl0(i, e) ? "Linearity.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m4473equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m4475hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m4476toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m4477unboximpl() {
            return this.a;
        }
    }

    static {
        oo3 oo3Var = null;
        c = new a(oo3Var);
        b.a aVar = b.b;
        e = new t5g(aVar.m4478getFontHinting4e0Vf04(), false, oo3Var);
        f = new t5g(aVar.m4479getLinear4e0Vf04(), true, oo3Var);
    }

    public /* synthetic */ t5g(int i, boolean z, oo3 oo3Var) {
        this(i, z);
    }

    /* JADX INFO: renamed from: copy-JdDtMQo$ui_text_release$default, reason: not valid java name */
    public static /* synthetic */ t5g m4468copyJdDtMQo$ui_text_release$default(t5g t5gVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = t5gVar.a;
        }
        if ((i2 & 2) != 0) {
            z = t5gVar.b;
        }
        return t5gVar.m4469copyJdDtMQo$ui_text_release(i, z);
    }

    @dza
    /* JADX INFO: renamed from: copy-JdDtMQo$ui_text_release, reason: not valid java name */
    public final t5g m4469copyJdDtMQo$ui_text_release(int i, boolean z) {
        return new t5g(i, z, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5g)) {
            return false;
        }
        t5g t5gVar = (t5g) obj;
        return b.m4474equalsimpl0(this.a, t5gVar.a) && this.b == t5gVar.b;
    }

    /* JADX INFO: renamed from: getLinearity-4e0Vf04$ui_text_release, reason: not valid java name */
    public final int m4470getLinearity4e0Vf04$ui_text_release() {
        return this.a;
    }

    public final boolean getSubpixelTextPositioning$ui_text_release() {
        return this.b;
    }

    public int hashCode() {
        return (b.m4475hashCodeimpl(this.a) * 31) + Boolean.hashCode(this.b);
    }

    @dza
    public String toString() {
        if (t08.areEqual(this, e)) {
            return "TextMotion.Static";
        }
        return t08.areEqual(this, f) ? "TextMotion.Animated" : "Invalid";
    }

    private t5g(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
