package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class nd6 {

    @dza
    public static final a b = new a(null);
    public static final int c = m3388constructorimpl(0);
    public static final int d = m3388constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getItalic-_-LCdwA$annotations, reason: not valid java name */
        public static /* synthetic */ void m3394getItalic_LCdwA$annotations() {
        }

        /* JADX INFO: renamed from: getNormal-_-LCdwA$annotations, reason: not valid java name */
        public static /* synthetic */ void m3395getNormal_LCdwA$annotations() {
        }

        /* JADX INFO: renamed from: getItalic-_-LCdwA, reason: not valid java name */
        public final int m3396getItalic_LCdwA() {
            return nd6.d;
        }

        /* JADX INFO: renamed from: getNormal-_-LCdwA, reason: not valid java name */
        public final int m3397getNormal_LCdwA() {
            return nd6.c;
        }

        @dza
        public final List<nd6> values() {
            return t82.listOf((Object[]) new nd6[]{nd6.m3387boximpl(m3397getNormal_LCdwA()), nd6.m3387boximpl(m3396getItalic_LCdwA())});
        }

        private a() {
        }
    }

    @qz3(message = "Please use FontStyle.Normal or FontStyle.Italic", replaceWith = @bkd(expression = "FontStyle.", imports = {}))
    private /* synthetic */ nd6(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ nd6 m3387boximpl(int i) {
        return new nd6(i);
    }

    @qz3(message = "Please use FontStyle.Normal or FontStyle.Italic", replaceWith = @bkd(expression = "FontStyle.", imports = {}))
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3388constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3389equalsimpl(int i, Object obj) {
        return (obj instanceof nd6) && i == ((nd6) obj).m3393unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3390equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3391hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3392toStringimpl(int i) {
        if (m3390equalsimpl0(i, c)) {
            return "Normal";
        }
        return m3390equalsimpl0(i, d) ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3389equalsimpl(this.a, obj);
    }

    public final int getValue() {
        return this.a;
    }

    public int hashCode() {
        return m3391hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3392toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3393unboximpl() {
        return this.a;
    }
}
