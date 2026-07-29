package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/Random\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
@nxe(version = "1.3")
public abstract class j6d {

    @dza
    public static final a a = new a(null);

    @dza
    public static final j6d b = bgc.a.defaultPlatformRandom();

    public static final class a extends j6d implements Serializable {

        /* JADX INFO: renamed from: j6d$a$a, reason: collision with other inner class name */
        public static final class C0437a implements Serializable {

            @dza
            public static final C0437a a = new C0437a();
            private static final long serialVersionUID = 0;

            private C0437a() {
            }

            private final Object readResolve() {
                return j6d.a;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final Object writeReplace() {
            return C0437a.a;
        }

        @Override // defpackage.j6d
        public int nextBits(int i) {
            return j6d.b.nextBits(i);
        }

        @Override // defpackage.j6d
        public boolean nextBoolean() {
            return j6d.b.nextBoolean();
        }

        @Override // defpackage.j6d
        @dza
        public byte[] nextBytes(@dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "array");
            return j6d.b.nextBytes(bArr);
        }

        @Override // defpackage.j6d
        public double nextDouble() {
            return j6d.b.nextDouble();
        }

        @Override // defpackage.j6d
        public float nextFloat() {
            return j6d.b.nextFloat();
        }

        @Override // defpackage.j6d
        public int nextInt() {
            return j6d.b.nextInt();
        }

        @Override // defpackage.j6d
        public long nextLong() {
            return j6d.b.nextLong();
        }

        private a() {
        }

        @Override // defpackage.j6d
        @dza
        public byte[] nextBytes(int i) {
            return j6d.b.nextBytes(i);
        }

        @Override // defpackage.j6d
        public double nextDouble(double d) {
            return j6d.b.nextDouble(d);
        }

        @Override // defpackage.j6d
        public int nextInt(int i) {
            return j6d.b.nextInt(i);
        }

        @Override // defpackage.j6d
        public long nextLong(long j) {
            return j6d.b.nextLong(j);
        }

        @Override // defpackage.j6d
        @dza
        public byte[] nextBytes(@dza byte[] bArr, int i, int i2) {
            t08.checkNotNullParameter(bArr, "array");
            return j6d.b.nextBytes(bArr, i, i2);
        }

        @Override // defpackage.j6d
        public double nextDouble(double d, double d2) {
            return j6d.b.nextDouble(d, d2);
        }

        @Override // defpackage.j6d
        public int nextInt(int i, int i2) {
            return j6d.b.nextInt(i, i2);
        }

        @Override // defpackage.j6d
        public long nextLong(long j, long j2) {
            return j6d.b.nextLong(j, j2);
        }
    }

    public static /* synthetic */ byte[] nextBytes$default(j6d j6dVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return j6dVar.nextBytes(bArr, i, i2);
    }

    public abstract int nextBits(int i);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    @dza
    public byte[] nextBytes(@dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "array");
        if (i < 0 || i > bArr.length || i2 < 0 || i2 > bArr.length) {
            throw new IllegalArgumentException(("fromIndex (" + i + ") or toIndex (" + i2 + ") are out of range: 0.." + bArr.length + jo7.c).toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(("fromIndex (" + i + ") must be not greater than toIndex (" + i2 + ").").toString());
        }
        int i3 = (i2 - i) / 4;
        for (int i4 = 0; i4 < i3; i4++) {
            int iNextInt = nextInt();
            bArr[i] = (byte) iNextInt;
            bArr[i + 1] = (byte) (iNextInt >>> 8);
            bArr[i + 2] = (byte) (iNextInt >>> 16);
            bArr[i + 3] = (byte) (iNextInt >>> 24);
            i += 4;
        }
        int i5 = i2 - i;
        int iNextBits = nextBits(i5 * 8);
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i + i6] = (byte) (iNextBits >>> (i6 * 8));
        }
        return bArr;
    }

    public double nextDouble() {
        return mgc.doubleFromParts(nextBits(26), nextBits(27));
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public int nextInt() {
        return nextBits(32);
    }

    public long nextLong() {
        return (((long) nextInt()) << 32) + ((long) nextInt());
    }

    public double nextDouble(double d) {
        return nextDouble(0.0d, d);
    }

    public int nextInt(int i) {
        return nextInt(0, i);
    }

    public long nextLong(long j) {
        return nextLong(0L, j);
    }

    public double nextDouble(double d, double d2) {
        double dNextDouble;
        l6d.checkRangeBounds(d, d2);
        double d3 = d2 - d;
        if (Double.isInfinite(d3) && !Double.isInfinite(d) && !Double.isNaN(d) && !Double.isInfinite(d2) && !Double.isNaN(d2)) {
            double d4 = 2;
            double dNextDouble2 = nextDouble() * ((d2 / d4) - (d / d4));
            dNextDouble = d + dNextDouble2 + dNextDouble2;
        } else {
            dNextDouble = d + (nextDouble() * d3);
        }
        return dNextDouble >= d2 ? Math.nextAfter(d2, Double.NEGATIVE_INFINITY) : dNextDouble;
    }

    public int nextInt(int i, int i2) {
        int iNextInt;
        int i3;
        int iNextBits;
        l6d.checkRangeBounds(i, i2);
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iNextBits = nextBits(l6d.fastLog2(i4));
            } else {
                do {
                    iNextInt = nextInt() >>> 1;
                    i3 = iNextInt % i4;
                } while ((iNextInt - i3) + (i4 - 1) < 0);
                iNextBits = i3;
            }
            return i + iNextBits;
        }
        while (true) {
            int iNextInt2 = nextInt();
            if (i <= iNextInt2 && iNextInt2 < i2) {
                return iNextInt2;
            }
        }
    }

    public long nextLong(long j, long j2) {
        long jNextLong;
        long j3;
        long jNextBits;
        int iNextInt;
        l6d.checkRangeBounds(j, j2);
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iNextInt = nextBits(l6d.fastLog2(i));
                } else if (i2 == 1) {
                    iNextInt = nextInt();
                } else {
                    jNextBits = (((long) nextBits(l6d.fastLog2(i2))) << 32) + (((long) nextInt()) & 4294967295L);
                }
                jNextBits = ((long) iNextInt) & 4294967295L;
            } else {
                do {
                    jNextLong = nextLong() >>> 1;
                    j3 = jNextLong % j4;
                } while ((jNextLong - j3) + (j4 - 1) < 0);
                jNextBits = j3;
            }
            return j + jNextBits;
        }
        while (true) {
            long jNextLong2 = nextLong();
            if (j <= jNextLong2 && jNextLong2 < j2) {
                return jNextLong2;
            }
        }
    }

    @dza
    public byte[] nextBytes(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "array");
        return nextBytes(bArr, 0, bArr.length);
    }

    @dza
    public byte[] nextBytes(int i) {
        return nextBytes(new byte[i]);
    }
}
