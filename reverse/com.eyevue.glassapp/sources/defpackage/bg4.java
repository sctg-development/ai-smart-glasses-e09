package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpOffset\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,576:1\n72#2:577\n86#2:580\n63#2,3:583\n63#2,3:588\n63#2,3:593\n22#3:578\n22#3:581\n168#4:579\n168#4:582\n324#4:596\n56#5:586\n56#5:587\n50#5:591\n50#5:592\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpOffset\n*L\n260#1:577\n266#1:580\n272#1:583,3\n279#1:588,3\n290#1:593,3\n260#1:578\n266#1:581\n260#1:579\n266#1:582\n298#1:596\n280#1:586\n281#1:587\n291#1:591\n292#1:592\n*E\n"})
@bk7
public final class bg4 {

    @dza
    public static final a b = new a(null);
    public static final long c = m886constructorimpl(0);
    public static final long d = m886constructorimpl(rp7.d);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-RKDOV3M, reason: not valid java name */
        public final long m900getUnspecifiedRKDOV3M() {
            return bg4.d;
        }

        /* JADX INFO: renamed from: getZero-RKDOV3M, reason: not valid java name */
        public final long m901getZeroRKDOV3M() {
            return bg4.c;
        }

        private a() {
        }
    }

    private /* synthetic */ bg4(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ bg4 m885boximpl(long j) {
        return new bg4(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m886constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-tPigGR8, reason: not valid java name */
    public static final long m887copytPigGR8(long j, float f, float f2) {
        return m886constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
    }

    /* JADX INFO: renamed from: copy-tPigGR8$default, reason: not valid java name */
    public static /* synthetic */ long m888copytPigGR8$default(long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = m891getXD9Ej5fM(j);
        }
        if ((i & 2) != 0) {
            f2 = m893getYD9Ej5fM(j);
        }
        return m887copytPigGR8(j, f, f2);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m889equalsimpl(long j, Object obj) {
        return (obj instanceof bg4) && j == ((bg4) obj).m899unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m890equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public static final float m891getXD9Ej5fM(long j) {
        return yf4.m5426constructorimpl(Float.intBitsToFloat((int) (j >> 32)));
    }

    @edf
    /* JADX INFO: renamed from: getX-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m892getXD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public static final float m893getYD9Ej5fM(long j) {
        return yf4.m5426constructorimpl(Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    @edf
    /* JADX INFO: renamed from: getY-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m894getYD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m895hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @edf
    /* JADX INFO: renamed from: minus-CB-Mgk4, reason: not valid java name */
    public static final long m896minusCBMgk4(long j, long j2) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(m891getXD9Ej5fM(j) - m891getXD9Ej5fM(j2));
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(m893getYD9Ej5fM(j) - m893getYD9Ej5fM(j2));
        return m886constructorimpl((((long) Float.floatToRawIntBits(fM5426constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM5426constructorimpl2))));
    }

    @edf
    /* JADX INFO: renamed from: plus-CB-Mgk4, reason: not valid java name */
    public static final long m897plusCBMgk4(long j, long j2) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(m891getXD9Ej5fM(j) + m891getXD9Ej5fM(j2));
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(m893getYD9Ej5fM(j) + m893getYD9Ej5fM(j2));
        return m886constructorimpl((((long) Float.floatToRawIntBits(fM5426constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM5426constructorimpl2))));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m898toStringimpl(long j) {
        if (j == rp7.d) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) yf4.m5437toStringimpl(m891getXD9Ej5fM(j))) + ", " + ((Object) yf4.m5437toStringimpl(m893getYD9Ej5fM(j))) + ')';
    }

    public boolean equals(Object obj) {
        return m889equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m895hashCodeimpl(this.a);
    }

    @dza
    @edf
    public String toString() {
        return m898toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m899unboximpl() {
        return this.a;
    }
}
