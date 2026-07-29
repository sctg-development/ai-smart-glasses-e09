package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class t8f {
    public static final int A = 2;
    public static final float B = 1.00001f;
    public static final float C = 0.99999f;
    public static final int x = 65;
    public static final int y = 400;
    public static final int z = 4000;
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final short[] i;
    public short[] j;
    public int k;
    public short[] l;
    public int m;
    public short[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public double w;

    public t8f(int i, int i2, float f, float f2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        int i5 = i4 * 2;
        this.h = i5;
        this.i = new short[i5];
        this.j = new short[i5 * i2];
        this.l = new short[i5 * i2];
        this.n = new short[i5 * i2];
    }

    public static long a(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 20, roundingMode);
        BigDecimal bigDecimalDivide2 = bigDecimal2.divide(bigDecimal3, 20, roundingMode);
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        return bigDecimalDivide.multiply(bigDecimalDivide2.subtract(bigDecimalDivide2.setScale(0, roundingMode2))).setScale(0, roundingMode2).longValueExact();
    }

    private void adjustRate(float f, int i) {
        int i2;
        int i3;
        if (this.m == i) {
            return;
        }
        int i4 = this.a;
        long j = (long) (i4 / f);
        long j2 = i4;
        while (j != 0 && j2 != 0 && j % 2 == 0 && j2 % 2 == 0) {
            j /= 2;
            j2 /= 2;
        }
        moveNewSamplesToPitchBuffer(i);
        int i5 = 0;
        while (true) {
            int i6 = this.o;
            if (i5 >= i6 - 1) {
                removePitchFrames(i6 - 1);
                return;
            }
            while (true) {
                i2 = this.p;
                long j3 = ((long) (i2 + 1)) * j;
                i3 = this.q;
                if (j3 <= ((long) i3) * j2) {
                    break;
                }
                this.l = ensureSpaceForAdditionalFrames(this.l, this.m, 1);
                int i7 = 0;
                while (true) {
                    int i8 = this.b;
                    if (i7 < i8) {
                        this.l[(this.m * i8) + i7] = interpolate(this.n, (i8 * i5) + i7, j2, j);
                        i7++;
                    }
                }
                this.q++;
                this.m++;
            }
            int i9 = i2 + 1;
            this.p = i9;
            if (i9 == j2) {
                this.p = 0;
                r80.checkState(((long) i3) == j);
                this.q = 0;
            }
            i5++;
        }
    }

    public static long b(int i, int i2, float f, float f2, long j) {
        long frameCountBeforeResamplingForOutputCount = getFrameCountBeforeResamplingForOutputCount(BigDecimal.valueOf(i), new BigDecimal(String.valueOf((i / i2) * f2)), BigDecimal.valueOf(j));
        double d = f / f2;
        return (d > 1.0000100135803223d || d < 0.9999899864196777d) ? BigDecimal.valueOf(frameCountBeforeResamplingForOutputCount).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.FLOOR).longValueExact() : frameCountBeforeResamplingForOutputCount;
    }

    private void changeSpeed(double d) {
        int iInsertPitchPeriod;
        int i = this.k;
        if (i < this.h) {
            return;
        }
        int iSkipPitchPeriod = 0;
        do {
            if (this.r > 0) {
                iInsertPitchPeriod = copyInputToOutput(iSkipPitchPeriod);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.j, iSkipPitchPeriod);
                if (d > 1.0d) {
                    iSkipPitchPeriod += iFindPitchPeriod + skipPitchPeriod(this.j, iSkipPitchPeriod, d, iFindPitchPeriod);
                } else {
                    iInsertPitchPeriod = insertPitchPeriod(this.j, iSkipPitchPeriod, d, iFindPitchPeriod);
                }
            }
            iSkipPitchPeriod += iInsertPitchPeriod;
        } while (this.h + iSkipPitchPeriod <= i);
        removeProcessedInputFrames(iSkipPitchPeriod);
    }

    private int copyInputToOutput(int i) {
        int iMin = Math.min(this.h, this.r);
        copyToOutput(this.j, i, iMin);
        this.r -= iMin;
        return iMin;
    }

    private void copyToOutput(short[] sArr, int i, int i2) {
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.l, this.m, i2);
        this.l = sArrEnsureSpaceForAdditionalFrames;
        int i3 = this.b;
        System.arraycopy(sArr, i * i3, sArrEnsureSpaceForAdditionalFrames, this.m * i3, i3 * i2);
        this.m += i2;
    }

    private void downSampleInput(short[] sArr, int i, int i2) {
        int i3 = this.h / i2;
        int i4 = this.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.i[i7] = (short) (i8 / i5);
        }
    }

    private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    private int findPitchPeriod(short[] sArr, int i) {
        int iFindPitchPeriodInRange;
        int i2 = this.a;
        int i3 = i2 > 4000 ? i2 / 4000 : 1;
        if (this.b == 1 && i3 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i, this.f, this.g);
        } else {
            downSampleInput(sArr, i, i3);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.i, 0, this.f / i3, this.g / i3);
            if (i3 != 1) {
                int i4 = iFindPitchPeriodInRange2 * i3;
                int i5 = i3 * 4;
                int i6 = i4 - i5;
                int i7 = i4 + i5;
                int i8 = this.f;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.g;
                if (i7 > i9) {
                    i7 = i9;
                }
                if (this.b == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i, i6, i7);
                } else {
                    downSampleInput(sArr, i, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.i, 0, i6, i7);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i10 = previousPeriodBetter(this.u, this.v) ? this.s : iFindPitchPeriodInRange;
        this.t = this.u;
        this.s = iFindPitchPeriodInRange;
        return i10;
    }

    private int findPitchPeriodInRange(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.b;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.u = i6 / i7;
        this.v = i8 / i5;
        return i7;
    }

    public static long getExpectedFrameCountAfterProcessorApplied(int i, int i2, float f, float f2, long j) {
        float f3 = (i / i2) * f2;
        double d = f / f2;
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f3));
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j);
        if (d > 1.0000100135803223d || d < 0.9999899864196777d) {
            bigDecimalValueOf = bigDecimalValueOf.divide(BigDecimal.valueOf(d), RoundingMode.HALF_EVEN);
        }
        return f3 == 1.0f ? bigDecimalValueOf.longValueExact() : bigDecimalValueOf.divide(bigDecimal, RoundingMode.HALF_EVEN).longValueExact() - a(bigDecimalValueOf, BigDecimal.valueOf(i), bigDecimal);
    }

    private static long getFrameCountBeforeResamplingForOutputCount(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.FLOOR;
        return bigDecimal.multiply(bigDecimal3).divide(bigDecimal.divide(bigDecimal2, 0, roundingMode), 0, roundingMode).longValueExact();
    }

    private int insertPitchPeriod(short[] sArr, int i, double d, int i2) {
        int i3;
        if (d < 0.5d) {
            double d2 = ((((double) i2) * d) / (1.0d - d)) + this.w;
            int iRound = (int) Math.round(d2);
            this.w = d2 - ((double) iRound);
            i3 = iRound;
        } else {
            double d3 = ((((double) i2) * ((2.0d * d) - 1.0d)) / (1.0d - d)) + this.w;
            int iRound2 = (int) Math.round(d3);
            this.r = iRound2;
            this.w = d3 - ((double) iRound2);
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.l, this.m, i4);
        this.l = sArrEnsureSpaceForAdditionalFrames;
        int i5 = this.b;
        System.arraycopy(sArr, i * i5, sArrEnsureSpaceForAdditionalFrames, this.m * i5, i5 * i2);
        overlapAdd(i3, this.b, this.l, this.m + i2, sArr, i + i2, sArr, i);
        this.m += i4;
        return i3;
    }

    private short interpolate(short[] sArr, int i, long j, long j2) {
        short s = sArr[i];
        short s2 = sArr[i + this.b];
        long j3 = ((long) this.q) * j;
        int i2 = this.p;
        long j4 = ((long) i2) * j2;
        long j5 = ((long) (i2 + 1)) * j2;
        long j6 = j5 - j3;
        long j7 = j5 - j4;
        return (short) (((((long) s) * j6) + ((j7 - j6) * ((long) s2))) / j7);
    }

    private void moveNewSamplesToPitchBuffer(int i) {
        int i2 = this.m - i;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.n, this.o, i2);
        this.n = sArrEnsureSpaceForAdditionalFrames;
        short[] sArr = this.l;
        int i3 = this.b;
        System.arraycopy(sArr, i * i3, sArrEnsureSpaceForAdditionalFrames, this.o * i3, i3 * i2);
        this.m = i;
        this.o += i2;
    }

    private static void overlapAdd(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    private boolean previousPeriodBetter(int i, int i2) {
        return i != 0 && this.s != 0 && i2 <= i * 3 && i * 2 > this.t * 3;
    }

    private void processStreamInput() {
        int i = this.m;
        float f = this.c;
        float f2 = this.d;
        double d = f / f2;
        float f3 = this.e * f2;
        if (d > 1.0000100135803223d || d < 0.9999899864196777d) {
            changeSpeed(d);
        } else {
            copyToOutput(this.j, 0, this.k);
            this.k = 0;
        }
        if (f3 != 1.0f) {
            adjustRate(f3, i);
        }
    }

    private void removePitchFrames(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.n;
        int i2 = this.b;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.o - i) * i2);
        this.o -= i;
    }

    private void removeProcessedInputFrames(int i) {
        int i2 = this.k - i;
        short[] sArr = this.j;
        int i3 = this.b;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.k = i2;
    }

    private int skipPitchPeriod(short[] sArr, int i, double d, int i2) {
        int iRound;
        if (d >= 2.0d) {
            double d2 = (((double) i2) / (d - 1.0d)) + this.w;
            iRound = (int) Math.round(d2);
            this.w = d2 - ((double) iRound);
        } else {
            double d3 = ((((double) i2) * (2.0d - d)) / (d - 1.0d)) + this.w;
            int iRound2 = (int) Math.round(d3);
            this.r = iRound2;
            this.w = d3 - ((double) iRound2);
            iRound = i2;
        }
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.l, this.m, iRound);
        this.l = sArrEnsureSpaceForAdditionalFrames;
        overlapAdd(iRound, this.b, sArrEnsureSpaceForAdditionalFrames, this.m, sArr, i, sArr, i + i2);
        this.m += iRound;
        return iRound;
    }

    public void flush() {
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0.0d;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        r80.checkState(this.m >= 0);
        int iMin = Math.min(shortBuffer.remaining() / this.b, this.m);
        shortBuffer.put(this.l, 0, this.b * iMin);
        int i = this.m - iMin;
        this.m = i;
        short[] sArr = this.l;
        int i2 = this.b;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }

    public int getOutputSize() {
        r80.checkState(this.m >= 0);
        return this.m * this.b * 2;
    }

    public int getPendingInputBytes() {
        return this.k * this.b * 2;
    }

    public void queueEndOfStream() {
        int i;
        int i2 = this.k;
        float f = this.c;
        float f2 = this.d;
        double d = f / f2;
        double d2 = this.e * f2;
        int i3 = this.r;
        int i4 = this.m + ((int) ((((((((double) (i2 - i3)) / d) + ((double) i3)) + this.w) + ((double) this.o)) / d2) + 0.5d));
        this.w = 0.0d;
        this.j = ensureSpaceForAdditionalFrames(this.j, i2, (this.h * 2) + i2);
        int i5 = 0;
        while (true) {
            i = this.h;
            int i6 = this.b;
            if (i5 >= i * 2 * i6) {
                break;
            }
            this.j[(i6 * i2) + i5] = 0;
            i5++;
        }
        this.k += i * 2;
        processStreamInput();
        if (this.m > i4) {
            this.m = Math.max(i4, 0);
        }
        this.k = 0;
        this.r = 0;
        this.o = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.b;
        int i2 = iRemaining / i;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.j, this.k, i2);
        this.j = sArrEnsureSpaceForAdditionalFrames;
        shortBuffer.get(sArrEnsureSpaceForAdditionalFrames, this.k * this.b, ((i * i2) * 2) / 2);
        this.k += i2;
        processStreamInput();
    }
}
