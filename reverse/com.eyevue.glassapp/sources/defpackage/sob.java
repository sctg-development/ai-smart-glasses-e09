package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class sob implements tob<Float> {
    public final float a;
    public final float b;

    public sob(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    private final boolean lessThanOrEquals(float f, float f2) {
        return f <= f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tob
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).floatValue());
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof sob) {
            if (!isEmpty() || !((sob) obj).isEmpty()) {
                sob sobVar = (sob) obj;
                if (this.a != sobVar.a || this.b != sobVar.b) {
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

    @Override // defpackage.tob
    public boolean isEmpty() {
        return this.a >= this.b;
    }

    @dza
    public String toString() {
        return this.a + "..<" + this.b;
    }

    public boolean contains(float f) {
        return f >= this.a && f < this.b;
    }

    @Override // defpackage.tob
    @dza
    public Float getEndExclusive() {
        return Float.valueOf(this.b);
    }

    @Override // defpackage.tob
    @dza
    public Float getStart() {
        return Float.valueOf(this.a);
    }
}
