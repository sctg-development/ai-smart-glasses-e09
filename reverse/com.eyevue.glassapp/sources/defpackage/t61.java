package defpackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@rp4
public final class t61<T> implements rqc<T>, Serializable {
    private static final long serialVersionUID = 912559;
    public final y61.c a;
    public final int b;
    public final jo6<? super T> c;
    public final c d;

    public static class b<T> implements Serializable {
        private static final long serialVersionUID = 1;
        public final long[] a;
        public final int b;
        public final jo6<? super T> c;
        public final c d;

        public b(t61<T> bf) {
            this.a = y61.c.toPlainArray(bf.a.a);
            this.b = bf.b;
            this.c = bf.c;
            this.d = bf.d;
        }

        public Object readResolve() {
            return new t61(new y61.c(this.a), this.b, this.c, this.d);
        }
    }

    public interface c extends Serializable {
        <T> boolean mightContain(@ozb T object, jo6<? super T> funnel, int numHashFunctions, y61.c bits);

        int ordinal();

        <T> boolean put(@ozb T object, jo6<? super T> funnel, int numHashFunctions, y61.c bits);
    }

    public static <T> t61<T> create(jo6<? super T> funnel, int expectedInsertions, double fpp) {
        return create(funnel, expectedInsertions, fpp);
    }

    @nkh
    public static <T> t61<T> f(jo6<? super T> funnel, long expectedInsertions, double fpp, c strategy) {
        bqc.checkNotNull(funnel);
        bqc.checkArgument(expectedInsertions >= 0, "Expected insertions (%s) must be >= 0", expectedInsertions);
        bqc.checkArgument(fpp > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(fpp));
        bqc.checkArgument(fpp < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(fpp));
        bqc.checkNotNull(strategy);
        if (expectedInsertions == 0) {
            expectedInsertions = 1;
        }
        long jG = g(expectedInsertions, fpp);
        try {
            return new t61<>(new y61.c(jG), h(expectedInsertions, jG), funnel, strategy);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Could not create BloomFilter of " + jG + " bits", e);
        }
    }

    @nkh
    public static long g(long n, double p) {
        if (p == 0.0d) {
            p = Double.MIN_VALUE;
        }
        return (long) (((-n) * Math.log(p)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    @nkh
    public static int h(long n, long m) {
        return Math.max(1, (int) Math.round((m / n) * Math.log(2.0d)));
    }

    public static <T> t61<T> readFrom(InputStream in, jo6<? super T> funnel) throws IOException {
        int i;
        int i2;
        bqc.checkNotNull(in, "InputStream");
        bqc.checkNotNull(funnel, "Funnel");
        int i3 = -1;
        try {
            try {
                DataInputStream dataInputStream = new DataInputStream(in);
                byte b2 = dataInputStream.readByte();
                try {
                    i2 = y3h.toInt(dataInputStream.readByte());
                    try {
                        i3 = dataInputStream.readInt();
                        y61 y61Var = y61.values()[b2];
                        y61.c cVar = new y61.c(e89.checkedMultiply(i3, 64L));
                        for (int i4 = 0; i4 < i3; i4++) {
                            cVar.g(i4, dataInputStream.readLong());
                        }
                        return new t61<>(cVar, i2, funnel, y61Var);
                    } catch (Exception e) {
                        e = e;
                        int i5 = i3;
                        i3 = b2;
                        i = i5;
                        throw new IOException("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: " + i3 + " numHashFunctions: " + i2 + " dataLength: " + i, e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i2 = -1;
                    i3 = b2;
                    i = -1;
                }
            } catch (IOException e3) {
                throw e3;
            }
        } catch (Exception e4) {
            e = e4;
            i = -1;
            i2 = -1;
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new b(this);
    }

    @Override // defpackage.rqc
    @Deprecated
    public boolean apply(@ozb T input) {
        return mightContain(input);
    }

    public long approximateElementCount() {
        double dB = this.a.b();
        return ld4.roundToLong(((-Math.log1p(-(this.a.a() / dB))) * dB) / ((double) this.b), RoundingMode.HALF_UP);
    }

    public t61<T> copy() {
        return new t61<>(this.a.c(), this.b, this.c, this.d);
    }

    @nkh
    public long e() {
        return this.a.b();
    }

    @Override // defpackage.rqc
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof t61)) {
            return false;
        }
        t61 t61Var = (t61) object;
        return this.b == t61Var.b && this.c.equals(t61Var.c) && this.a.equals(t61Var.a) && this.d.equals(t61Var.d);
    }

    public double expectedFpp() {
        return Math.pow(this.a.a() / e(), this.b);
    }

    public int hashCode() {
        return v3b.hashCode(Integer.valueOf(this.b), this.c, this.d, this.a);
    }

    public boolean isCompatible(t61<T> that) {
        bqc.checkNotNull(that);
        return this != that && this.b == that.b && e() == that.e() && this.d.equals(that.d) && this.c.equals(that.c);
    }

    public boolean mightContain(@ozb T object) {
        return this.d.mightContain(object, this.c, this.b, this.a);
    }

    @vn1
    public boolean put(@ozb T object) {
        return this.d.put(object, this.c, this.b, this.a);
    }

    public void putAll(t61<T> that) {
        bqc.checkNotNull(that);
        bqc.checkArgument(this != that, "Cannot combine a BloomFilter with itself.");
        int i = this.b;
        int i2 = that.b;
        bqc.checkArgument(i == i2, "BloomFilters must have the same number of hash functions (%s != %s)", i, i2);
        bqc.checkArgument(e() == that.e(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", e(), that.e());
        bqc.checkArgument(this.d.equals(that.d), "BloomFilters must have equal strategies (%s != %s)", this.d, that.d);
        bqc.checkArgument(this.c.equals(that.c), "BloomFilters must have equal funnels (%s != %s)", this.c, that.c);
        this.a.f(that.a);
    }

    public void writeTo(OutputStream out) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(out);
        dataOutputStream.writeByte(jte.checkedCast(this.d.ordinal()));
        dataOutputStream.writeByte(y3h.checkedCast(this.b));
        dataOutputStream.writeInt(this.a.a.length());
        for (int i = 0; i < this.a.a.length(); i++) {
            dataOutputStream.writeLong(this.a.a.get(i));
        }
    }

    private t61(y61.c bits, int numHashFunctions, jo6<? super T> funnel, c strategy) {
        bqc.checkArgument(numHashFunctions > 0, "numHashFunctions (%s) must be > 0", numHashFunctions);
        bqc.checkArgument(numHashFunctions <= 255, "numHashFunctions (%s) must be <= 255", numHashFunctions);
        this.a = (y61.c) bqc.checkNotNull(bits);
        this.b = numHashFunctions;
        this.c = (jo6) bqc.checkNotNull(funnel);
        this.d = (c) bqc.checkNotNull(strategy);
    }

    public static <T> t61<T> create(jo6<? super T> funnel, long expectedInsertions, double fpp) {
        return f(funnel, expectedInsertions, fpp, y61.b);
    }

    public static <T> t61<T> create(jo6<? super T> funnel, int expectedInsertions) {
        return create(funnel, expectedInsertions);
    }

    public static <T> t61<T> create(jo6<? super T> funnel, long expectedInsertions) {
        return create(funnel, expectedInsertions, 0.03d);
    }
}
