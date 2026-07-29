package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class f47 {

    @dza
    public static final a b = new a(null);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m1764getLongPress5zf0vsI() {
            return yfc.a.m5447getLongPress5zf0vsI();
        }

        /* JADX INFO: renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m1765getTextHandleMove5zf0vsI() {
            return yfc.a.m5448getTextHandleMove5zf0vsI();
        }

        @dza
        public final List<f47> values() {
            return t82.listOf((Object[]) new f47[]{f47.m1757boximpl(m1764getLongPress5zf0vsI()), f47.m1757boximpl(m1765getTextHandleMove5zf0vsI())});
        }

        private a() {
        }
    }

    private /* synthetic */ f47(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f47 m1757boximpl(int i) {
        return new f47(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1758constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1759equalsimpl(int i, Object obj) {
        return (obj instanceof f47) && i == ((f47) obj).m1763unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1760equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1761hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1762toStringimpl(int i) {
        a aVar = b;
        if (m1760equalsimpl0(i, aVar.m1764getLongPress5zf0vsI())) {
            return "LongPress";
        }
        return m1760equalsimpl0(i, aVar.m1765getTextHandleMove5zf0vsI()) ? "TextHandleMove" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m1759equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1761hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1762toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1763unboximpl() {
        return this.a;
    }
}
