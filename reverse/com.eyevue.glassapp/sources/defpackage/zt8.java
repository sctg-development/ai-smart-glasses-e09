package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public abstract class zt8 {

    public static final class b {
        public final double a;
        public final double b;

        public zt8 and(double x2, double y2) {
            bqc.checkArgument(qd4.d(x2) && qd4.d(y2));
            double d = this.a;
            if (x2 != d) {
                return withSlope((y2 - this.b) / (x2 - d));
            }
            bqc.checkArgument(y2 != this.b);
            return new e(this.a);
        }

        public zt8 withSlope(double slope) {
            bqc.checkArgument(!Double.isNaN(slope));
            return qd4.d(slope) ? new d(slope, this.b - (this.a * slope)) : new e(this.a);
        }

        private b(double x1, double y1) {
            this.a = x1;
            this.b = y1;
        }
    }

    public static final class c extends zt8 {
        public static final c a = new c();

        private c() {
        }

        @Override // defpackage.zt8
        public zt8 inverse() {
            return this;
        }

        @Override // defpackage.zt8
        public boolean isHorizontal() {
            return false;
        }

        @Override // defpackage.zt8
        public boolean isVertical() {
            return false;
        }

        @Override // defpackage.zt8
        public double slope() {
            return Double.NaN;
        }

        public String toString() {
            return "NaN";
        }

        @Override // defpackage.zt8
        public double transform(double x) {
            return Double.NaN;
        }
    }

    public static zt8 forNaN() {
        return c.a;
    }

    public static zt8 horizontal(double y) {
        bqc.checkArgument(qd4.d(y));
        return new d(0.0d, y);
    }

    public static b mapping(double x1, double y1) {
        bqc.checkArgument(qd4.d(x1) && qd4.d(y1));
        return new b(x1, y1);
    }

    public static zt8 vertical(double x) {
        bqc.checkArgument(qd4.d(x));
        return new e(x);
    }

    public abstract zt8 inverse();

    public abstract boolean isHorizontal();

    public abstract boolean isVertical();

    public abstract double slope();

    public abstract double transform(double x);

    public static final class e extends zt8 {
        public final double a;

        @tv1
        @jm8
        public zt8 b;

        public e(double x) {
            this.a = x;
            this.b = null;
        }

        private zt8 createInverse() {
            return new d(0.0d, this.a, this);
        }

        @Override // defpackage.zt8
        public zt8 inverse() {
            zt8 zt8Var = this.b;
            if (zt8Var != null) {
                return zt8Var;
            }
            zt8 zt8VarCreateInverse = createInverse();
            this.b = zt8VarCreateInverse;
            return zt8VarCreateInverse;
        }

        @Override // defpackage.zt8
        public boolean isHorizontal() {
            return false;
        }

        @Override // defpackage.zt8
        public boolean isVertical() {
            return true;
        }

        @Override // defpackage.zt8
        public double slope() {
            throw new IllegalStateException();
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.a));
        }

        @Override // defpackage.zt8
        public double transform(double x) {
            throw new IllegalStateException();
        }

        public e(double x, zt8 inverse) {
            this.a = x;
            this.b = inverse;
        }
    }

    public static final class d extends zt8 {
        public final double a;
        public final double b;

        @tv1
        @jm8
        public zt8 c;

        public d(double slope, double yIntercept) {
            this.a = slope;
            this.b = yIntercept;
            this.c = null;
        }

        private zt8 createInverse() {
            double d = this.a;
            return d != 0.0d ? new d(1.0d / d, (this.b * (-1.0d)) / d, this) : new e(this.b, this);
        }

        @Override // defpackage.zt8
        public zt8 inverse() {
            zt8 zt8Var = this.c;
            if (zt8Var != null) {
                return zt8Var;
            }
            zt8 zt8VarCreateInverse = createInverse();
            this.c = zt8VarCreateInverse;
            return zt8VarCreateInverse;
        }

        @Override // defpackage.zt8
        public boolean isHorizontal() {
            return this.a == 0.0d;
        }

        @Override // defpackage.zt8
        public boolean isVertical() {
            return false;
        }

        @Override // defpackage.zt8
        public double slope() {
            return this.a;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.a), Double.valueOf(this.b));
        }

        @Override // defpackage.zt8
        public double transform(double x) {
            return (x * this.a) + this.b;
        }

        public d(double slope, double yIntercept, zt8 inverse) {
            this.a = slope;
            this.b = yIntercept;
            this.c = inverse;
        }
    }
}
