package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class vd8 {

    @dza
    public static final a b = new a(null);
    public static final int c = m4836constructorimpl(0);
    public static final int d = m4836constructorimpl(1);
    public static final int e = m4836constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getKeyDown-CS__XNY, reason: not valid java name */
        public final int m4842getKeyDownCS__XNY() {
            return vd8.e;
        }

        /* JADX INFO: renamed from: getKeyUp-CS__XNY, reason: not valid java name */
        public final int m4843getKeyUpCS__XNY() {
            return vd8.d;
        }

        /* JADX INFO: renamed from: getUnknown-CS__XNY, reason: not valid java name */
        public final int m4844getUnknownCS__XNY() {
            return vd8.c;
        }

        private a() {
        }
    }

    private /* synthetic */ vd8(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ vd8 m4835boximpl(int i) {
        return new vd8(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4836constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4837equalsimpl(int i, Object obj) {
        return (obj instanceof vd8) && i == ((vd8) obj).m4841unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4838equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4839hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4840toStringimpl(int i) {
        if (m4838equalsimpl0(i, d)) {
            return "KeyUp";
        }
        if (m4838equalsimpl0(i, e)) {
            return "KeyDown";
        }
        return m4838equalsimpl0(i, c) ? "Unknown" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m4837equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4839hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4840toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4841unboximpl() {
        return this.a;
    }
}
