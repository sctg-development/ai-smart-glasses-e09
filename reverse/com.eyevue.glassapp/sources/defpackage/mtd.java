package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRoundedCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShapeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,201:1\n148#2:202\n148#2:203\n148#2:204\n148#2:205\n*S KotlinDebug\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShapeKt\n*L\n148#1:202\n149#1:203\n150#1:204\n151#1:205\n*E\n"})
public final class mtd {

    @dza
    public static final ltd a = RoundedCornerShape(50);

    @dza
    public static final ltd RoundedCornerShape(@dza s03 s03Var) {
        return new ltd(s03Var, s03Var, s03Var, s03Var);
    }

    public static /* synthetic */ ltd RoundedCornerShape$default(float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return RoundedCornerShape(f, f2, f3, f4);
    }

    @dza
    /* JADX INFO: renamed from: RoundedCornerShape-0680j_4, reason: not valid java name */
    public static final ltd m3304RoundedCornerShape0680j_4(float f) {
        return RoundedCornerShape(t03.m4461CornerSize0680j_4(f));
    }

    @dza
    /* JADX INFO: renamed from: RoundedCornerShape-a9UjIt4, reason: not valid java name */
    public static final ltd m3305RoundedCornerShapea9UjIt4(float f, float f2, float f3, float f4) {
        return new ltd(t03.m4461CornerSize0680j_4(f), t03.m4461CornerSize0680j_4(f2), t03.m4461CornerSize0680j_4(f3), t03.m4461CornerSize0680j_4(f4));
    }

    /* JADX INFO: renamed from: RoundedCornerShape-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ ltd m3306RoundedCornerShapea9UjIt4$default(float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = yf4.m5426constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = yf4.m5426constructorimpl(0);
        }
        return m3305RoundedCornerShapea9UjIt4(f, f2, f3, f4);
    }

    @dza
    public static final ltd getCircleShape() {
        return a;
    }

    @dza
    public static final ltd RoundedCornerShape(float f) {
        return RoundedCornerShape(t03.CornerSize(f));
    }

    public static /* synthetic */ ltd RoundedCornerShape$default(int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        return RoundedCornerShape(i, i2, i3, i4);
    }

    @dza
    public static final ltd RoundedCornerShape(int i) {
        return RoundedCornerShape(t03.CornerSize(i));
    }

    @dza
    public static final ltd RoundedCornerShape(float f, float f2, float f3, float f4) {
        return new ltd(t03.CornerSize(f), t03.CornerSize(f2), t03.CornerSize(f3), t03.CornerSize(f4));
    }

    @dza
    public static final ltd RoundedCornerShape(@nu7(from = 0, to = 100) int i, @nu7(from = 0, to = 100) int i2, @nu7(from = 0, to = 100) int i3, @nu7(from = 0, to = 100) int i4) {
        return new ltd(t03.CornerSize(i), t03.CornerSize(i2), t03.CornerSize(i3), t03.CornerSize(i4));
    }
}
