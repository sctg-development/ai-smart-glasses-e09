package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class a1g {

    @dza
    public static final a b = new a(null);
    public static final int c = m1constructorimpl(1);
    public static final int d = m1constructorimpl(2);
    public static final int e = m1constructorimpl(3);
    public static final int f = m1constructorimpl(4);
    public static final int g = m1constructorimpl(5);
    public static final int h = m1constructorimpl(6);
    public static final int i = m1constructorimpl(Integer.MIN_VALUE);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-e0LSkKk, reason: not valid java name */
        public final int m7getCentere0LSkKk() {
            return a1g.e;
        }

        /* JADX INFO: renamed from: getEnd-e0LSkKk, reason: not valid java name */
        public final int m8getEnde0LSkKk() {
            return a1g.h;
        }

        /* JADX INFO: renamed from: getJustify-e0LSkKk, reason: not valid java name */
        public final int m9getJustifye0LSkKk() {
            return a1g.f;
        }

        /* JADX INFO: renamed from: getLeft-e0LSkKk, reason: not valid java name */
        public final int m10getLefte0LSkKk() {
            return a1g.c;
        }

        /* JADX INFO: renamed from: getRight-e0LSkKk, reason: not valid java name */
        public final int m11getRighte0LSkKk() {
            return a1g.d;
        }

        /* JADX INFO: renamed from: getStart-e0LSkKk, reason: not valid java name */
        public final int m12getStarte0LSkKk() {
            return a1g.g;
        }

        /* JADX INFO: renamed from: getUnspecified-e0LSkKk, reason: not valid java name */
        public final int m13getUnspecifiede0LSkKk() {
            return a1g.i;
        }

        @dza
        public final List<a1g> values() {
            return t82.listOf((Object[]) new a1g[]{a1g.m0boximpl(m10getLefte0LSkKk()), a1g.m0boximpl(m11getRighte0LSkKk()), a1g.m0boximpl(m7getCentere0LSkKk()), a1g.m0boximpl(m9getJustifye0LSkKk()), a1g.m0boximpl(m12getStarte0LSkKk()), a1g.m0boximpl(m8getEnde0LSkKk())});
        }

        private a() {
        }
    }

    private /* synthetic */ a1g(int i2) {
        this.a = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a1g m0boximpl(int i2) {
        return new a1g(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2equalsimpl(int i2, Object obj) {
        return (obj instanceof a1g) && i2 == ((a1g) obj).m6unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5toStringimpl(int i2) {
        if (m3equalsimpl0(i2, c)) {
            return "Left";
        }
        if (m3equalsimpl0(i2, d)) {
            return "Right";
        }
        if (m3equalsimpl0(i2, e)) {
            return "Center";
        }
        if (m3equalsimpl0(i2, f)) {
            return "Justify";
        }
        if (m3equalsimpl0(i2, g)) {
            return "Start";
        }
        if (m3equalsimpl0(i2, h)) {
            return "End";
        }
        return m3equalsimpl0(i2, i) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m2equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m6unboximpl() {
        return this.a;
    }
}
