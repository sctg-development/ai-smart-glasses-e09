package androidx.compose.ui.graphics;

import defpackage.bk7;
import defpackage.db8;
import defpackage.dza;
import defpackage.oo3;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class a {

    @dza
    public static final C0099a b = new C0099a(null);
    public static final int c = m541constructorimpl(0);
    public static final int d = m541constructorimpl(1);
    public static final int e = m541constructorimpl(2);
    public final int a;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.a$a, reason: collision with other inner class name */
    public static final class C0099a {
        public /* synthetic */ C0099a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAuto--NrFUSI, reason: not valid java name */
        public final int m547getAutoNrFUSI() {
            return a.c;
        }

        /* JADX INFO: renamed from: getModulateAlpha--NrFUSI, reason: not valid java name */
        public final int m548getModulateAlphaNrFUSI() {
            return a.e;
        }

        /* JADX INFO: renamed from: getOffscreen--NrFUSI, reason: not valid java name */
        public final int m549getOffscreenNrFUSI() {
            return a.d;
        }

        private C0099a() {
        }
    }

    private /* synthetic */ a(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a m540boximpl(int i) {
        return new a(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m541constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m542equalsimpl(int i, Object obj) {
        return (obj instanceof a) && i == ((a) obj).m546unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m543equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m544hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m545toStringimpl(int i) {
        return "CompositingStrategy(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m542equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m544hashCodeimpl(this.a);
    }

    public String toString() {
        return m545toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m546unboximpl() {
        return this.a;
    }
}
