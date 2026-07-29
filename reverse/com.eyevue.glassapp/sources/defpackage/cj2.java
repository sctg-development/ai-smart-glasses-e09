package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class cj2 {
    public final double a;
    public final double b;

    public cj2(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public cj2 conjugate() {
        return new cj2(this.a, -this.b);
    }

    public cj2 cos() {
        return new cj2(Math.cos(this.a) * Math.cosh(this.b), (-Math.sin(this.a)) * Math.sinh(this.b));
    }

    public cj2 divides(cj2 cj2Var) {
        return times(cj2Var.reciprocal());
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        cj2 cj2Var = (cj2) obj;
        return this.a == cj2Var.a && this.b == cj2Var.b;
    }

    public cj2 exp() {
        return new cj2(Math.exp(this.a) * Math.cos(this.b), Math.exp(this.a) * Math.sin(this.b));
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.a), Double.valueOf(this.b));
    }

    public double hypot() {
        return Math.hypot(this.a, this.b);
    }

    public double im() {
        return this.b;
    }

    public cj2 minus(cj2 cj2Var) {
        return new cj2(this.a - cj2Var.a, this.b - cj2Var.b);
    }

    public double phase() {
        return Math.atan2(this.b, this.a);
    }

    public cj2 plus(cj2 cj2Var) {
        return new cj2(this.a + cj2Var.a, this.b + cj2Var.b);
    }

    public double re() {
        return this.a;
    }

    public cj2 reciprocal() {
        double d = this.a;
        double d2 = this.b;
        double d3 = (d * d) + (d2 * d2);
        return new cj2(d / d3, (-d2) / d3);
    }

    public cj2 scale(double d) {
        return new cj2(this.a * d, d * this.b);
    }

    public cj2 sin() {
        return new cj2(Math.sin(this.a) * Math.cosh(this.b), Math.cos(this.a) * Math.sinh(this.b));
    }

    public cj2 tan() {
        return sin().divides(cos());
    }

    public cj2 times(cj2 cj2Var) {
        double d = this.a;
        double d2 = cj2Var.a;
        double d3 = this.b;
        double d4 = cj2Var.b;
        return new cj2((d * d2) - (d3 * d4), (d * d4) + (d3 * d2));
    }

    public String toString() {
        return String.format("hypot: %s, complex: %s+%si", Double.valueOf(hypot()), Double.valueOf(this.a), Double.valueOf(this.b));
    }

    public static cj2 plus(cj2 cj2Var, cj2 cj2Var2) {
        return new cj2(cj2Var.a + cj2Var2.a, cj2Var.b + cj2Var2.b);
    }
}
