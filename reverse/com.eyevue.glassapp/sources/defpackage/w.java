package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAbsoluteRoundedCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsoluteRoundedCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteRoundedCornerShapeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,196:1\n148#2:197\n148#2:198\n148#2:199\n148#2:200\n*S KotlinDebug\n*F\n+ 1 AbsoluteRoundedCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteRoundedCornerShapeKt\n*L\n143#1:197\n144#1:198\n145#1:199\n146#1:200\n*E\n"})
public final class w {
    @dza
    public static final v AbsoluteRoundedCornerShape(@dza s03 s03Var) {
        return new v(s03Var, s03Var, s03Var, s03Var);
    }

    public static /* synthetic */ v AbsoluteRoundedCornerShape$default(float f, float f2, float f3, float f4, int i, Object obj) {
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
        return AbsoluteRoundedCornerShape(f, f2, f3, f4);
    }

    @dza
    /* JADX INFO: renamed from: AbsoluteRoundedCornerShape-0680j_4, reason: not valid java name */
    public static final v m4987AbsoluteRoundedCornerShape0680j_4(float f) {
        return AbsoluteRoundedCornerShape(t03.m4461CornerSize0680j_4(f));
    }

    @dza
    /* JADX INFO: renamed from: AbsoluteRoundedCornerShape-a9UjIt4, reason: not valid java name */
    public static final v m4988AbsoluteRoundedCornerShapea9UjIt4(float f, float f2, float f3, float f4) {
        return new v(t03.m4461CornerSize0680j_4(f), t03.m4461CornerSize0680j_4(f2), t03.m4461CornerSize0680j_4(f3), t03.m4461CornerSize0680j_4(f4));
    }

    /* JADX INFO: renamed from: AbsoluteRoundedCornerShape-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ v m4989AbsoluteRoundedCornerShapea9UjIt4$default(float f, float f2, float f3, float f4, int i, Object obj) {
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
        return m4988AbsoluteRoundedCornerShapea9UjIt4(f, f2, f3, f4);
    }

    @dza
    public static final v AbsoluteRoundedCornerShape(float f) {
        return AbsoluteRoundedCornerShape(t03.CornerSize(f));
    }

    public static /* synthetic */ v AbsoluteRoundedCornerShape$default(int i, int i2, int i3, int i4, int i5, Object obj) {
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
        return AbsoluteRoundedCornerShape(i, i2, i3, i4);
    }

    @dza
    public static final v AbsoluteRoundedCornerShape(int i) {
        return AbsoluteRoundedCornerShape(t03.CornerSize(i));
    }

    @dza
    public static final v AbsoluteRoundedCornerShape(float f, float f2, float f3, float f4) {
        return new v(t03.CornerSize(f), t03.CornerSize(f2), t03.CornerSize(f3), t03.CornerSize(f4));
    }

    @dza
    public static final v AbsoluteRoundedCornerShape(@nu7(from = 0, to = 100) int i, @nu7(from = 0, to = 100) int i2, @nu7(from = 0, to = 100) int i3, @nu7(from = 0, to = 100) int i4) {
        return new v(t03.CornerSize(i), t03.CornerSize(i2), t03.CornerSize(i3), t03.CornerSize(i4));
    }
}
