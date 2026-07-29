package defpackage;

import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class n74<C extends Comparable> {
    public final boolean a;

    public static final class b extends n74<BigInteger> implements Serializable {
        public static final b b = new b();
        public static final BigInteger c = BigInteger.valueOf(Long.MIN_VALUE);
        public static final BigInteger d = BigInteger.valueOf(Long.MAX_VALUE);
        private static final long serialVersionUID = 0;

        public b() {
            super(true);
        }

        private Object readResolve() {
            return b;
        }

        @Override // defpackage.n74
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BigInteger a(BigInteger origin, long distance) {
            a82.c(distance, "distance");
            return origin.add(BigInteger.valueOf(distance));
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }

        @Override // defpackage.n74
        public long distance(BigInteger start, BigInteger end) {
            return end.subtract(start).max(c).min(d).longValue();
        }

        @Override // defpackage.n74
        public BigInteger next(BigInteger value) {
            return value.add(BigInteger.ONE);
        }

        @Override // defpackage.n74
        public BigInteger previous(BigInteger value) {
            return value.subtract(BigInteger.ONE);
        }
    }

    public static final class c extends n74<Integer> implements Serializable {
        public static final c b = new c();
        private static final long serialVersionUID = 0;

        public c() {
            super(true);
        }

        private Object readResolve() {
            return b;
        }

        @Override // defpackage.n74
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer a(Integer origin, long distance) {
            a82.c(distance, "distance");
            return Integer.valueOf(y08.checkedCast(origin.longValue() + distance));
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }

        @Override // defpackage.n74
        public long distance(Integer start, Integer end) {
            return ((long) end.intValue()) - ((long) start.intValue());
        }

        @Override // defpackage.n74
        public Integer maxValue() {
            return Integer.MAX_VALUE;
        }

        @Override // defpackage.n74
        public Integer minValue() {
            return Integer.MIN_VALUE;
        }

        @Override // defpackage.n74
        @tv1
        public Integer next(Integer value) {
            int iIntValue = value.intValue();
            if (iIntValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue + 1);
        }

        @Override // defpackage.n74
        @tv1
        public Integer previous(Integer value) {
            int iIntValue = value.intValue();
            if (iIntValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue - 1);
        }
    }

    public static final class d extends n74<Long> implements Serializable {
        public static final d b = new d();
        private static final long serialVersionUID = 0;

        public d() {
            super(true);
        }

        private Object readResolve() {
            return b;
        }

        @Override // defpackage.n74
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long a(Long origin, long distance) {
            a82.c(distance, "distance");
            long jLongValue = origin.longValue() + distance;
            if (jLongValue < 0) {
                bqc.checkArgument(origin.longValue() < 0, "overflow");
            }
            return Long.valueOf(jLongValue);
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }

        @Override // defpackage.n74
        public long distance(Long start, Long end) {
            long jLongValue = end.longValue() - start.longValue();
            if (end.longValue() > start.longValue() && jLongValue < 0) {
                return Long.MAX_VALUE;
            }
            if (end.longValue() >= start.longValue() || jLongValue <= 0) {
                return jLongValue;
            }
            return Long.MIN_VALUE;
        }

        @Override // defpackage.n74
        public Long maxValue() {
            return Long.MAX_VALUE;
        }

        @Override // defpackage.n74
        public Long minValue() {
            return Long.MIN_VALUE;
        }

        @Override // defpackage.n74
        @tv1
        public Long next(Long value) {
            long jLongValue = value.longValue();
            if (jLongValue == Long.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue + 1);
        }

        @Override // defpackage.n74
        @tv1
        public Long previous(Long value) {
            long jLongValue = value.longValue();
            if (jLongValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue - 1);
        }
    }

    public static n74<BigInteger> bigIntegers() {
        return b.b;
    }

    public static n74<Integer> integers() {
        return c.b;
    }

    public static n74<Long> longs() {
        return d.b;
    }

    public C a(C c2, long j) {
        a82.c(j, "distance");
        C c3 = c2;
        for (long j2 = 0; j2 < j; j2++) {
            c3 = (C) next(c3);
            if (c3 == null) {
                throw new IllegalArgumentException("overflowed computing offset(" + c2 + ", " + j + wja.d);
            }
        }
        return c3;
    }

    public abstract long distance(C start, C end);

    @vn1
    public C maxValue() {
        throw new NoSuchElementException();
    }

    @vn1
    public C minValue() {
        throw new NoSuchElementException();
    }

    @tv1
    public abstract C next(C value);

    @tv1
    public abstract C previous(C value);

    public n74() {
        this(false);
    }

    private n74(boolean supportsFastOffset) {
        this.a = supportsFastOffset;
    }
}
