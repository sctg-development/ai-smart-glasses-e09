package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nCornerRadius.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,164:1\n72#2:165\n86#2:167\n22#3:166\n22#3:168\n*S KotlinDebug\n*F\n+ 1 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n49#1:165\n53#1:167\n49#1:166\n53#1:168\n*E\n"})
@bk7
public final class o03 {

    @dza
    public static final a b = new a(null);
    public static final long c = p03.CornerRadius$default(0.0f, 0.0f, 2, null);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getZero-kKHJgLs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3543getZerokKHJgLs$annotations() {
        }

        /* JADX INFO: renamed from: getZero-kKHJgLs, reason: not valid java name */
        public final long m3544getZerokKHJgLs() {
            return o03.c;
        }

        private a() {
        }
    }

    private /* synthetic */ o03(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ o03 m3525boximpl(long j) {
        return new o03(j);
    }

    @edf
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m3526component1impl(long j) {
        return m3534getXimpl(j);
    }

    @edf
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m3527component2impl(long j) {
        return m3535getYimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m3528constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-OHQCggk, reason: not valid java name */
    public static final long m3529copyOHQCggk(long j, float f, float f2) {
        return p03.CornerRadius(f, f2);
    }

    /* JADX INFO: renamed from: copy-OHQCggk$default, reason: not valid java name */
    public static /* synthetic */ long m3530copyOHQCggk$default(long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = m3534getXimpl(j);
        }
        if ((i & 2) != 0) {
            f2 = m3535getYimpl(j);
        }
        return m3529copyOHQCggk(j, f, f2);
    }

    @edf
    /* JADX INFO: renamed from: div-Bz7bX_o, reason: not valid java name */
    public static final long m3531divBz7bX_o(long j, float f) {
        return p03.CornerRadius(m3534getXimpl(j) / f, m3535getYimpl(j) / f);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3532equalsimpl(long j, Object obj) {
        return (obj instanceof o03) && j == ((o03) obj).m3542unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3533equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @edf
    public static /* synthetic */ void getX$annotations() {
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m3534getXimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    @edf
    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m3535getYimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3536hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @edf
    /* JADX INFO: renamed from: minus-vF7b-mM, reason: not valid java name */
    public static final long m3537minusvF7bmM(long j, long j2) {
        return p03.CornerRadius(m3534getXimpl(j) - m3534getXimpl(j2), m3535getYimpl(j) - m3535getYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: plus-vF7b-mM, reason: not valid java name */
    public static final long m3538plusvF7bmM(long j, long j2) {
        return p03.CornerRadius(m3534getXimpl(j) + m3534getXimpl(j2), m3535getYimpl(j) + m3535getYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: times-Bz7bX_o, reason: not valid java name */
    public static final long m3539timesBz7bX_o(long j, float f) {
        return p03.CornerRadius(m3534getXimpl(j) * f, m3535getYimpl(j) * f);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3540toStringimpl(long j) {
        if (m3534getXimpl(j) == m3535getYimpl(j)) {
            return "CornerRadius.circular(" + xq6.toStringAsFixed(m3534getXimpl(j), 1) + ')';
        }
        return "CornerRadius.elliptical(" + xq6.toStringAsFixed(m3534getXimpl(j), 1) + ", " + xq6.toStringAsFixed(m3535getYimpl(j), 1) + ')';
    }

    @edf
    /* JADX INFO: renamed from: unaryMinus-kKHJgLs, reason: not valid java name */
    public static final long m3541unaryMinuskKHJgLs(long j) {
        return p03.CornerRadius(-m3534getXimpl(j), -m3535getYimpl(j));
    }

    public boolean equals(Object obj) {
        return m3532equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3536hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3540toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3542unboximpl() {
        return this.a;
    }
}
