package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class j32 implements l32<Double> {
    public final double a;
    public final double b;

    public j32(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l32, defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).doubleValue());
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof j32) {
            if (!isEmpty() || !((j32) obj).isEmpty()) {
                j32 j32Var = (j32) obj;
                if (this.a != j32Var.a || this.b != j32Var.b) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Double.hashCode(this.a) * 31) + Double.hashCode(this.b);
    }

    @Override // defpackage.l32, defpackage.m32
    public boolean isEmpty() {
        return this.a > this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l32
    public /* bridge */ /* synthetic */ boolean lessThanOrEquals(Comparable comparable, Comparable comparable2) {
        return lessThanOrEquals(((Number) comparable).doubleValue(), ((Number) comparable2).doubleValue());
    }

    @dza
    public String toString() {
        return this.a + ".." + this.b;
    }

    public boolean contains(double d) {
        return d >= this.a && d <= this.b;
    }

    @Override // defpackage.m32
    @dza
    public Double getEndInclusive() {
        return Double.valueOf(this.b);
    }

    @Override // defpackage.m32
    @dza
    public Double getStart() {
        return Double.valueOf(this.a);
    }

    public boolean lessThanOrEquals(double d, double d2) {
        return d <= d2;
    }
}
