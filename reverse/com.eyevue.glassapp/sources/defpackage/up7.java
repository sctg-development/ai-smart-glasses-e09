package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nInlineDensity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineDensity.kt\nandroidx/compose/foundation/text/modifiers/InlineDensity\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,50:1\n63#2,3:51\n72#2:54\n86#2:56\n22#3:55\n22#3:57\n*S KotlinDebug\n*F\n+ 1 InlineDensity.kt\nandroidx/compose/foundation/text/modifiers/InlineDensity\n*L\n32#1:51,3\n37#1:54\n40#1:56\n37#1:55\n40#1:57\n*E\n"})
public final class up7 {

    @dza
    public static final a b = new a(null);
    public static final long c = m4693constructorimpl(Float.NaN, Float.NaN);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-L26CHvs, reason: not valid java name */
        public final long m4703getUnspecifiedL26CHvs() {
            return up7.c;
        }

        private a() {
        }
    }

    private /* synthetic */ up7(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ up7 m4692boximpl(long j) {
        return new up7(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m4694constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4696equalsimpl(long j, Object obj) {
        return (obj instanceof up7) && j == ((up7) obj).m4702unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4697equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getDensity-impl, reason: not valid java name */
    public static final float m4698getDensityimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getFontScale-impl, reason: not valid java name */
    public static final float m4699getFontScaleimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4700hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4701toStringimpl(long j) {
        return "InlineDensity(density=" + m4698getDensityimpl(j) + ", fontScale=" + m4699getFontScaleimpl(j) + ')';
    }

    public boolean equals(Object obj) {
        return m4696equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4700hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4701toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4702unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4695constructorimpl(@dza cz3 cz3Var) {
        return m4693constructorimpl(cz3Var.getDensity(), cz3Var.getFontScale());
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4693constructorimpl(float f, float f2) {
        return m4694constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }
}
