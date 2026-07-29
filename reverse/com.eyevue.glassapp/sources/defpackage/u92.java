package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nColorModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorModel.kt\nandroidx/compose/ui/graphics/colorspace/ColorModel\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,91:1\n107#2:92\n100#2:93\n100#2:94\n100#2:95\n100#2:96\n*S KotlinDebug\n*F\n+ 1 ColorModel.kt\nandroidx/compose/ui/graphics/colorspace/ColorModel\n*L\n49#1:92\n58#1:93\n65#1:94\n72#1:95\n80#1:96\n*E\n"})
@bk7
public final class u92 {

    @dza
    public static final a b = new a(null);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getCmyk-xdoWZVw, reason: not valid java name */
        public final long m4645getCmykxdoWZVw() {
            return u92.f;
        }

        /* JADX INFO: renamed from: getLab-xdoWZVw, reason: not valid java name */
        public final long m4646getLabxdoWZVw() {
            return u92.e;
        }

        /* JADX INFO: renamed from: getRgb-xdoWZVw, reason: not valid java name */
        public final long m4647getRgbxdoWZVw() {
            return u92.c;
        }

        /* JADX INFO: renamed from: getXyz-xdoWZVw, reason: not valid java name */
        public final long m4648getXyzxdoWZVw() {
            return u92.d;
        }

        private a() {
        }
    }

    static {
        long j = 3;
        long j2 = j << 32;
        c = m4638constructorimpl((((long) 0) & 4294967295L) | j2);
        d = m4638constructorimpl((((long) 1) & 4294967295L) | j2);
        e = m4638constructorimpl(j2 | (((long) 2) & 4294967295L));
        f = m4638constructorimpl((j & 4294967295L) | (((long) 4) << 32));
    }

    private /* synthetic */ u92(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u92 m4637boximpl(long j) {
        return new u92(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4638constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4639equalsimpl(long j, Object obj) {
        return (obj instanceof u92) && j == ((u92) obj).m4644unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4640equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @edf
    public static /* synthetic */ void getComponentCount$annotations() {
    }

    @nu7(from = 1, to = 4)
    /* JADX INFO: renamed from: getComponentCount-impl, reason: not valid java name */
    public static final int m4641getComponentCountimpl(long j) {
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4642hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4643toStringimpl(long j) {
        if (m4640equalsimpl0(j, c)) {
            return "Rgb";
        }
        if (m4640equalsimpl0(j, d)) {
            return "Xyz";
        }
        if (m4640equalsimpl0(j, e)) {
            return "Lab";
        }
        return m4640equalsimpl0(j, f) ? "Cmyk" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4639equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4642hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4643toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4644unboximpl() {
        return this.a;
    }
}
