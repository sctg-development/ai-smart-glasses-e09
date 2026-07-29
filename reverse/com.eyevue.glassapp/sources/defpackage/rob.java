package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class rob implements tob<Double> {
    public final double a;
    public final double b;

    public rob(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    private final boolean lessThanOrEquals(double d, double d2) {
        return d <= d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tob
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).doubleValue());
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof rob) {
            if (!isEmpty() || !((rob) obj).isEmpty()) {
                rob robVar = (rob) obj;
                if (this.a != robVar.a || this.b != robVar.b) {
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

    @Override // defpackage.tob
    public boolean isEmpty() {
        return this.a >= this.b;
    }

    @dza
    public String toString() {
        return this.a + "..<" + this.b;
    }

    public boolean contains(double d) {
        return d >= this.a && d < this.b;
    }

    @Override // defpackage.tob
    @dza
    public Double getEndExclusive() {
        return Double.valueOf(this.b);
    }

    @Override // defpackage.tob
    @dza
    public Double getStart() {
        return Double.valueOf(this.a);
    }
}
