package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@f55
public final class bia {
    public static final int f = 8;

    @dza
    public final float[] a;

    @dza
    public final float[][] b;

    @dza
    public final float[][] c;
    public final boolean d = true;

    @dza
    public final float[] e;

    public bia(@dza float[] fArr, @dza float[][] fArr2, float f2) {
        int i;
        int length = fArr.length;
        int i2 = 0;
        int length2 = fArr2[0].length;
        this.e = new float[length2];
        int i3 = length - 1;
        float[][] fArrMakeFloatArray = makeFloatArray(i3, length2);
        float[][] fArrMakeFloatArray2 = makeFloatArray(length, length2);
        for (int i4 = 0; i4 < length2; i4++) {
            int i5 = 0;
            while (i5 < i3) {
                int i6 = i5 + 1;
                float f3 = fArr[i6] - fArr[i5];
                float[] fArr3 = fArrMakeFloatArray[i5];
                float f4 = (fArr2[i6][i4] - fArr2[i5][i4]) / f3;
                fArr3[i4] = f4;
                if (i5 == 0) {
                    fArrMakeFloatArray2[i5][i4] = f4;
                } else {
                    fArrMakeFloatArray2[i5][i4] = (fArrMakeFloatArray[i5 - 1][i4] + f4) * 0.5f;
                }
                i5 = i6;
            }
            fArrMakeFloatArray2[i3][i4] = fArrMakeFloatArray[length - 2][i4];
        }
        if (!Float.isNaN(f2)) {
            for (int i7 = 0; i7 < length2; i7++) {
                float[] fArr4 = fArrMakeFloatArray[length - 2];
                float f5 = fArr4[i7] * (1 - f2);
                float[] fArr5 = fArrMakeFloatArray[0];
                float f6 = f5 + (fArr5[i7] * f2);
                fArr5[i7] = f6;
                fArr4[i7] = f6;
                fArrMakeFloatArray2[i3][i7] = f6;
                fArrMakeFloatArray2[0][i7] = f6;
            }
        }
        int i8 = 0;
        while (i8 < i3) {
            int i9 = i2;
            while (i9 < length2) {
                float f7 = fArrMakeFloatArray[i8][i9];
                if (f7 == 0.0f) {
                    fArrMakeFloatArray2[i8][i9] = 0.0f;
                    fArrMakeFloatArray2[i8 + 1][i9] = 0.0f;
                    i = length2;
                } else {
                    float f8 = fArrMakeFloatArray2[i8][i9] / f7;
                    int i10 = i8 + 1;
                    float f9 = fArrMakeFloatArray2[i10][i9] / f7;
                    i = length2;
                    float fHypot = (float) Math.hypot(f8, f9);
                    if (fHypot > 9.0d) {
                        float f10 = 3.0f / fHypot;
                        float[] fArr6 = fArrMakeFloatArray2[i8];
                        float[] fArr7 = fArrMakeFloatArray[i8];
                        fArr6[i9] = f8 * f10 * fArr7[i9];
                        fArrMakeFloatArray2[i10][i9] = f10 * f9 * fArr7[i9];
                    }
                }
                i9++;
                length2 = i;
            }
            i8++;
            i2 = 0;
        }
        this.a = fArr;
        this.b = fArr2;
        this.c = fArrMakeFloatArray2;
    }

    private final float diff(float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = f3 * f3;
        float f9 = 6;
        float f10 = f9 * f3;
        float f11 = (((((-6) * f8) * f5) + (f5 * f10)) + ((f9 * f8) * f4)) - (f10 * f4);
        float f12 = 3 * f2;
        return ((((f11 + ((f12 * f7) * f8)) + ((f12 * f6) * f8)) - (((2 * f2) * f7) * f3)) - (((4 * f2) * f6) * f3)) + (f2 * f6);
    }

    public static /* synthetic */ void getPos$default(bia biaVar, float f2, wy wyVar, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        biaVar.getPos(f2, wyVar, i);
    }

    public static /* synthetic */ void getSlope$default(bia biaVar, float f2, wy wyVar, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        biaVar.getSlope(f2, wyVar, i);
    }

    private final float interpolate(float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = f3 * f3;
        float f9 = f8 * f3;
        float f10 = 3 * f8;
        float f11 = ((-2) * f9 * f5) + (f5 * f10);
        float f12 = 2;
        float f13 = f7 * f2;
        float f14 = ((f11 + ((f12 * f9) * f4)) - (f10 * f4)) + f4 + (f13 * f9);
        float f15 = f2 * f6;
        return (((f14 + (f9 * f15)) - (f13 * f8)) - (((f12 * f2) * f6) * f8)) + (f15 * f3);
    }

    private final float[][] makeFloatArray(int i, int i2) {
        float[][] fArr = new float[i][];
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = new float[i2];
        }
        return fArr;
    }

    public final float getPos(float f2, int i) {
        float[] fArr = this.a;
        int length = fArr.length;
        int i2 = 0;
        if (this.d) {
            float f3 = fArr[0];
            if (f2 <= f3) {
                return this.b[0][i] + ((f2 - f3) * getSlope(f3, i));
            }
            int i3 = length - 1;
            float f4 = fArr[i3];
            if (f2 >= f4) {
                return this.b[i3][i] + ((f2 - f4) * getSlope(f4, i));
            }
        } else {
            if (f2 <= fArr[0]) {
                return this.b[0][i];
            }
            int i4 = length - 1;
            if (f2 >= fArr[i4]) {
                return this.b[i4][i];
            }
        }
        int i5 = length - 1;
        while (i2 < i5) {
            float[] fArr2 = this.a;
            float f5 = fArr2[i2];
            if (f2 == f5) {
                return this.b[i2][i];
            }
            int i6 = i2 + 1;
            float f6 = fArr2[i6];
            if (f2 < f6) {
                float f7 = f6 - f5;
                float f8 = (f2 - f5) / f7;
                float[][] fArr3 = this.b;
                float f9 = fArr3[i2][i];
                float f10 = fArr3[i6][i];
                float[][] fArr4 = this.c;
                return interpolate(f7, f8, f9, f10, fArr4[i2][i], fArr4[i6][i]);
            }
            i2 = i6;
        }
        return 0.0f;
    }

    public final void getSlope(float f2, @dza float[] fArr) {
        float f3;
        float[] fArr2 = this.a;
        int length = fArr2.length;
        int length2 = this.b[0].length;
        float f4 = fArr2[0];
        if (f2 <= f4) {
            f3 = f4;
        } else {
            f3 = fArr2[length - 1];
            if (f2 < f3) {
                f3 = f2;
            }
        }
        int i = length - 1;
        int i2 = 0;
        while (i2 < i) {
            float[] fArr3 = this.a;
            int i3 = i2 + 1;
            float f5 = fArr3[i3];
            if (f3 <= f5) {
                float f6 = fArr3[i2];
                float f7 = f5 - f6;
                float f8 = (f3 - f6) / f7;
                for (int i4 = 0; i4 < length2; i4++) {
                    float[][] fArr4 = this.b;
                    float f9 = fArr4[i2][i4];
                    float f10 = fArr4[i3][i4];
                    float[][] fArr5 = this.c;
                    fArr[i4] = diff(f7, f8, f9, f10, fArr5[i2][i4], fArr5[i3][i4]) / f7;
                }
                return;
            }
            i2 = i3;
        }
    }

    public final void getSlope(float f2, @dza wy wyVar, int i) {
        float[] fArr = this.a;
        int length = fArr.length;
        int length2 = this.b[0].length;
        if (f2 <= fArr[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                wyVar.set$animation_core_release(i2, this.c[0][i2]);
            }
            return;
        }
        int i3 = length - 1;
        if (f2 >= fArr[i3]) {
            for (int i4 = 0; i4 < length2; i4++) {
                wyVar.set$animation_core_release(i4, this.c[i3][i4]);
            }
            return;
        }
        int i5 = i;
        while (i5 < i3) {
            float[] fArr2 = this.a;
            int i6 = i5 + 1;
            float f3 = fArr2[i6];
            if (f2 <= f3) {
                float f4 = fArr2[i5];
                float f5 = f3 - f4;
                float f6 = (f2 - f4) / f5;
                for (int i7 = 0; i7 < length2; i7++) {
                    float[][] fArr3 = this.b;
                    float f7 = fArr3[i5][i7];
                    float f8 = fArr3[i6][i7];
                    float[][] fArr4 = this.c;
                    wyVar.set$animation_core_release(i7, diff(f5, f6, f7, f8, fArr4[i5][i7], fArr4[i6][i7]) / f5);
                }
                return;
            }
            i5 = i6;
        }
    }

    public final void getPos(float f2, @dza wy wyVar, int i) {
        float[] fArr = this.a;
        int length = fArr.length;
        int i2 = 0;
        int length2 = this.b[0].length;
        if (this.d) {
            float f3 = fArr[0];
            if (f2 <= f3) {
                getSlope(f3, this.e);
                for (int i3 = 0; i3 < length2; i3++) {
                    wyVar.set$animation_core_release(i3, this.b[0][i3] + ((f2 - this.a[0]) * this.e[i3]));
                }
                return;
            }
            int i4 = length - 1;
            float f4 = fArr[i4];
            if (f2 >= f4) {
                getSlope(f4, this.e);
                while (i2 < length2) {
                    wyVar.set$animation_core_release(i2, this.b[i4][i2] + ((f2 - this.a[i4]) * this.e[i2]));
                    i2++;
                }
                return;
            }
        } else {
            if (f2 <= fArr[0]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    wyVar.set$animation_core_release(i5, this.b[0][i5]);
                }
                return;
            }
            int i6 = length - 1;
            if (f2 >= fArr[i6]) {
                while (i2 < length2) {
                    wyVar.set$animation_core_release(i2, this.b[i6][i2]);
                    i2++;
                }
                return;
            }
        }
        int i7 = length - 1;
        int i8 = i;
        while (i8 < i7) {
            if (f2 == this.a[i8]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    wyVar.set$animation_core_release(i9, this.b[i8][i9]);
                }
            }
            float[] fArr2 = this.a;
            int i10 = i8 + 1;
            float f5 = fArr2[i10];
            if (f2 < f5) {
                float f6 = fArr2[i8];
                float f7 = f5 - f6;
                float f8 = (f2 - f6) / f7;
                for (int i11 = 0; i11 < length2; i11++) {
                    float[][] fArr3 = this.b;
                    float f9 = fArr3[i8][i11];
                    float f10 = fArr3[i10][i11];
                    float[][] fArr4 = this.c;
                    wyVar.set$animation_core_release(i11, interpolate(f7, f8, f9, f10, fArr4[i8][i11], fArr4[i10][i11]));
                }
                return;
            }
            i8 = i10;
        }
    }

    private final float getSlope(float f2, int i) {
        float[] fArr = this.a;
        int length = fArr.length;
        int i2 = 0;
        float f3 = fArr[0];
        if (f2 < f3) {
            f2 = f3;
        } else {
            float f4 = fArr[length - 1];
            if (f2 >= f4) {
                f2 = f4;
            }
        }
        int i3 = length - 1;
        while (i2 < i3) {
            float[] fArr2 = this.a;
            int i4 = i2 + 1;
            float f5 = fArr2[i4];
            if (f2 <= f5) {
                float f6 = fArr2[i2];
                float f7 = f5 - f6;
                float f8 = (f2 - f6) / f7;
                float[][] fArr3 = this.b;
                float f9 = fArr3[i2][i];
                float f10 = fArr3[i4][i];
                float[][] fArr4 = this.c;
                return diff(f7, f8, f9, f10, fArr4[i2][i], fArr4[i4][i]) / f7;
            }
            i2 = i4;
        }
        return 0.0f;
    }
}
