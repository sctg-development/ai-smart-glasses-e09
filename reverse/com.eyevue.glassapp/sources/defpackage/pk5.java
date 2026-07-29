package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class pk5 {

    @dza
    public static final a b = new a(null);
    public static final int c = m3857constructorimpl(0);
    public static final int d = m3857constructorimpl(1);
    public static final int e = m3857constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getClosestItem-bbeMdSM, reason: not valid java name */
        public final int m3863getClosestItembbeMdSM() {
            return pk5.c;
        }

        /* JADX INFO: renamed from: getNextItem-bbeMdSM, reason: not valid java name */
        public final int m3864getNextItembbeMdSM() {
            return pk5.d;
        }

        /* JADX INFO: renamed from: getPreviousItem-bbeMdSM, reason: not valid java name */
        public final int m3865getPreviousItembbeMdSM() {
            return pk5.e;
        }

        private a() {
        }
    }

    private /* synthetic */ pk5(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ pk5 m3856boximpl(int i) {
        return new pk5(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3857constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3858equalsimpl(int i, Object obj) {
        return (obj instanceof pk5) && i == ((pk5) obj).m3862unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3859equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3860hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3861toStringimpl(int i) {
        return "FinalSnappingItem(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m3858equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3860hashCodeimpl(this.a);
    }

    public String toString() {
        return m3861toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3862unboximpl() {
        return this.a;
    }
}
