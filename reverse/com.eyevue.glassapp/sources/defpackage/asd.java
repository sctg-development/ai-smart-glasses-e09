package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class asd {

    @dza
    public static final a b = new a(null);
    public static final int c = m765constructorimpl(0);
    public static final int d = m765constructorimpl(1);
    public static final int e = m765constructorimpl(2);
    public static final int f = m765constructorimpl(3);
    public static final int g = m765constructorimpl(4);
    public static final int h = m765constructorimpl(5);
    public static final int i = m765constructorimpl(6);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getButton-o7Vup1c, reason: not valid java name */
        public final int m771getButtono7Vup1c() {
            return asd.c;
        }

        /* JADX INFO: renamed from: getCheckbox-o7Vup1c, reason: not valid java name */
        public final int m772getCheckboxo7Vup1c() {
            return asd.d;
        }

        /* JADX INFO: renamed from: getDropdownList-o7Vup1c, reason: not valid java name */
        public final int m773getDropdownListo7Vup1c() {
            return asd.i;
        }

        /* JADX INFO: renamed from: getImage-o7Vup1c, reason: not valid java name */
        public final int m774getImageo7Vup1c() {
            return asd.h;
        }

        /* JADX INFO: renamed from: getRadioButton-o7Vup1c, reason: not valid java name */
        public final int m775getRadioButtono7Vup1c() {
            return asd.f;
        }

        /* JADX INFO: renamed from: getSwitch-o7Vup1c, reason: not valid java name */
        public final int m776getSwitcho7Vup1c() {
            return asd.e;
        }

        /* JADX INFO: renamed from: getTab-o7Vup1c, reason: not valid java name */
        public final int m777getTabo7Vup1c() {
            return asd.g;
        }

        private a() {
        }
    }

    private /* synthetic */ asd(int i2) {
        this.a = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ asd m764boximpl(int i2) {
        return new asd(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m765constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m766equalsimpl(int i2, Object obj) {
        return (obj instanceof asd) && i2 == ((asd) obj).m770unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m767equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m768hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m769toStringimpl(int i2) {
        if (m767equalsimpl0(i2, c)) {
            return "Button";
        }
        if (m767equalsimpl0(i2, d)) {
            return "Checkbox";
        }
        if (m767equalsimpl0(i2, e)) {
            return "Switch";
        }
        if (m767equalsimpl0(i2, f)) {
            return "RadioButton";
        }
        if (m767equalsimpl0(i2, g)) {
            return "Tab";
        }
        if (m767equalsimpl0(i2, h)) {
            return "Image";
        }
        return m767equalsimpl0(i2, i) ? "DropdownList" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m766equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m768hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m769toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m770unboximpl() {
        return this.a;
    }
}
