package androidx.compose.ui.focus;

import defpackage.db8;
import defpackage.dza;
import defpackage.o55;
import defpackage.oo3;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class c {

    @dza
    public static final a b = new a(null);
    public static final int c = m487constructorimpl(1);
    public static final int d = m487constructorimpl(2);
    public static final int e = m487constructorimpl(3);
    public static final int f = m487constructorimpl(4);
    public static final int g = m487constructorimpl(5);
    public static final int h = m487constructorimpl(6);
    public static final int i = m487constructorimpl(7);
    public static final int j = m487constructorimpl(8);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @o55
        /* JADX INFO: renamed from: getEnter-dhqQ-8s$annotations, reason: not valid java name */
        public static /* synthetic */ void m493getEnterdhqQ8s$annotations() {
        }

        @o55
        /* JADX INFO: renamed from: getExit-dhqQ-8s$annotations, reason: not valid java name */
        public static /* synthetic */ void m494getExitdhqQ8s$annotations() {
        }

        /* JADX INFO: renamed from: getDown-dhqQ-8s, reason: not valid java name */
        public final int m495getDowndhqQ8s() {
            return c.h;
        }

        @o55
        /* JADX INFO: renamed from: getEnter-dhqQ-8s, reason: not valid java name */
        public final int m496getEnterdhqQ8s() {
            return c.i;
        }

        @o55
        /* JADX INFO: renamed from: getExit-dhqQ-8s, reason: not valid java name */
        public final int m497getExitdhqQ8s() {
            return c.j;
        }

        /* JADX INFO: renamed from: getLeft-dhqQ-8s, reason: not valid java name */
        public final int m498getLeftdhqQ8s() {
            return c.e;
        }

        /* JADX INFO: renamed from: getNext-dhqQ-8s, reason: not valid java name */
        public final int m499getNextdhqQ8s() {
            return c.c;
        }

        /* JADX INFO: renamed from: getPrevious-dhqQ-8s, reason: not valid java name */
        public final int m500getPreviousdhqQ8s() {
            return c.d;
        }

        /* JADX INFO: renamed from: getRight-dhqQ-8s, reason: not valid java name */
        public final int m501getRightdhqQ8s() {
            return c.f;
        }

        /* JADX INFO: renamed from: getUp-dhqQ-8s, reason: not valid java name */
        public final int m502getUpdhqQ8s() {
            return c.g;
        }

        private a() {
        }
    }

    private /* synthetic */ c(int i2) {
        this.a = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c m486boximpl(int i2) {
        return new c(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m487constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m488equalsimpl(int i2, Object obj) {
        return (obj instanceof c) && i2 == ((c) obj).m492unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m489equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m490hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m491toStringimpl(int i2) {
        if (m489equalsimpl0(i2, c)) {
            return "Next";
        }
        if (m489equalsimpl0(i2, d)) {
            return "Previous";
        }
        if (m489equalsimpl0(i2, e)) {
            return "Left";
        }
        if (m489equalsimpl0(i2, f)) {
            return "Right";
        }
        if (m489equalsimpl0(i2, g)) {
            return "Up";
        }
        if (m489equalsimpl0(i2, h)) {
            return "Down";
        }
        if (m489equalsimpl0(i2, i)) {
            return "Enter";
        }
        return m489equalsimpl0(i2, j) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return m488equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m490hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m491toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m492unboximpl() {
        return this.a;
    }
}
