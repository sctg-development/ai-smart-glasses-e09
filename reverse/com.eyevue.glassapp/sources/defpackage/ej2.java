package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComplexDouble.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDouble\n*L\n1#1,113:1\n35#1,2:114\n66#1,3:116\n40#1,3:119\n*S KotlinDebug\n*F\n+ 1 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDouble\n*L\n46#1:114,2\n50#1:116,3\n50#1:119,3\n*E\n"})
public final class ej2 {
    public static final int c = 8;
    public double a;
    public double b;

    public ej2(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    private final double component1() {
        return this.a;
    }

    private final double component2() {
        return this.b;
    }

    public static /* synthetic */ ej2 copy$default(ej2 ej2Var, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = ej2Var.a;
        }
        if ((i & 2) != 0) {
            d2 = ej2Var.b;
        }
        return ej2Var.copy(d, d2);
    }

    @dza
    public final ej2 copy(double d, double d2) {
        return new ej2(d, d2);
    }

    @dza
    public final ej2 div(double d) {
        this.a /= d;
        this.b /= d;
        return this;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej2)) {
            return false;
        }
        ej2 ej2Var = (ej2) obj;
        return Double.compare(this.a, ej2Var.a) == 0 && Double.compare(this.b, ej2Var.b) == 0;
    }

    public final double getImaginary() {
        return this.b;
    }

    public final double getReal() {
        return this.a;
    }

    public int hashCode() {
        return (Double.hashCode(this.a) * 31) + Double.hashCode(this.b);
    }

    @dza
    public final ej2 minus(double d) {
        this.a += -d;
        return this;
    }

    @dza
    public final ej2 plus(double d) {
        this.a += d;
        return this;
    }

    @dza
    public final ej2 times(double d) {
        this.a *= d;
        this.b *= d;
        return this;
    }

    @dza
    public String toString() {
        return "ComplexDouble(_real=" + this.a + ", _imaginary=" + this.b + ')';
    }

    @dza
    public final ej2 unaryMinus() {
        double d = -1;
        this.a *= d;
        this.b *= d;
        return this;
    }

    @dza
    public final ej2 minus(@dza ej2 ej2Var) {
        double d = -1;
        ej2Var.a *= d;
        ej2Var.b *= d;
        this.a += ej2Var.getReal();
        this.b += ej2Var.getImaginary();
        return this;
    }

    @dza
    public final ej2 plus(@dza ej2 ej2Var) {
        this.a += ej2Var.getReal();
        this.b += ej2Var.getImaginary();
        return this;
    }

    @dza
    public final ej2 times(@dza ej2 ej2Var) {
        this.a = (getReal() * ej2Var.getReal()) - (getImaginary() * ej2Var.getImaginary());
        this.b = (getReal() * ej2Var.getImaginary()) + (ej2Var.getReal() * getImaginary());
        return this;
    }
}
