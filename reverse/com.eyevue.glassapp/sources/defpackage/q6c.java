package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q6c implements s03, is7 {
    public final float a;

    public q6c(@it5(from = 0.0d, to = za2.b) float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    private final float component1() {
        return this.a;
    }

    public static /* synthetic */ q6c copy$default(q6c q6cVar, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = q6cVar.a;
        }
        return q6cVar.copy(f);
    }

    @dza
    public final q6c copy(@it5(from = 0.0d, to = za2.b) float f) {
        return new q6c(f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q6c) && Float.compare(this.a, ((q6c) obj).a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.a);
    }

    @Override // defpackage.s03
    /* JADX INFO: renamed from: toPx-TmRCtEA, reason: not valid java name */
    public float mo3916toPxTmRCtEA(long j, @dza cz3 cz3Var) {
        return v3f.m4817getMinDimensionimpl(j) * (this.a / 100.0f);
    }

    @dza
    public String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }

    @Override // defpackage.is7
    @dza
    public String getValueOverride() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('%');
        return sb.toString();
    }
}
