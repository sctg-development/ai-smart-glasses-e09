package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public final class fwb {
    public final ahf a = new ahf();
    public final ahf b = new ahf();
    public double c = 0.0d;

    private static double ensureInUnitRange(double value) {
        return yd4.constrainToRange(value, -1.0d, 1.0d);
    }

    private double ensurePositive(double value) {
        if (value > 0.0d) {
            return value;
        }
        return Double.MIN_VALUE;
    }

    public void add(double x, double y) {
        this.a.add(x);
        if (!yd4.isFinite(x) || !yd4.isFinite(y)) {
            this.c = Double.NaN;
        } else if (this.a.count() > 1) {
            this.c += (x - this.a.mean()) * (y - this.b.mean());
        }
        this.b.add(y);
    }

    public void addAll(ewb values) {
        if (values.count() == 0) {
            return;
        }
        this.a.addAll(values.xStats());
        if (this.b.count() == 0) {
            this.c = values.a();
        } else {
            this.c += values.a() + ((values.xStats().mean() - this.a.mean()) * (values.yStats().mean() - this.b.mean()) * values.count());
        }
        this.b.addAll(values.yStats());
    }

    public long count() {
        return this.a.count();
    }

    public final zt8 leastSquaresFit() {
        bqc.checkState(count() > 1);
        if (Double.isNaN(this.c)) {
            return zt8.forNaN();
        }
        double dB = this.a.b();
        if (dB > 0.0d) {
            return this.b.b() > 0.0d ? zt8.mapping(this.a.mean(), this.b.mean()).withSlope(this.c / dB) : zt8.horizontal(this.b.mean());
        }
        bqc.checkState(this.b.b() > 0.0d);
        return zt8.vertical(this.a.mean());
    }

    public final double pearsonsCorrelationCoefficient() {
        bqc.checkState(count() > 1);
        if (Double.isNaN(this.c)) {
            return Double.NaN;
        }
        double dB = this.a.b();
        double dB2 = this.b.b();
        bqc.checkState(dB > 0.0d);
        bqc.checkState(dB2 > 0.0d);
        return ensureInUnitRange(this.c / Math.sqrt(ensurePositive(dB * dB2)));
    }

    public double populationCovariance() {
        bqc.checkState(count() != 0);
        return this.c / count();
    }

    public final double sampleCovariance() {
        bqc.checkState(count() > 1);
        return this.c / (count() - 1);
    }

    public ewb snapshot() {
        return new ewb(this.a.snapshot(), this.b.snapshot(), this.c);
    }

    public zgf xStats() {
        return this.a.snapshot();
    }

    public zgf yStats() {
        return this.b.snapshot();
    }
}
