package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class cr5 implements rw2 {
    public static final int c = 0;
    public final float b;

    public cr5(float f) {
        this.b = f;
    }

    public static /* synthetic */ cr5 copy$default(cr5 cr5Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = cr5Var.b;
        }
        return cr5Var.copy(f);
    }

    public final float component1() {
        return this.b;
    }

    @Override // defpackage.rw2
    /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA, reason: not valid java name */
    public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
        float f = this.b;
        return b4e.ScaleFactor(f, f);
    }

    @dza
    public final cr5 copy(float f) {
        return new cr5(f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cr5) && Float.compare(this.b, ((cr5) obj).b) == 0;
    }

    public final float getValue() {
        return this.b;
    }

    public int hashCode() {
        return Float.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "FixedScale(value=" + this.b + ')';
    }
}
