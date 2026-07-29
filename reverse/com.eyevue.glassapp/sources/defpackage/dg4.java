package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpSize\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,576:1\n72#2:577\n86#2:580\n63#2,3:583\n63#2,3:588\n63#2,3:593\n63#2,3:598\n63#2,3:603\n63#2,3:608\n63#2,3:613\n22#3:578\n22#3:581\n168#4:579\n168#4:582\n482#4:616\n56#5:586\n56#5:587\n50#5:591\n50#5:592\n86#5:596\n86#5:597\n83#5:601\n83#5:602\n71#5:606\n71#5:607\n68#5:611\n68#5:612\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpSize\n*L\n376#1:577\n382#1:580\n389#1:583,3\n398#1:588,3\n410#1:593,3\n424#1:598,3\n432#1:603,3\n440#1:608,3\n448#1:613,3\n376#1:578\n382#1:581\n376#1:579\n382#1:582\n456#1:616\n399#1:586\n400#1:587\n411#1:591\n412#1:592\n425#1:596\n426#1:597\n433#1:601\n434#1:602\n441#1:606\n442#1:607\n449#1:611\n450#1:612\n*E\n"})
@bk7
public final class dg4 {

    @dza
    public static final a b = new a(null);
    public static final long c = m1324constructorimpl(0);
    public static final long d = m1324constructorimpl(rp7.d);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-MYxV2XQ, reason: not valid java name */
        public final long m1342getUnspecifiedMYxV2XQ() {
            return dg4.d;
        }

        /* JADX INFO: renamed from: getZero-MYxV2XQ, reason: not valid java name */
        public final long m1343getZeroMYxV2XQ() {
            return dg4.c;
        }

        private a() {
        }
    }

    private /* synthetic */ dg4(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ dg4 m1321boximpl(long j) {
        return new dg4(j);
    }

    @edf
    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public static final float m1322component1D9Ej5fM(long j) {
        return m1333getWidthD9Ej5fM(j);
    }

    @edf
    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public static final float m1323component2D9Ej5fM(long j) {
        return m1331getHeightD9Ej5fM(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1324constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-DwJknco, reason: not valid java name */
    public static final long m1325copyDwJknco(long j, float f, float f2) {
        return m1324constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
    }

    /* JADX INFO: renamed from: copy-DwJknco$default, reason: not valid java name */
    public static /* synthetic */ long m1326copyDwJknco$default(long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = m1333getWidthD9Ej5fM(j);
        }
        if ((i & 2) != 0) {
            f2 = m1331getHeightD9Ej5fM(j);
        }
        return m1325copyDwJknco(j, f, f2);
    }

    @edf
    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m1328divGh9hcWk(long j, int i) {
        float f = i;
        return m1324constructorimpl((((long) Float.floatToRawIntBits(yf4.m5426constructorimpl(m1333getWidthD9Ej5fM(j) / f))) << 32) | (((long) Float.floatToRawIntBits(yf4.m5426constructorimpl(m1331getHeightD9Ej5fM(j) / f))) & 4294967295L));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1329equalsimpl(long j, Object obj) {
        return (obj instanceof dg4) && j == ((dg4) obj).m1341unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1330equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m1331getHeightD9Ej5fM(long j) {
        return yf4.m5426constructorimpl(Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    @edf
    /* JADX INFO: renamed from: getHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1332getHeightD9Ej5fM$annotations() {
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m1333getWidthD9Ej5fM(long j) {
        return yf4.m5426constructorimpl(Float.intBitsToFloat((int) (j >> 32)));
    }

    @edf
    /* JADX INFO: renamed from: getWidth-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1334getWidthD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1335hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @edf
    /* JADX INFO: renamed from: minus-e_xh8Ic, reason: not valid java name */
    public static final long m1336minuse_xh8Ic(long j, long j2) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(m1333getWidthD9Ej5fM(j) - m1333getWidthD9Ej5fM(j2));
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(m1331getHeightD9Ej5fM(j) - m1331getHeightD9Ej5fM(j2));
        return m1324constructorimpl((((long) Float.floatToRawIntBits(fM5426constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM5426constructorimpl2))));
    }

    @edf
    /* JADX INFO: renamed from: plus-e_xh8Ic, reason: not valid java name */
    public static final long m1337pluse_xh8Ic(long j, long j2) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(m1333getWidthD9Ej5fM(j) + m1333getWidthD9Ej5fM(j2));
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(m1331getHeightD9Ej5fM(j) + m1331getHeightD9Ej5fM(j2));
        return m1324constructorimpl((((long) Float.floatToRawIntBits(fM5426constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM5426constructorimpl2))));
    }

    @edf
    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m1339timesGh9hcWk(long j, int i) {
        float f = i;
        return m1324constructorimpl((((long) Float.floatToRawIntBits(yf4.m5426constructorimpl(m1333getWidthD9Ej5fM(j) * f))) << 32) | (((long) Float.floatToRawIntBits(yf4.m5426constructorimpl(m1331getHeightD9Ej5fM(j) * f))) & 4294967295L));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1340toStringimpl(long j) {
        if (j == rp7.d) {
            return "DpSize.Unspecified";
        }
        return ((Object) yf4.m5437toStringimpl(m1333getWidthD9Ej5fM(j))) + " x " + ((Object) yf4.m5437toStringimpl(m1331getHeightD9Ej5fM(j)));
    }

    public boolean equals(Object obj) {
        return m1329equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1335hashCodeimpl(this.a);
    }

    @dza
    @edf
    public String toString() {
        return m1340toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1341unboximpl() {
        return this.a;
    }

    @edf
    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m1327divGh9hcWk(long j, float f) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(m1333getWidthD9Ej5fM(j) / f);
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(m1331getHeightD9Ej5fM(j) / f);
        return m1324constructorimpl((((long) Float.floatToRawIntBits(fM5426constructorimpl)) << 32) | (((long) Float.floatToRawIntBits(fM5426constructorimpl2)) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m1338timesGh9hcWk(long j, float f) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(m1333getWidthD9Ej5fM(j) * f);
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(m1331getHeightD9Ej5fM(j) * f);
        return m1324constructorimpl((((long) Float.floatToRawIntBits(fM5426constructorimpl)) << 32) | (((long) Float.floatToRawIntBits(fM5426constructorimpl2)) & 4294967295L));
    }
}
