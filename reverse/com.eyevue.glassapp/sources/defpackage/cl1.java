package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@d17
@mp4
public final class cl1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public cl1(long hitCount, long missCount, long loadSuccessCount, long loadExceptionCount, long totalLoadTime, long evictionCount) {
        bqc.checkArgument(hitCount >= 0);
        bqc.checkArgument(missCount >= 0);
        bqc.checkArgument(loadSuccessCount >= 0);
        bqc.checkArgument(loadExceptionCount >= 0);
        bqc.checkArgument(totalLoadTime >= 0);
        bqc.checkArgument(evictionCount >= 0);
        this.a = hitCount;
        this.b = missCount;
        this.c = loadSuccessCount;
        this.d = loadExceptionCount;
        this.e = totalLoadTime;
        this.f = evictionCount;
    }

    public double averageLoadPenalty() {
        long jSaturatedAdd = e89.saturatedAdd(this.c, this.d);
        if (jSaturatedAdd == 0) {
            return 0.0d;
        }
        return this.e / jSaturatedAdd;
    }

    public boolean equals(@tv1 Object object) {
        if (!(object instanceof cl1)) {
            return false;
        }
        cl1 cl1Var = (cl1) object;
        return this.a == cl1Var.a && this.b == cl1Var.b && this.c == cl1Var.c && this.d == cl1Var.d && this.e == cl1Var.e && this.f == cl1Var.f;
    }

    public long evictionCount() {
        return this.f;
    }

    public int hashCode() {
        return v3b.hashCode(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f));
    }

    public long hitCount() {
        return this.a;
    }

    public double hitRate() {
        long jRequestCount = requestCount();
        if (jRequestCount == 0) {
            return 1.0d;
        }
        return this.a / jRequestCount;
    }

    public long loadCount() {
        return e89.saturatedAdd(this.c, this.d);
    }

    public long loadExceptionCount() {
        return this.d;
    }

    public double loadExceptionRate() {
        long jSaturatedAdd = e89.saturatedAdd(this.c, this.d);
        if (jSaturatedAdd == 0) {
            return 0.0d;
        }
        return this.d / jSaturatedAdd;
    }

    public long loadSuccessCount() {
        return this.c;
    }

    public cl1 minus(cl1 other) {
        return new cl1(Math.max(0L, e89.saturatedSubtract(this.a, other.a)), Math.max(0L, e89.saturatedSubtract(this.b, other.b)), Math.max(0L, e89.saturatedSubtract(this.c, other.c)), Math.max(0L, e89.saturatedSubtract(this.d, other.d)), Math.max(0L, e89.saturatedSubtract(this.e, other.e)), Math.max(0L, e89.saturatedSubtract(this.f, other.f)));
    }

    public long missCount() {
        return this.b;
    }

    public double missRate() {
        long jRequestCount = requestCount();
        if (jRequestCount == 0) {
            return 0.0d;
        }
        return this.b / jRequestCount;
    }

    public cl1 plus(cl1 other) {
        return new cl1(e89.saturatedAdd(this.a, other.a), e89.saturatedAdd(this.b, other.b), e89.saturatedAdd(this.c, other.c), e89.saturatedAdd(this.d, other.d), e89.saturatedAdd(this.e, other.e), e89.saturatedAdd(this.f, other.f));
    }

    public long requestCount() {
        return e89.saturatedAdd(this.a, this.b);
    }

    public String toString() {
        return tia.toStringHelper(this).add("hitCount", this.a).add("missCount", this.b).add("loadSuccessCount", this.c).add("loadExceptionCount", this.d).add("totalLoadTime", this.e).add("evictionCount", this.f).toString();
    }

    public long totalLoadTime() {
        return this.e;
    }
}
