package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class a5f implements yn0 {
    public static final int f = 10;
    public final ArrayDeque<a> a;
    public final b b;
    public final v22 c;
    public double d;
    public double e;

    public static class a {
        public final long a;
        public final double b;
        public final long c;

        public a(long j, double d, long j2) {
            this.a = j;
            this.b = d;
            this.c = j2;
        }
    }

    public interface b {
        boolean shouldEvictSample(Deque<a> deque);
    }

    public a5f() {
        this(getMaxCountEvictionFunction(10L));
    }

    @mkh
    public static b c(final long j, final v22 v22Var) {
        return new b() { // from class: y4f
            @Override // a5f.b
            public final boolean shouldEvictSample(Deque deque) {
                return a5f.lambda$getAgeBasedEvictionFunction$1(j, v22Var, deque);
            }
        };
    }

    public static b getAgeBasedEvictionFunction(long j) {
        return c(j, v22.a);
    }

    public static b getMaxCountEvictionFunction(final long j) {
        return new b() { // from class: z4f
            @Override // a5f.b
            public final boolean shouldEvictSample(Deque deque) {
                return a5f.lambda$getMaxCountEvictionFunction$0(j, deque);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAgeBasedEvictionFunction$1(long j, v22 v22Var, Deque deque) {
        return !deque.isEmpty() && ((a) x8h.castNonNull((a) deque.peek())).c + j < v22Var.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getMaxCountEvictionFunction$0(long j, Deque deque) {
        return ((long) deque.size()) >= j;
    }

    @Override // defpackage.yn0
    public void addSample(long j, long j2) {
        while (this.b.shouldEvictSample(this.a)) {
            a aVarRemove = this.a.remove();
            double d = this.d;
            double d2 = aVarRemove.a;
            double d3 = aVarRemove.b;
            this.d = d - (d2 * d3);
            this.e -= d3;
        }
        a aVar = new a((j * 8000000) / j2, Math.sqrt(j), this.c.elapsedRealtime());
        this.a.add(aVar);
        double d4 = this.d;
        double d5 = aVar.a;
        double d6 = aVar.b;
        this.d = d4 + (d5 * d6);
        this.e += d6;
    }

    @Override // defpackage.yn0
    public long getBandwidthEstimate() {
        if (this.a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        return (long) (this.d / this.e);
    }

    @Override // defpackage.yn0
    public void reset() {
        this.a.clear();
        this.d = 0.0d;
        this.e = 0.0d;
    }

    public a5f(b bVar) {
        this(bVar, v22.a);
    }

    @mkh
    public a5f(b bVar, v22 v22Var) {
        this.a = new ArrayDeque<>();
        this.b = bVar;
        this.c = v22Var;
    }
}
