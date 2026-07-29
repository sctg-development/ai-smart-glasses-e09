package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface xy0 {

    public interface a {
        boolean getHasMoreContent();
    }

    @db8
    public static final class b {

        @dza
        public static final a b = new a(null);
        public static final int c = m5328constructorimpl(1);
        public static final int d = m5328constructorimpl(2);
        public static final int e = m5328constructorimpl(3);
        public static final int f = m5328constructorimpl(4);
        public static final int g = m5328constructorimpl(5);
        public static final int h = m5328constructorimpl(6);
        public final int a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getAbove-hoxUOeE, reason: not valid java name */
            public final int m5334getAbovehoxUOeE() {
                return b.g;
            }

            /* JADX INFO: renamed from: getAfter-hoxUOeE, reason: not valid java name */
            public final int m5335getAfterhoxUOeE() {
                return b.d;
            }

            /* JADX INFO: renamed from: getBefore-hoxUOeE, reason: not valid java name */
            public final int m5336getBeforehoxUOeE() {
                return b.c;
            }

            /* JADX INFO: renamed from: getBelow-hoxUOeE, reason: not valid java name */
            public final int m5337getBelowhoxUOeE() {
                return b.h;
            }

            /* JADX INFO: renamed from: getLeft-hoxUOeE, reason: not valid java name */
            public final int m5338getLefthoxUOeE() {
                return b.e;
            }

            /* JADX INFO: renamed from: getRight-hoxUOeE, reason: not valid java name */
            public final int m5339getRighthoxUOeE() {
                return b.f;
            }

            private a() {
            }
        }

        private /* synthetic */ b(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ b m5327boximpl(int i) {
            return new b(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m5328constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m5329equalsimpl(int i, Object obj) {
            return (obj instanceof b) && i == ((b) obj).m5333unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m5330equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m5331hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m5332toStringimpl(int i) {
            if (m5330equalsimpl0(i, c)) {
                return "Before";
            }
            if (m5330equalsimpl0(i, d)) {
                return "After";
            }
            if (m5330equalsimpl0(i, e)) {
                return "Left";
            }
            if (m5330equalsimpl0(i, f)) {
                return "Right";
            }
            if (m5330equalsimpl0(i, g)) {
                return "Above";
            }
            return m5330equalsimpl0(i, h) ? "Below" : "invalid LayoutDirection";
        }

        public boolean equals(Object obj) {
            return m5329equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m5331hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m5332toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m5333unboximpl() {
            return this.a;
        }
    }

    @k1b
    /* JADX INFO: renamed from: layout-o7g1Pn8 */
    <T> T mo4182layouto7g1Pn8(int i, @dza gm6<? super a, ? extends T> gm6Var);
}
