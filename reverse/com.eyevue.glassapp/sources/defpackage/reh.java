package defpackage;

import android.util.Range;

/* JADX INFO: loaded from: classes3.dex */
public class reh {
    public static final float e = 0.2f;
    public long a;
    public long b;
    public double c;
    public Range<Double> d;

    public reh(@it5(from = 0.0d, fromInclusive = false) float f) {
        r80.checkArgument(f > 0.0f);
        Range<Double> range = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        this.d = range;
        this.c = ((Double) range.getUpper()).doubleValue();
        this.a = ij1.b;
        this.b = ij1.b;
    }

    private double calculateDerivativeFromLastFrame(long j, long j2) {
        long j3 = this.a;
        if (j3 != ij1.b) {
            long j4 = this.b;
            if (j4 != ij1.b && j != j3) {
                return (j2 - j4) / (j - j3);
            }
        }
        return ((Double) this.d.getUpper()).doubleValue();
    }

    private void updateDerivativeWithExponentialMovingAverage(double d) {
        this.c = (this.c * 0.800000011920929d) + (d * 0.20000000298023224d);
    }

    public void onVideoFrameProcessed(long j, long j2) {
        r80.checkArgument(j != ij1.b);
        r80.checkArgument(j2 != ij1.b);
        updateDerivativeWithExponentialMovingAverage(((Double) this.d.clamp(Double.valueOf(calculateDerivativeFromLastFrame(j, j2)))).doubleValue());
        this.a = j;
        this.b = j2;
    }

    public long predictEarlyUs(long j) {
        long j2 = this.a;
        return j2 == ij1.b ? ij1.b : (long) (this.b + ((j - j2) * this.c));
    }

    public void reset() {
        this.c = ((Double) this.d.getUpper()).doubleValue();
        this.a = ij1.b;
        this.b = ij1.b;
    }

    public void setPlaybackSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
        r80.checkArgument(f > 0.0f);
        this.d = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        reset();
    }
}
