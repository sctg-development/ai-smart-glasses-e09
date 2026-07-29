package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public final class zgf implements Serializable {
    public static final int f = 40;
    private static final long serialVersionUID = 0;
    public final long a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public zgf(long count, double mean, double sumOfSquaresOfDeltas, double min, double max) {
        this.a = count;
        this.b = mean;
        this.c = sumOfSquaresOfDeltas;
        this.d = min;
        this.e = max;
    }

    public static zgf a(ByteBuffer buffer) {
        bqc.checkNotNull(buffer);
        bqc.checkArgument(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        return new zgf(buffer.getLong(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble());
    }

    public static zgf fromByteArray(byte[] byteArray) {
        bqc.checkNotNull(byteArray);
        bqc.checkArgument(byteArray.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, byteArray.length);
        return a(ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterable<? extends Number> values) {
        return meanOf(values.iterator());
    }

    public static zgf of(Iterable<? extends Number> values) {
        ahf ahfVar = new ahf();
        ahfVar.addAll(values);
        return ahfVar.snapshot();
    }

    public double b() {
        return this.c;
    }

    public void c(ByteBuffer buffer) {
        bqc.checkNotNull(buffer);
        bqc.checkArgument(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        buffer.putLong(this.a).putDouble(this.b).putDouble(this.c).putDouble(this.d).putDouble(this.e);
    }

    public long count() {
        return this.a;
    }

    public boolean equals(@tv1 Object obj) {
        if (obj == null || zgf.class != obj.getClass()) {
            return false;
        }
        zgf zgfVar = (zgf) obj;
        return this.a == zgfVar.a && Double.doubleToLongBits(this.b) == Double.doubleToLongBits(zgfVar.b) && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(zgfVar.c) && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(zgfVar.d) && Double.doubleToLongBits(this.e) == Double.doubleToLongBits(zgfVar.e);
    }

    public int hashCode() {
        return v3b.hashCode(Long.valueOf(this.a), Double.valueOf(this.b), Double.valueOf(this.c), Double.valueOf(this.d), Double.valueOf(this.e));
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

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        bqc.checkState(this.a > 0);
        if (Double.isNaN(this.c)) {
            return Double.NaN;
        }
        if (this.a == 1) {
            return 0.0d;
        }
        return qd4.b(this.c) / count();
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        bqc.checkState(this.a > 1);
        if (Double.isNaN(this.c)) {
            return Double.NaN;
        }
        return qd4.b(this.c) / (this.a - 1);
    }

    public double sum() {
        return this.b * this.a;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        c(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public String toString() {
        return count() > 0 ? tia.toStringHelper(this).add("count", this.a).add("mean", this.b).add("populationStandardDeviation", populationStandardDeviation()).add("min", this.d).add("max", this.e).toString() : tia.toStringHelper(this).add("count", this.a).toString();
    }

    public static double meanOf(Iterator<? extends Number> values) {
        bqc.checkArgument(values.hasNext());
        double dDoubleValue = values.next().doubleValue();
        long j = 1;
        while (values.hasNext()) {
            double dDoubleValue2 = values.next().doubleValue();
            j++;
            dDoubleValue = (yd4.isFinite(dDoubleValue2) && yd4.isFinite(dDoubleValue)) ? dDoubleValue + ((dDoubleValue2 - dDoubleValue) / j) : ahf.a(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public static zgf of(Iterator<? extends Number> values) {
        ahf ahfVar = new ahf();
        ahfVar.addAll(values);
        return ahfVar.snapshot();
    }

    public static zgf of(double... values) {
        ahf ahfVar = new ahf();
        ahfVar.addAll(values);
        return ahfVar.snapshot();
    }

    public static double meanOf(double... values) {
        bqc.checkArgument(values.length > 0);
        double dA = values[0];
        for (int i = 1; i < values.length; i++) {
            double d = values[i];
            dA = (yd4.isFinite(d) && yd4.isFinite(dA)) ? dA + ((d - dA) / ((double) (i + 1))) : ahf.a(dA, d);
        }
        return dA;
    }

    public static zgf of(int... values) {
        ahf ahfVar = new ahf();
        ahfVar.addAll(values);
        return ahfVar.snapshot();
    }

    public static zgf of(long... values) {
        ahf ahfVar = new ahf();
        ahfVar.addAll(values);
        return ahfVar.snapshot();
    }

    public static double meanOf(int... values) {
        bqc.checkArgument(values.length > 0);
        double dA = values[0];
        for (int i = 1; i < values.length; i++) {
            double d = values[i];
            dA = (yd4.isFinite(d) && yd4.isFinite(dA)) ? dA + ((d - dA) / ((double) (i + 1))) : ahf.a(dA, d);
        }
        return dA;
    }

    public static double meanOf(long... values) {
        bqc.checkArgument(values.length > 0);
        double dA = values[0];
        for (int i = 1; i < values.length; i++) {
            double d = values[i];
            dA = (yd4.isFinite(d) && yd4.isFinite(dA)) ? dA + ((d - dA) / ((double) (i + 1))) : ahf.a(dA, d);
        }
        return dA;
    }
}
