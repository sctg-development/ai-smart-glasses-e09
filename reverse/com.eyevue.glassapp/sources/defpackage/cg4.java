package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpRect\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,576:1\n50#2:577\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpRect\n*L\n554#1:577\n*E\n"})
public final class cg4 {

    @dza
    public static final a e = new a(null);
    public static final int f = 0;
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ cg4(float f2, float f3, float f4, float f5, oo3 oo3Var) {
        this(f2, f3, f4, f5);
    }

    /* JADX INFO: renamed from: copy-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ cg4 m1023copya9UjIt4$default(cg4 cg4Var, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f2 = cg4Var.a;
        }
        if ((i & 2) != 0) {
            f3 = cg4Var.b;
        }
        if ((i & 4) != 0) {
            f4 = cg4Var.c;
        }
        if ((i & 8) != 0) {
            f5 = cg4Var.d;
        }
        return cg4Var.m1032copya9UjIt4(f2, f3, f4, f5);
    }

    @edf
    /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1024getBottomD9Ej5fM$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getLeft-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1025getLeftD9Ej5fM$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getRight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1026getRightD9Ej5fM$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1027getTopD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m1028component1D9Ej5fM() {
        return this.a;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m1029component2D9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m1030component3D9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m1031component4D9Ej5fM() {
        return this.d;
    }

    @dza
    /* JADX INFO: renamed from: copy-a9UjIt4, reason: not valid java name */
    public final cg4 m1032copya9UjIt4(float f2, float f3, float f4, float f5) {
        return new cg4(f2, f3, f4, f5, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg4)) {
            return false;
        }
        cg4 cg4Var = (cg4) obj;
        return yf4.m5431equalsimpl0(this.a, cg4Var.a) && yf4.m5431equalsimpl0(this.b, cg4Var.b) && yf4.m5431equalsimpl0(this.c, cg4Var.c) && yf4.m5431equalsimpl0(this.d, cg4Var.d);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m1033getBottomD9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: getLeft-D9Ej5fM, reason: not valid java name */
    public final float m1034getLeftD9Ej5fM() {
        return this.a;
    }

    /* JADX INFO: renamed from: getRight-D9Ej5fM, reason: not valid java name */
    public final float m1035getRightD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m1036getTopD9Ej5fM() {
        return this.b;
    }

    public int hashCode() {
        return (((((yf4.m5432hashCodeimpl(this.a) * 31) + yf4.m5432hashCodeimpl(this.b)) * 31) + yf4.m5432hashCodeimpl(this.c)) * 31) + yf4.m5432hashCodeimpl(this.d);
    }

    @dza
    public String toString() {
        return "DpRect(left=" + ((Object) yf4.m5437toStringimpl(this.a)) + ", top=" + ((Object) yf4.m5437toStringimpl(this.b)) + ", right=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", bottom=" + ((Object) yf4.m5437toStringimpl(this.d)) + ')';
    }

    public /* synthetic */ cg4(long j, long j2, oo3 oo3Var) {
        this(j, j2);
    }

    private cg4(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
    }

    private cg4(long j, long j2) {
        this(bg4.m891getXD9Ej5fM(j), bg4.m893getYD9Ej5fM(j), yf4.m5426constructorimpl(bg4.m891getXD9Ej5fM(j) + dg4.m1333getWidthD9Ej5fM(j2)), yf4.m5426constructorimpl(bg4.m893getYD9Ej5fM(j) + dg4.m1331getHeightD9Ej5fM(j2)), null);
    }
}
