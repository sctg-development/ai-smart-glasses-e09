package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public final class ahf {
    public long a = 0;
    public double b = 0.0d;
    public double c = 0.0d;
    public double d = Double.NaN;
    public double e = Double.NaN;

    public static double a(double previousMean, double value) {
        if (yd4.isFinite(previousMean)) {
            return value;
        }
        if (yd4.isFinite(value) || previousMean == value) {
            return previousMean;
        }
        return Double.NaN;
    }

    private void merge(long otherCount, double otherMean, double otherSumOfSquaresOfDeltas, double otherMin, double otherMax) {
        long j = this.a;
        if (j == 0) {
            this.a = otherCount;
            this.b = otherMean;
            this.c = otherSumOfSquaresOfDeltas;
            this.d = otherMin;
            this.e = otherMax;
            return;
        }
        this.a = j + otherCount;
        if (yd4.isFinite(this.b) && yd4.isFinite(otherMean)) {
            double d = this.b;
            double d2 = otherMean - d;
            double d3 = otherCount;
            double d4 = d + ((d2 * d3) / this.a);
            this.b = d4;
            this.c += otherSumOfSquaresOfDeltas + (d2 * (otherMean - d4) * d3);
        } else {
            this.b = a(this.b, otherMean);
            this.c = Double.NaN;
        }
        this.d = Math.min(this.d, otherMin);
        this.e = Math.max(this.e, otherMax);
    }

    public void add(double value) {
        long j = this.a;
        if (j == 0) {
            this.a = 1L;
            this.b = value;
            this.d = value;
            this.e = value;
            if (yd4.isFinite(value)) {
                return;
            }
            this.c = Double.NaN;
            return;
        }
        this.a = j + 1;
        if (yd4.isFinite(value) && yd4.isFinite(this.b)) {
            double d = this.b;
            double d2 = value - d;
            double d3 = d + (d2 / this.a);
            this.b = d3;
            this.c += d2 * (value - d3);
        } else {
            this.b = a(this.b, value);
            this.c = Double.NaN;
        }
        this.d = Math.min(this.d, value);
        this.e = Math.max(this.e, value);
    }

    public void addAll(Iterable<? extends Number> values) {
        Iterator<? extends Number> it = values.iterator();
        while (it.hasNext()) {
            add(it.next().doubleValue());
        }
    }

    public double b() {
        return this.c;
    }

    public long count() {
        return this.a;
    }

    public double max() {
        bqc.checkState(this.a != 0);
        return this.e;
    }

    public double mean() {
        bqc.checkState(this.a != 0);
        return this.b;
    }

    public double min() {
        bqc.checkState(this.a != 0);
        return this.d;
    }

    public final double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public final double populationVariance() {
        bqc.checkState(this.a != 0);
        if (Double.isNaN(this.c)) {
            return Double.NaN;
        }
        if (this.a == 1) {
            return 0.0d;
        }
        return qd4.b(this.c) / this.a;
    }

    public final double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public final double sampleVariance() {
        bqc.checkState(this.a > 1);
        if (Double.isNaN(this.c)) {
            return Double.NaN;
        }
        return qd4.b(this.c) / (this.a - 1);
    }

    public zgf snapshot() {
        return new zgf(this.a, this.b, this.c, this.d, this.e);
    }

    public final double sum() {
        return this.b * this.a;
    }

    public void addAll(Iterator<? extends Number> values) {
        while (values.hasNext()) {
            add(values.next().doubleValue());
        }
    }

    public void addAll(double... values) {
        for (double d : values) {
            add(d);
        }
    }

    public void addAll(int... values) {
        for (int i : values) {
            add(i);
        }
    }

    public void addAll(long... values) {
        for (long j : values) {
            add(j);
        }
    }

    public void addAll(zgf values) {
        if (values.count() == 0) {
            return;
        }
        merge(values.count(), values.mean(), values.b(), values.min(), values.max());
    }

    public void addAll(ahf values) {
        if (values.count() == 0) {
            return;
        }
        merge(values.count(), values.mean(), values.b(), values.min(), values.max());
    }
}
