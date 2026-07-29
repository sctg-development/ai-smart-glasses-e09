package defpackage;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class eo3 implements zn3.f {
    public static final int i = 250000;
    public static final int j = 750000;
    public static final int k = 4;
    public static final int l = 250000;
    public static final int m = 50000000;
    public static final int n = 2;
    public static final int o = 4;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public static class a {
        public int a = 250000;
        public int b = eo3.j;
        public int c = 4;
        public int d = 250000;
        public int e = eo3.m;
        public int f = 2;
        public int g = 4;

        public eo3 build() {
            return new eo3(this);
        }

        @vn1
        public a setAc3BufferMultiplicationFactor(int i) {
            this.f = i;
            return this;
        }

        @vn1
        public a setDtshdBufferMultiplicationFactor(int i) {
            this.g = i;
            return this;
        }

        @vn1
        public a setMaxPcmBufferDurationUs(int i) {
            this.b = i;
            return this;
        }

        @vn1
        public a setMinPcmBufferDurationUs(int i) {
            this.a = i;
            return this;
        }

        @vn1
        public a setOffloadBufferDurationUs(int i) {
            this.e = i;
            return this;
        }

        @vn1
        public a setPassthroughBufferDurationUs(int i) {
            this.d = i;
            return this;
        }

        @vn1
        public a setPcmBufferMultiplicationFactor(int i) {
            this.c = i;
            return this;
        }
    }

    public eo3(a aVar) {
        this.b = aVar.a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.e = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f;
        this.h = aVar.g;
    }

    public static int a(int i2, int i3, int i4) {
        return y08.checkedCast(((((long) i2) * ((long) i3)) * ((long) i4)) / 1000000);
    }

    private static int getNonPcmMaximumEncodedRateBytesPerSecond(int i2) {
        int maximumEncodedRateBytesPerSecond = s85.getMaximumEncodedRateBytesPerSecond(i2);
        r80.checkState(maximumEncodedRateBytesPerSecond != -2147483647);
        return maximumEncodedRateBytesPerSecond;
    }

    public int b(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i4 == 0) {
            return e(i2, i6, i5);
        }
        if (i4 == 1) {
            return c(i3);
        }
        if (i4 == 2) {
            return d(i3, i7);
        }
        throw new IllegalArgumentException();
    }

    public int c(int i2) {
        return y08.checkedCast((((long) this.f) * ((long) getNonPcmMaximumEncodedRateBytesPerSecond(i2))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    public int d(int i2, int i3) {
        int i4;
        int nonPcmMaximumEncodedRateBytesPerSecond;
        int i5 = this.e;
        if (i2 != 5) {
            if (i2 == 8) {
                i4 = this.h;
            }
            if (i3 != -1) {
                nonPcmMaximumEncodedRateBytesPerSecond = cu7.divide(i3, 8, RoundingMode.CEILING);
            } else {
                nonPcmMaximumEncodedRateBytesPerSecond = getNonPcmMaximumEncodedRateBytesPerSecond(i2);
            }
            return y08.checkedCast((((long) i5) * ((long) nonPcmMaximumEncodedRateBytesPerSecond)) / 1000000);
        }
        i4 = this.g;
        i5 *= i4;
        if (i3 != -1) {
            nonPcmMaximumEncodedRateBytesPerSecond = cu7.divide(i3, 8, RoundingMode.CEILING);
        } else {
            nonPcmMaximumEncodedRateBytesPerSecond = getNonPcmMaximumEncodedRateBytesPerSecond(i2);
        }
        return y08.checkedCast((((long) i5) * ((long) nonPcmMaximumEncodedRateBytesPerSecond)) / 1000000);
    }

    public int e(int i2, int i3, int i4) {
        return x8h.constrainValue(i2 * this.d, a(this.b, i3, i4), a(this.c, i3, i4));
    }

    @Override // zn3.f
    public int getBufferSizeInBytes(int i2, int i3, int i4, int i5, int i6, int i7, double d) {
        return (((Math.max(i2, (int) (((double) b(i2, i3, i4, i5, i6, i7)) * d)) + i5) - 1) / i5) * i5;
    }
}
