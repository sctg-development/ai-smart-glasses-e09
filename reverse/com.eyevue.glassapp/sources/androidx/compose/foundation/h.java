package androidx.compose.foundation;

import defpackage.db8;
import defpackage.dza;
import defpackage.oo3;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class h {

    @dza
    public static final a b = new a(null);
    public static final int c = m309constructorimpl(0);
    public static final int d = m309constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getImmediately-ZbEOnfQ, reason: not valid java name */
        public final int m315getImmediatelyZbEOnfQ() {
            return h.c;
        }

        /* JADX INFO: renamed from: getWhileFocused-ZbEOnfQ, reason: not valid java name */
        public final int m316getWhileFocusedZbEOnfQ() {
            return h.d;
        }

        private a() {
        }
    }

    private /* synthetic */ h(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ h m308boximpl(int i) {
        return new h(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m309constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m310equalsimpl(int i, Object obj) {
        return (obj instanceof h) && i == ((h) obj).m314unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m311equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m312hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m313toStringimpl(int i) {
        if (m311equalsimpl0(i, c)) {
            return "Immediately";
        }
        if (m311equalsimpl0(i, d)) {
            return "WhileFocused";
        }
        throw new IllegalStateException(("invalid value: " + i).toString());
    }

    public boolean equals(Object obj) {
        return m310equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m312hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m313toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m314unboximpl() {
        return this.a;
    }
}
