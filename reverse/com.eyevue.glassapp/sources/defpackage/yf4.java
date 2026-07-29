package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,576:1\n131#2:577\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n95#1:577\n*E\n"})
@bk7
public final class yf4 implements Comparable<yf4> {

    @dza
    public static final a b = new a(null);
    public static final float c = m5426constructorimpl(0.0f);
    public static final float d = m5426constructorimpl(Float.POSITIVE_INFINITY);
    public static final float e = m5426constructorimpl(Float.NaN);
    public final float a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getHairline-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m5441getHairlineD9Ej5fM$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getInfinity-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m5442getInfinityD9Ej5fM$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m5443getUnspecifiedD9Ej5fM$annotations() {
        }

        /* JADX INFO: renamed from: getHairline-D9Ej5fM, reason: not valid java name */
        public final float m5444getHairlineD9Ej5fM() {
            return yf4.c;
        }

        /* JADX INFO: renamed from: getInfinity-D9Ej5fM, reason: not valid java name */
        public final float m5445getInfinityD9Ej5fM() {
            return yf4.d;
        }

        /* JADX INFO: renamed from: getUnspecified-D9Ej5fM, reason: not valid java name */
        public final float m5446getUnspecifiedD9Ej5fM() {
            return yf4.e;
        }

        private a() {
        }
    }

    private /* synthetic */ yf4(float f) {
        this.a = f;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ yf4 m5424boximpl(float f) {
        return new yf4(f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m5426constructorimpl(float f) {
        return f;
    }

    @edf
    /* JADX INFO: renamed from: div-0680j_4, reason: not valid java name */
    public static final float m5427div0680j_4(float f, float f2) {
        return f / f2;
    }

    @edf
    /* JADX INFO: renamed from: div-u2uoSUM, reason: not valid java name */
    public static final float m5428divu2uoSUM(float f, float f2) {
        return m5426constructorimpl(f / f2);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5430equalsimpl(float f, Object obj) {
        return (obj instanceof yf4) && Float.compare(f, ((yf4) obj).m5440unboximpl()) == 0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5431equalsimpl0(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5432hashCodeimpl(float f) {
        return Float.hashCode(f);
    }

    @edf
    /* JADX INFO: renamed from: minus-5rwHm24, reason: not valid java name */
    public static final float m5433minus5rwHm24(float f, float f2) {
        return m5426constructorimpl(f - f2);
    }

    @edf
    /* JADX INFO: renamed from: plus-5rwHm24, reason: not valid java name */
    public static final float m5434plus5rwHm24(float f, float f2) {
        return m5426constructorimpl(f + f2);
    }

    @edf
    /* JADX INFO: renamed from: times-u2uoSUM, reason: not valid java name */
    public static final float m5435timesu2uoSUM(float f, float f2) {
        return m5426constructorimpl(f * f2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5437toStringimpl(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @edf
    /* JADX INFO: renamed from: unaryMinus-D9Ej5fM, reason: not valid java name */
    public static final float m5438unaryMinusD9Ej5fM(float f) {
        return m5426constructorimpl(-f);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(yf4 yf4Var) {
        return m5439compareTo0680j_4(yf4Var.m5440unboximpl());
    }

    @edf
    /* JADX INFO: renamed from: compareTo-0680j_4, reason: not valid java name */
    public int m5439compareTo0680j_4(float f) {
        return m5425compareTo0680j_4(this.a, f);
    }

    public boolean equals(Object obj) {
        return m5430equalsimpl(this.a, obj);
    }

    public final float getValue() {
        return this.a;
    }

    public int hashCode() {
        return m5432hashCodeimpl(this.a);
    }

    @dza
    @edf
    public String toString() {
        return m5437toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float m5440unboximpl() {
        return this.a;
    }

    @edf
    /* JADX INFO: renamed from: compareTo-0680j_4, reason: not valid java name */
    public static int m5425compareTo0680j_4(float f, float f2) {
        return Float.compare(f, f2);
    }

    @edf
    /* JADX INFO: renamed from: div-u2uoSUM, reason: not valid java name */
    public static final float m5429divu2uoSUM(float f, int i) {
        return m5426constructorimpl(f / i);
    }

    @edf
    /* JADX INFO: renamed from: times-u2uoSUM, reason: not valid java name */
    public static final float m5436timesu2uoSUM(float f, int i) {
        return m5426constructorimpl(f * i);
    }
}
