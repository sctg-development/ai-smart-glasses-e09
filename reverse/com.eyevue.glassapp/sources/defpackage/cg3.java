package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cg3 {
    public static final int c = 8;
    public long a;
    public float b;

    public cg3(long j, float f) {
        this.a = j;
        this.b = f;
    }

    public static /* synthetic */ cg3 copy$default(cg3 cg3Var, long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = cg3Var.a;
        }
        if ((i & 2) != 0) {
            f = cg3Var.b;
        }
        return cg3Var.copy(j, f);
    }

    public final long component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    @dza
    public final cg3 copy(long j, float f) {
        return new cg3(j, f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg3)) {
            return false;
        }
        cg3 cg3Var = (cg3) obj;
        return this.a == cg3Var.a && Float.compare(this.b, cg3Var.b) == 0;
    }

    public final float getDataPoint() {
        return this.b;
    }

    public final long getTime() {
        return this.a;
    }

    public int hashCode() {
        return (Long.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    public final void setDataPoint(float f) {
        this.b = f;
    }

    public final void setTime(long j) {
        this.a = j;
    }

    @dza
    public String toString() {
        return "DataPointAtTime(time=" + this.a + ", dataPoint=" + this.b + ')';
    }
}
