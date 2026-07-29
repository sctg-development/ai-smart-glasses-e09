package defpackage;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@ip4
public final class c4h extends Number implements Comparable<c4h>, Serializable {
    public static final long b = Long.MAX_VALUE;
    public static final c4h c = new c4h(0);
    public static final c4h d = new c4h(1);
    public static final c4h e = new c4h(-1);
    public final long a;

    private c4h(long value) {
        this.a = value;
    }

    public static c4h fromLongBits(long bits) {
        return new c4h(bits);
    }

    @vn1
    public static c4h valueOf(long value) {
        bqc.checkArgument(value >= 0, "value (%s) is outside the range for an unsigned long value", value);
        return fromLongBits(value);
    }

    public BigInteger bigIntegerValue() {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(this.a & Long.MAX_VALUE);
        return this.a < 0 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public c4h dividedBy(c4h val) {
        return fromLongBits(d4h.divide(this.a, ((c4h) bqc.checkNotNull(val)).a));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long j = this.a;
        if (j >= 0) {
            return j;
        }
        return ((j & 1) | (j >>> 1)) * 2.0d;
    }

    public boolean equals(@tv1 Object obj) {
        return (obj instanceof c4h) && this.a == ((c4h) obj).a;
    }

    @Override // java.lang.Number
    public float floatValue() {
        long j = this.a;
        if (j >= 0) {
            return j;
        }
        return ((j & 1) | (j >>> 1)) * 2.0f;
    }

    public int hashCode() {
        return z89.hashCode(this.a);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.a;
    }

    public c4h minus(c4h val) {
        return fromLongBits(this.a - ((c4h) bqc.checkNotNull(val)).a);
    }

    public c4h mod(c4h val) {
        return fromLongBits(d4h.remainder(this.a, ((c4h) bqc.checkNotNull(val)).a));
    }

    public c4h plus(c4h val) {
        return fromLongBits(this.a + ((c4h) bqc.checkNotNull(val)).a);
    }

    public c4h times(c4h val) {
        return fromLongBits(this.a * ((c4h) bqc.checkNotNull(val)).a);
    }

    public String toString() {
        return d4h.toString(this.a);
    }

    @Override // java.lang.Comparable
    public int compareTo(c4h o) {
        bqc.checkNotNull(o);
        return d4h.compare(this.a, o.a);
    }

    public String toString(int radix) {
        return d4h.toString(this.a, radix);
    }

    @vn1
    public static c4h valueOf(BigInteger value) {
        bqc.checkNotNull(value);
        bqc.checkArgument(value.signum() >= 0 && value.bitLength() <= 64, "value (%s) is outside the range for an unsigned long value", value);
        return fromLongBits(value.longValue());
    }

    @vn1
    public static c4h valueOf(String string) {
        return valueOf(string, 10);
    }

    @vn1
    public static c4h valueOf(String string, int radix) {
        return fromLongBits(d4h.parseUnsignedLong(string, radix));
    }
}
