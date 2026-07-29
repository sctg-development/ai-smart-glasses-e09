package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class qef {

    @dza
    public static final a b = new a(null);
    public static final int c = m3962constructorimpl(-1);
    public static final int d = m3962constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getDelay-Eo1U57Q, reason: not valid java name */
        public final int m3968getDelayEo1U57Q() {
            return qef.c;
        }

        /* JADX INFO: renamed from: getFastForward-Eo1U57Q, reason: not valid java name */
        public final int m3969getFastForwardEo1U57Q() {
            return qef.d;
        }

        private a() {
        }
    }

    private /* synthetic */ qef(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ qef m3961boximpl(int i) {
        return new qef(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m3962constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3963equalsimpl(int i, Object obj) {
        return (obj instanceof qef) && i == ((qef) obj).m3967unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3964equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3965hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3966toStringimpl(int i) {
        return "StartOffsetType(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m3963equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3965hashCodeimpl(this.a);
    }

    public String toString() {
        return m3966toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3967unboximpl() {
        return this.a;
    }
}
