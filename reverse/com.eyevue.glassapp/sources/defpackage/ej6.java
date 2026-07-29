package defpackage;

import android.opengl.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public final class ej6 {
    public final float[] a = new float[16];
    public final float[] b = new float[16];
    public final dcg<float[]> c = new dcg<>();
    public boolean d;

    public static void computeRecenterMatrix(float[] fArr, float[] fArr2) {
        mu6.setToIdentity(fArr);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr2[10];
        fArr[0] = f3 / fSqrt;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3 / fSqrt;
    }

    private static void getRotationMatrixFromAngleAxis(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = -fArr2[1];
        float f3 = -fArr2[2];
        float length = Matrix.length(f, f2, f3);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
        } else {
            mu6.setToIdentity(fArr);
        }
    }

    public boolean pollRotationMatrix(float[] fArr, long j) {
        float[] fArrPollFloor = this.c.pollFloor(j);
        if (fArrPollFloor == null) {
            return false;
        }
        getRotationMatrixFromAngleAxis(this.b, fArrPollFloor);
        if (!this.d) {
            computeRecenterMatrix(this.a, this.b);
            this.d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.a, 0, this.b, 0);
        return true;
    }

    public void reset() {
        this.c.clear();
        this.d = false;
    }

    public void setRotation(long j, float[] fArr) {
        this.c.add(j, fArr);
    }
}
