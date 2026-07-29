package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@ip4
public final class z3h extends Number implements Comparable<z3h> {
    public static final z3h b = fromIntBits(0);
    public static final z3h c = fromIntBits(1);
    public static final z3h d = fromIntBits(-1);
    public final int a;

    private z3h(int value) {
        this.a = value;
    }

    public static z3h fromIntBits(int bits) {
        return new z3h(bits);
    }

    public static z3h valueOf(long value) {
        bqc.checkArgument((4294967295L & value) == value, "value (%s) is outside the range for an unsigned integer value", value);
        return fromIntBits((int) value);
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(longValue());
    }

    public z3h dividedBy(z3h val) {
        return fromIntBits(a4h.divide(this.a, ((z3h) bqc.checkNotNull(val)).a));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(@tv1 Object obj) {
        return (obj instanceof z3h) && this.a == ((z3h) obj).a;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.a;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return a4h.toLong(this.a);
    }

    public z3h minus(z3h val) {
        return fromIntBits(this.a - ((z3h) bqc.checkNotNull(val)).a);
    }

    public z3h mod(z3h val) {
        return fromIntBits(a4h.remainder(this.a, ((z3h) bqc.checkNotNull(val)).a));
    }

    public z3h plus(z3h val) {
        return fromIntBits(this.a + ((z3h) bqc.checkNotNull(val)).a);
    }

    @g17
    @i48
    public z3h times(z3h val) {
        return fromIntBits(this.a * ((z3h) bqc.checkNotNull(val)).a);
    }

    public String toString() {
        return toString(10);
    }

    @Override // java.lang.Comparable
    public int compareTo(z3h other) {
        bqc.checkNotNull(other);
        return a4h.compare(this.a, other.a);
    }

    public String toString(int radix) {
        return a4h.toString(this.a, radix);
    }

    public static z3h valueOf(BigInteger value) {
        bqc.checkNotNull(value);
        bqc.checkArgument(value.signum() >= 0 && value.bitLength() <= 32, "value (%s) is outside the range for an unsigned integer value", value);
        return fromIntBits(value.intValue());
    }

    public static z3h valueOf(String string) {
        return valueOf(string, 10);
    }

    public static z3h valueOf(String string, int radix) {
        return fromIntBits(a4h.parseUnsignedInt(string, radix));
    }
}
