package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w1d implements s03, is7 {
    public final float a;

    public w1d(float f) {
        this.a = f;
    }

    private final float component1() {
        return this.a;
    }

    public static /* synthetic */ w1d copy$default(w1d w1dVar, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = w1dVar.a;
        }
        return w1dVar.copy(f);
    }

    @dza
    public final w1d copy(float f) {
        return new w1d(f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1d) && Float.compare(this.a, ((w1d) obj).a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.a);
    }

    @Override // defpackage.s03
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public float mo3916toPxTmRCtEA(long j, @dza cz3 cz3Var) {
        return this.a;
    }

    @dza
    public String toString() {
        return "CornerSize(size = " + this.a + ".px)";
    }

    @Override // defpackage.is7
    @dza
    public String getValueOverride() {
        return this.a + "px";
    }
}
