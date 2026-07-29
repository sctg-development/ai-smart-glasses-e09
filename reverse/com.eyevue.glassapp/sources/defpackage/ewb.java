package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public final class ewb implements Serializable {
    public static final int d = 88;
    private static final long serialVersionUID = 0;
    public final zgf a;
    public final zgf b;
    public final double c;

    public ewb(zgf xStats, zgf yStats, double sumOfProductsOfDeltas) {
        this.a = xStats;
        this.b = yStats;
        this.c = sumOfProductsOfDeltas;
    }

    private static double ensureInUnitRange(double value) {
        if (value >= 1.0d) {
            return 1.0d;
        }
        if (value <= -1.0d) {
            return -1.0d;
        }
        return value;
    }

    private static double ensurePositive(double value) {
        if (value > 0.0d) {
            return value;
        }
        return Double.MIN_VALUE;
    }

    public static ewb fromByteArray(byte[] byteArray) {
        bqc.checkNotNull(byteArray);
        bqc.checkArgument(byteArray.length == 88, "Expected PairedStats.BYTES = %s, got %s", 88, byteArray.length);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN);
        return new ewb(zgf.a(byteBufferOrder), zgf.a(byteBufferOrder), byteBufferOrder.getDouble());
    }

    public double a() {
        return this.c;
    }

    public long count() {
        return this.a.count();
    }

    public boolean equals(@tv1 Object obj) {
        if (obj == null || ewb.class != obj.getClass()) {
            return false;
        }
        ewb ewbVar = (ewb) obj;
        return this.a.equals(ewbVar.a) && this.b.equals(ewbVar.b) && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(ewbVar.c);
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b, Double.valueOf(this.c));
    }

    public zt8 leastSquaresFit() {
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

    public double pearsonsCorrelationCoefficient() {
        bqc.checkState(count() > 1);
        if (Double.isNaN(this.c)) {
            return Double.NaN;
        }
        double dB = xStats().b();
        double dB2 = yStats().b();
        bqc.checkState(dB > 0.0d);
        bqc.checkState(dB2 > 0.0d);
        return ensureInUnitRange(this.c / Math.sqrt(ensurePositive(dB * dB2)));
    }

    public double populationCovariance() {
        bqc.checkState(count() != 0);
        return this.c / count();
    }

    public double sampleCovariance() {
        bqc.checkState(count() > 1);
        return this.c / (count() - 1);
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.a.c(byteBufferOrder);
        this.b.c(byteBufferOrder);
        byteBufferOrder.putDouble(this.c);
        return byteBufferOrder.array();
    }

    public String toString() {
        return count() > 0 ? tia.toStringHelper(this).add("xStats", this.a).add("yStats", this.b).add("populationCovariance", populationCovariance()).toString() : tia.toStringHelper(this).add("xStats", this.a).add("yStats", this.b).toString();
    }

    public zgf xStats() {
        return this.a;
    }

    public zgf yStats() {
        return this.b;
    }
}
