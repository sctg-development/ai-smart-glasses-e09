package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nScaleFactor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactor\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,199:1\n42#2,7:200\n42#2,7:209\n72#3:207\n86#3:216\n22#4:208\n22#4:217\n*S KotlinDebug\n*F\n+ 1 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactor\n*L\n49#1:200,7\n63#1:209,7\n52#1:207\n66#1:216\n52#1:208\n66#1:217\n*E\n"})
@bk7
public final class a4e {

    @dza
    public static final a b = new a(null);
    public static final long c = b4e.ScaleFactor(Float.NaN, Float.NaN);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-_hLwfpc$annotations, reason: not valid java name */
        public static /* synthetic */ void m29getUnspecified_hLwfpc$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-_hLwfpc, reason: not valid java name */
        public final long m30getUnspecified_hLwfpc() {
            return a4e.c;
        }

        private a() {
        }
    }

    private /* synthetic */ a4e(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a4e m14boximpl(long j) {
        return new a4e(j);
    }

    @edf
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m15component1impl(long j) {
        return m23getScaleXimpl(j);
    }

    @edf
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m16component2impl(long j) {
        return m24getScaleYimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m17constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-8GGzs04, reason: not valid java name */
    public static final long m18copy8GGzs04(long j, float f, float f2) {
        return b4e.ScaleFactor(f, f2);
    }

    /* JADX INFO: renamed from: copy-8GGzs04$default, reason: not valid java name */
    public static /* synthetic */ long m19copy8GGzs04$default(long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = m23getScaleXimpl(j);
        }
        if ((i & 2) != 0) {
            f2 = m24getScaleYimpl(j);
        }
        return m18copy8GGzs04(j, f, f2);
    }

    @edf
    /* JADX INFO: renamed from: div-44nBxM0, reason: not valid java name */
    public static final long m20div44nBxM0(long j, float f) {
        return b4e.ScaleFactor(m23getScaleXimpl(j) / f, m24getScaleYimpl(j) / f);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21equalsimpl(long j, Object obj) {
        return (obj instanceof a4e) && j == ((a4e) obj).m28unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m22equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @edf
    public static /* synthetic */ void getScaleX$annotations() {
    }

    /* JADX INFO: renamed from: getScaleX-impl, reason: not valid java name */
    public static final float m23getScaleXimpl(long j) {
        if (!(j != c)) {
            op7.throwIllegalStateException("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j >> 32));
    }

    @edf
    public static /* synthetic */ void getScaleY$annotations() {
    }

    /* JADX INFO: renamed from: getScaleY-impl, reason: not valid java name */
    public static final float m24getScaleYimpl(long j) {
        if (!(j != c)) {
            op7.throwIllegalStateException("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m25hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @edf
    /* JADX INFO: renamed from: times-44nBxM0, reason: not valid java name */
    public static final long m26times44nBxM0(long j, float f) {
        return b4e.ScaleFactor(m23getScaleXimpl(j) * f, m24getScaleYimpl(j) * f);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m27toStringimpl(long j) {
        return "ScaleFactor(" + b4e.roundToTenths(m23getScaleXimpl(j)) + ", " + b4e.roundToTenths(m24getScaleYimpl(j)) + ')';
    }

    public boolean equals(Object obj) {
        return m21equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m25hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m27toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m28unboximpl() {
        return this.a;
    }
}
