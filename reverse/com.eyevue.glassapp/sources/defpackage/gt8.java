package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class gt8 {

    @dza
    public static final a b = new a(null);
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getHeading-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m2024getHeadingrAG3T2k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getParagraph-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m2025getParagraphrAG3T2k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getSimple-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m2026getSimplerAG3T2k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m2027getUnspecifiedrAG3T2k$annotations() {
        }

        /* JADX INFO: renamed from: getHeading-rAG3T2k, reason: not valid java name */
        public final int m2028getHeadingrAG3T2k() {
            return gt8.d;
        }

        /* JADX INFO: renamed from: getParagraph-rAG3T2k, reason: not valid java name */
        public final int m2029getParagraphrAG3T2k() {
            return gt8.e;
        }

        /* JADX INFO: renamed from: getSimple-rAG3T2k, reason: not valid java name */
        public final int m2030getSimplerAG3T2k() {
            return gt8.c;
        }

        /* JADX INFO: renamed from: getUnspecified-rAG3T2k, reason: not valid java name */
        public final int m2031getUnspecifiedrAG3T2k() {
            return gt8.f;
        }

        private a() {
        }
    }

    @db8
    public static final class b {

        @dza
        public static final a b = new a(null);
        public static final int c = m2033constructorimpl(1);
        public static final int d = m2033constructorimpl(2);
        public static final int e = m2033constructorimpl(3);
        public static final int f = m2033constructorimpl(0);
        public final int a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getBalanced-fcGXIks, reason: not valid java name */
            public final int m2039getBalancedfcGXIks() {
                return b.e;
            }

            /* JADX INFO: renamed from: getHighQuality-fcGXIks, reason: not valid java name */
            public final int m2040getHighQualityfcGXIks() {
                return b.d;
            }

            /* JADX INFO: renamed from: getSimple-fcGXIks, reason: not valid java name */
            public final int m2041getSimplefcGXIks() {
                return b.c;
            }

            /* JADX INFO: renamed from: getUnspecified-fcGXIks, reason: not valid java name */
            public final int m2042getUnspecifiedfcGXIks() {
                return b.f;
            }

            private a() {
            }
        }

        private /* synthetic */ b(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ b m2032boximpl(int i) {
            return new b(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m2033constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m2034equalsimpl(int i, Object obj) {
            return (obj instanceof b) && i == ((b) obj).m2038unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m2035equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m2036hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m2037toStringimpl(int i) {
            if (m2035equalsimpl0(i, c)) {
                return "Strategy.Simple";
            }
            if (m2035equalsimpl0(i, d)) {
                return "Strategy.HighQuality";
            }
            if (m2035equalsimpl0(i, e)) {
                return "Strategy.Balanced";
            }
            return m2035equalsimpl0(i, f) ? "Strategy.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m2034equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m2036hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m2037toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m2038unboximpl() {
            return this.a;
        }
    }

    @db8
    public static final class c {

        @dza
        public static final a b = new a(null);
        public static final int c = m2044constructorimpl(1);
        public static final int d = m2044constructorimpl(2);
        public static final int e = m2044constructorimpl(3);
        public static final int f = m2044constructorimpl(4);
        public static final int g = m2044constructorimpl(0);
        public final int a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getDefault-usljTpc, reason: not valid java name */
            public final int m2050getDefaultusljTpc() {
                return c.c;
            }

            /* JADX INFO: renamed from: getLoose-usljTpc, reason: not valid java name */
            public final int m2051getLooseusljTpc() {
                return c.d;
            }

            /* JADX INFO: renamed from: getNormal-usljTpc, reason: not valid java name */
            public final int m2052getNormalusljTpc() {
                return c.e;
            }

            /* JADX INFO: renamed from: getStrict-usljTpc, reason: not valid java name */
            public final int m2053getStrictusljTpc() {
                return c.f;
            }

            /* JADX INFO: renamed from: getUnspecified-usljTpc, reason: not valid java name */
            public final int m2054getUnspecifiedusljTpc() {
                return c.g;
            }

            private a() {
            }
        }

        private /* synthetic */ c(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ c m2043boximpl(int i) {
            return new c(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m2044constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m2045equalsimpl(int i, Object obj) {
            return (obj instanceof c) && i == ((c) obj).m2049unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m2046equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m2047hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m2048toStringimpl(int i) {
            if (m2046equalsimpl0(i, c)) {
                return "Strictness.None";
            }
            if (m2046equalsimpl0(i, d)) {
                return "Strictness.Loose";
            }
            if (m2046equalsimpl0(i, e)) {
                return "Strictness.Normal";
            }
            if (m2046equalsimpl0(i, f)) {
                return "Strictness.Strict";
            }
            return m2046equalsimpl0(i, g) ? "Strictness.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m2045equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m2047hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m2048toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m2049unboximpl() {
            return this.a;
        }
    }

    @db8
    public static final class d {

        @dza
        public static final a b = new a(null);
        public static final int c = m2056constructorimpl(1);
        public static final int d = m2056constructorimpl(2);
        public static final int e = m2056constructorimpl(0);
        public final int a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getDefault-jp8hJ3c, reason: not valid java name */
            public final int m2062getDefaultjp8hJ3c() {
                return d.c;
            }

            /* JADX INFO: renamed from: getPhrase-jp8hJ3c, reason: not valid java name */
            public final int m2063getPhrasejp8hJ3c() {
                return d.d;
            }

            /* JADX INFO: renamed from: getUnspecified-jp8hJ3c, reason: not valid java name */
            public final int m2064getUnspecifiedjp8hJ3c() {
                return d.e;
            }

            private a() {
            }
        }

        private /* synthetic */ d(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ d m2055boximpl(int i) {
            return new d(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m2056constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m2057equalsimpl(int i, Object obj) {
            return (obj instanceof d) && i == ((d) obj).m2061unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m2058equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m2059hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m2060toStringimpl(int i) {
            if (m2058equalsimpl0(i, c)) {
                return "WordBreak.None";
            }
            if (m2058equalsimpl0(i, d)) {
                return "WordBreak.Phrase";
            }
            return m2058equalsimpl0(i, e) ? "WordBreak.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m2057equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m2059hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m2060toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m2061unboximpl() {
            return this.a;
        }
    }

    static {
        b.a aVar = b.b;
        int iM2041getSimplefcGXIks = aVar.m2041getSimplefcGXIks();
        c.a aVar2 = c.b;
        int iM2052getNormalusljTpc = aVar2.m2052getNormalusljTpc();
        d.a aVar3 = d.b;
        c = m2012constructorimpl(ht8.packBytes(iM2041getSimplefcGXIks, iM2052getNormalusljTpc, aVar3.m2062getDefaultjp8hJ3c()));
        d = m2012constructorimpl(ht8.packBytes(aVar.m2039getBalancedfcGXIks(), aVar2.m2051getLooseusljTpc(), aVar3.m2063getPhrasejp8hJ3c()));
        e = m2012constructorimpl(ht8.packBytes(aVar.m2040getHighQualityfcGXIks(), aVar2.m2053getStrictusljTpc(), aVar3.m2062getDefaultjp8hJ3c()));
        f = m2012constructorimpl(0);
    }

    private /* synthetic */ gt8(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ gt8 m2011boximpl(int i) {
        return new gt8(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m2012constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: copy-gijOMQM, reason: not valid java name */
    public static final int m2014copygijOMQM(int i, int i2, int i3, int i4) {
        return m2013constructorimpl(i2, i3, i4);
    }

    /* JADX INFO: renamed from: copy-gijOMQM$default, reason: not valid java name */
    public static /* synthetic */ int m2015copygijOMQM$default(int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = m2018getStrategyfcGXIks(i);
        }
        if ((i5 & 2) != 0) {
            i3 = m2019getStrictnessusljTpc(i);
        }
        if ((i5 & 4) != 0) {
            i4 = m2020getWordBreakjp8hJ3c(i);
        }
        return m2014copygijOMQM(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2016equalsimpl(int i, Object obj) {
        return (obj instanceof gt8) && i == ((gt8) obj).m2023unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2017equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: getStrategy-fcGXIks, reason: not valid java name */
    public static final int m2018getStrategyfcGXIks(int i) {
        return b.m2033constructorimpl(ht8.unpackByte1(i));
    }

    /* JADX INFO: renamed from: getStrictness-usljTpc, reason: not valid java name */
    public static final int m2019getStrictnessusljTpc(int i) {
        return c.m2044constructorimpl(ht8.unpackByte2(i));
    }

    /* JADX INFO: renamed from: getWordBreak-jp8hJ3c, reason: not valid java name */
    public static final int m2020getWordBreakjp8hJ3c(int i) {
        return d.m2056constructorimpl(ht8.unpackByte3(i));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2021hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2022toStringimpl(int i) {
        return "LineBreak(strategy=" + ((Object) b.m2037toStringimpl(m2018getStrategyfcGXIks(i))) + ", strictness=" + ((Object) c.m2048toStringimpl(m2019getStrictnessusljTpc(i))) + ", wordBreak=" + ((Object) d.m2060toStringimpl(m2020getWordBreakjp8hJ3c(i))) + ')';
    }

    public boolean equals(Object obj) {
        return m2016equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2021hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m2022toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2023unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2013constructorimpl(int i, int i2, int i3) {
        return m2012constructorimpl(ht8.packBytes(i, i2, i3));
    }
}
