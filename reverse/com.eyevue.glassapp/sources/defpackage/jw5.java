package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class jw5 {
    public static final int b = 8;
    public float a;

    public jw5(float f) {
        this.a = f;
    }

    public static /* synthetic */ jw5 copy$default(jw5 jw5Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = jw5Var.a;
        }
        return jw5Var.copy(f);
    }

    public final float component1() {
        return this.a;
    }

    @dza
    public final jw5 copy(float f) {
        return new jw5(f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jw5) && Float.compare(this.a, ((jw5) obj).a) == 0;
    }

    public final float getFillCrossAxisFraction() {
        return this.a;
    }

    public int hashCode() {
        return Float.hashCode(this.a);
    }

    public final void setFillCrossAxisFraction(float f) {
        this.a = f;
    }

    @dza
    public String toString() {
        return "FlowLayoutData(fillCrossAxisFraction=" + this.a + ')';
    }
}
