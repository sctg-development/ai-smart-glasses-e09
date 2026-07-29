package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nTextUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,389:1\n22#2:390\n*S KotlinDebug\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n243#1:390\n*E\n"})
@bk7
public final class d7g {

    @dza
    public static final a b = new a(null);

    @dza
    public static final f7g[] c;
    public static final long d;
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-XSAIIZE$annotations, reason: not valid java name */
        public static /* synthetic */ void m1266getUnspecifiedXSAIIZE$annotations() {
        }

        @dza
        public final f7g[] getTextUnitTypes$ui_unit_release() {
            return d7g.c;
        }

        /* JADX INFO: renamed from: getUnspecified-XSAIIZE, reason: not valid java name */
        public final long m1267getUnspecifiedXSAIIZE() {
            return d7g.d;
        }

        private a() {
        }
    }

    static {
        f7g.a aVar = f7g.b;
        c = new f7g[]{f7g.m1770boximpl(aVar.m1779getUnspecifiedUIouoOA()), f7g.m1770boximpl(aVar.m1778getSpUIouoOA()), f7g.m1770boximpl(aVar.m1777getEmUIouoOA())};
        d = e7g.pack(0L, Float.NaN);
    }

    private /* synthetic */ d7g(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d7g m1246boximpl(long j) {
        return new d7g(j);
    }

    /* JADX INFO: renamed from: compareTo--R2X_6o, reason: not valid java name */
    public static final int m1247compareToR2X_6o(long j, long j2) {
        e7g.m1561checkArithmeticNB67dxo(j, j2);
        return Float.compare(m1256getValueimpl(j), m1256getValueimpl(j2));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1248constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m1250divkPz2Gy4(long j, float f) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), m1256getValueimpl(j) / f);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1252equalsimpl(long j, Object obj) {
        return (obj instanceof d7g) && j == ((d7g) obj).m1265unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1253equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @o1d
    public static /* synthetic */ void getRawType$annotations() {
    }

    /* JADX INFO: renamed from: getRawType-impl, reason: not valid java name */
    public static final long m1254getRawTypeimpl(long j) {
        return j & e7g.a;
    }

    /* JADX INFO: renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m1255getTypeUIouoOA(long j) {
        return c[(int) (m1254getRawTypeimpl(j) >>> 32)].m1776unboximpl();
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m1256getValueimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1257hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m1258isEmimpl(long j) {
        return m1254getRawTypeimpl(j) == 8589934592L;
    }

    /* JADX INFO: renamed from: isSp-impl, reason: not valid java name */
    public static final boolean m1259isSpimpl(long j) {
        return m1254getRawTypeimpl(j) == 4294967296L;
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m1261timeskPz2Gy4(long j, float f) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), m1256getValueimpl(j) * f);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1263toStringimpl(long j) {
        long jM1255getTypeUIouoOA = m1255getTypeUIouoOA(j);
        f7g.a aVar = f7g.b;
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1779getUnspecifiedUIouoOA())) {
            return "Unspecified";
        }
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
            return m1256getValueimpl(j) + ".sp";
        }
        if (!f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA())) {
            return "Invalid";
        }
        return m1256getValueimpl(j) + ".em";
    }

    /* JADX INFO: renamed from: unaryMinus-XSAIIZE, reason: not valid java name */
    public static final long m1264unaryMinusXSAIIZE(long j) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), -m1256getValueimpl(j));
    }

    public boolean equals(Object obj) {
        return m1252equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1257hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1263toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1265unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m1249divkPz2Gy4(long j, double d2) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), (float) (((double) m1256getValueimpl(j)) / d2));
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m1260timeskPz2Gy4(long j, double d2) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), (float) (((double) m1256getValueimpl(j)) * d2));
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m1251divkPz2Gy4(long j, int i) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), m1256getValueimpl(j) / i);
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m1262timeskPz2Gy4(long j, int i) {
        e7g.m1560checkArithmeticR2X_6o(j);
        return e7g.pack(m1254getRawTypeimpl(j), m1256getValueimpl(j) * i);
    }
}
