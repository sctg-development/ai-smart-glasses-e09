package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class u5g {

    @dza
    public static final a b = new a(null);
    public static final int c = m4625constructorimpl(0);
    public static final int d = m4625constructorimpl(1);
    public static final int e = m4625constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getHidden-vTwcZD0, reason: not valid java name */
        public final int m4631getHiddenvTwcZD0() {
            return u5g.e;
        }

        /* JADX INFO: renamed from: getRevealLastTyped-vTwcZD0, reason: not valid java name */
        public final int m4632getRevealLastTypedvTwcZD0() {
            return u5g.d;
        }

        /* JADX INFO: renamed from: getVisible-vTwcZD0, reason: not valid java name */
        public final int m4633getVisiblevTwcZD0() {
            return u5g.c;
        }

        private a() {
        }
    }

    private /* synthetic */ u5g(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u5g m4624boximpl(int i) {
        return new u5g(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4625constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4626equalsimpl(int i, Object obj) {
        return (obj instanceof u5g) && i == ((u5g) obj).m4630unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4627equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4628hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4629toStringimpl(int i) {
        return "TextObfuscationMode(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m4626equalsimpl(this.a, obj);
    }

    public final int getValue() {
        return this.a;
    }

    public int hashCode() {
        return m4628hashCodeimpl(this.a);
    }

    public String toString() {
        return m4629toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4630unboximpl() {
        return this.a;
    }
}
