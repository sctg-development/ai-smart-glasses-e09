package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class sj7 {

    @dza
    public static final a b = new a(null);
    public static final int c = m4343constructorimpl(-1);
    public static final int d = m4343constructorimpl(1);
    public static final int e = m4343constructorimpl(0);
    public static final int f = m4343constructorimpl(2);
    public static final int g = m4343constructorimpl(3);
    public static final int h = m4343constructorimpl(4);
    public static final int i = m4343constructorimpl(5);
    public static final int j = m4343constructorimpl(6);
    public static final int k = m4343constructorimpl(7);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getDefault-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4349getDefaulteUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getDone-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4350getDoneeUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getGo-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4351getGoeUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getNext-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4352getNexteUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getNone-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4353getNoneeUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getPrevious-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4354getPreviouseUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getSearch-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4355getSearcheUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getSend-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4356getSendeUduSuo$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4357getUnspecifiedeUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getDefault-eUduSuo, reason: not valid java name */
        public final int m4358getDefaulteUduSuo() {
            return sj7.d;
        }

        /* JADX INFO: renamed from: getDone-eUduSuo, reason: not valid java name */
        public final int m4359getDoneeUduSuo() {
            return sj7.k;
        }

        /* JADX INFO: renamed from: getGo-eUduSuo, reason: not valid java name */
        public final int m4360getGoeUduSuo() {
            return sj7.f;
        }

        /* JADX INFO: renamed from: getNext-eUduSuo, reason: not valid java name */
        public final int m4361getNexteUduSuo() {
            return sj7.j;
        }

        /* JADX INFO: renamed from: getNone-eUduSuo, reason: not valid java name */
        public final int m4362getNoneeUduSuo() {
            return sj7.e;
        }

        /* JADX INFO: renamed from: getPrevious-eUduSuo, reason: not valid java name */
        public final int m4363getPreviouseUduSuo() {
            return sj7.i;
        }

        /* JADX INFO: renamed from: getSearch-eUduSuo, reason: not valid java name */
        public final int m4364getSearcheUduSuo() {
            return sj7.g;
        }

        /* JADX INFO: renamed from: getSend-eUduSuo, reason: not valid java name */
        public final int m4365getSendeUduSuo() {
            return sj7.h;
        }

        /* JADX INFO: renamed from: getUnspecified-eUduSuo, reason: not valid java name */
        public final int m4366getUnspecifiedeUduSuo() {
            return sj7.c;
        }

        private a() {
        }
    }

    private /* synthetic */ sj7(int i2) {
        this.a = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ sj7 m4342boximpl(int i2) {
        return new sj7(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m4343constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4344equalsimpl(int i2, Object obj) {
        return (obj instanceof sj7) && i2 == ((sj7) obj).m4348unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4345equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4346hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4347toStringimpl(int i2) {
        if (m4345equalsimpl0(i2, c)) {
            return "Unspecified";
        }
        if (m4345equalsimpl0(i2, e)) {
            return "None";
        }
        if (m4345equalsimpl0(i2, d)) {
            return "Default";
        }
        if (m4345equalsimpl0(i2, f)) {
            return "Go";
        }
        if (m4345equalsimpl0(i2, g)) {
            return "Search";
        }
        if (m4345equalsimpl0(i2, h)) {
            return "Send";
        }
        if (m4345equalsimpl0(i2, i)) {
            return "Previous";
        }
        if (m4345equalsimpl0(i2, j)) {
            return "Next";
        }
        return m4345equalsimpl0(i2, k) ? "Done" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m4344equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4346hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4347toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4348unboximpl() {
        return this.a;
    }
}
