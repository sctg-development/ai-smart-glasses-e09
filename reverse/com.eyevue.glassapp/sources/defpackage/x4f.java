package defpackage;

import java.util.ArrayDeque;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class x4f implements yn0 {
    public static final int g = 10;
    public static final double h = 0.5d;
    public final int a;
    public final double b;
    public final ArrayDeque<a> c;
    public final TreeSet<a> d;
    public double e;
    public long f;

    public static class a implements Comparable<a> {
        public final long a;
        public final double b;

        public a(long j, double d) {
            this.a = j;
            this.b = d;
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return Long.compare(this.a, aVar.a);
        }
    }

    public x4f() {
        this(10, 0.5d);
    }

    private long calculateBitrateEstimate() {
        if (this.c.isEmpty()) {
            return Long.MIN_VALUE;
        }
        double d = this.e * this.b;
        double d2 = 0.0d;
        long j = 0;
        double d3 = 0.0d;
        for (a aVar : this.d) {
            double d4 = d2 + (aVar.b / 2.0d);
            if (d4 >= d) {
                return j == 0 ? aVar.a : j + ((long) (((aVar.a - j) * (d - d3)) / (d4 - d3)));
            }
            j = aVar.a;
            d2 = (aVar.b / 2.0d) + d4;
            d3 = d4;
        }
        return j;
    }

    @Override // defpackage.yn0
    public void addSample(long j, long j2) {
        while (this.c.size() >= this.a) {
            a aVarRemove = this.c.remove();
            this.d.remove(aVarRemove);
            this.e -= aVarRemove.b;
        }
        double dSqrt = Math.sqrt(j);
        a aVar = new a((j * 8000000) / j2, dSqrt);
        this.c.add(aVar);
        this.d.add(aVar);
        this.e += dSqrt;
        this.f = calculateBitrateEstimate();
    }

    @Override // defpackage.yn0
    public long getBandwidthEstimate() {
        return this.f;
    }

    @Override // defpackage.yn0
    public void reset() {
        this.c.clear();
        this.d.clear();
        this.e = 0.0d;
        this.f = Long.MIN_VALUE;
    }

    public x4f(int i, double d) {
        r80.checkArgument(d >= 0.0d && d <= 1.0d);
        this.a = i;
        this.b = d;
        this.c = new ArrayDeque<>();
        this.d = new TreeSet<>();
        this.f = Long.MIN_VALUE;
    }
}
