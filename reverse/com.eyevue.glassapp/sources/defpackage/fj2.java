package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComplexDouble.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDoubleKt\n+ 2 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDouble\n*L\n1#1,113:1\n103#1:114\n107#1:120\n103#1:124\n103#1:135\n35#2,2:115\n54#2,3:117\n66#2,3:121\n35#2,2:125\n54#2,3:127\n35#2,2:130\n66#2,3:132\n35#2,2:136\n54#2,3:138\n*S KotlinDebug\n*F\n+ 1 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDoubleKt\n*L\n88#1:114\n89#1:120\n89#1:124\n107#1:135\n88#1:115,2\n88#1:117,3\n89#1:121,3\n89#1:125,2\n89#1:127,3\n103#1:130,2\n107#1:132,3\n107#1:136,2\n111#1:138,3\n*E\n"})
public final class fj2 {
    @dza
    public static final zvb<ej2, ej2> complexQuadraticFormula(double d, double d2, double d3) {
        double d4 = (d2 * d2) - ((4.0d * d) * d3);
        double d5 = 1.0d / (d * 2.0d);
        double d6 = -d2;
        ej2 ej2VarComplexSqrt = complexSqrt(d4);
        ej2VarComplexSqrt.a += d6;
        ej2VarComplexSqrt.a *= d5;
        ej2VarComplexSqrt.b *= d5;
        ej2 ej2VarComplexSqrt2 = complexSqrt(d4);
        double d7 = -1;
        ej2VarComplexSqrt2.a *= d7;
        ej2VarComplexSqrt2.b *= d7;
        ej2VarComplexSqrt2.a += d6;
        ej2VarComplexSqrt2.a *= d5;
        ej2VarComplexSqrt2.b *= d5;
        return rtg.to(ej2VarComplexSqrt, ej2VarComplexSqrt2);
    }

    @dza
    public static final ej2 complexSqrt(double d) {
        return d < 0.0d ? new ej2(0.0d, Math.sqrt(Math.abs(d))) : new ej2(Math.sqrt(d), 0.0d);
    }

    @dza
    public static final ej2 minus(double d, @dza ej2 ej2Var) {
        double d2 = -1;
        ej2Var.a *= d2;
        ej2Var.b *= d2;
        ej2Var.a += d;
        return ej2Var;
    }

    @dza
    public static final ej2 plus(double d, @dza ej2 ej2Var) {
        ej2Var.a += d;
        return ej2Var;
    }

    @dza
    public static final ej2 times(double d, @dza ej2 ej2Var) {
        ej2Var.a *= d;
        ej2Var.b *= d;
        return ej2Var;
    }
}
