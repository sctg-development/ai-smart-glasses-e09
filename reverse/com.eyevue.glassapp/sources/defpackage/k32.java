package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class k32 implements l32<Float> {
    public final float a;
    public final float b;

    public k32(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l32, defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).floatValue());
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof k32) {
            if (!isEmpty() || !((k32) obj).isEmpty()) {
                k32 k32Var = (k32) obj;
                if (this.a != k32Var.a || this.b != k32Var.b) {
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
        return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    @Override // defpackage.l32, defpackage.m32
    public boolean isEmpty() {
        return this.a > this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l32
    public /* bridge */ /* synthetic */ boolean lessThanOrEquals(Comparable comparable, Comparable comparable2) {
        return lessThanOrEquals(((Number) comparable).floatValue(), ((Number) comparable2).floatValue());
    }

    @dza
    public String toString() {
        return this.a + ".." + this.b;
    }

    public boolean contains(float f) {
        return f >= this.a && f <= this.b;
    }

    @Override // defpackage.m32
    @dza
    public Float getEndInclusive() {
        return Float.valueOf(this.b);
    }

    @Override // defpackage.m32
    @dza
    public Float getStart() {
        return Float.valueOf(this.a);
    }

    public boolean lessThanOrEquals(float f, float f2) {
        return f <= f2;
    }
}
