package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class d75 implements yn0 {
    public static final double c = 0.9999d;
    public final double a;
    public long b;

    public d75() {
        this(0.9999d);
    }

    @Override // defpackage.yn0
    public void addSample(long j, long j2) {
        long j3 = (8000000 * j) / j2;
        if (this.b == Long.MIN_VALUE) {
            this.b = j3;
        } else {
            double dPow = Math.pow(this.a, Math.sqrt(j));
            this.b = (long) ((this.b * dPow) + ((1.0d - dPow) * j3));
        }
    }

    @Override // defpackage.yn0
    public long getBandwidthEstimate() {
        return this.b;
    }

    @Override // defpackage.yn0
    public void reset() {
        this.b = Long.MIN_VALUE;
    }

    public d75(double d) {
        this.a = d;
        this.b = Long.MIN_VALUE;
    }
}
